#!/usr/bin/env python3
"""Report Android tool and catalog versions. Requires Python 3.11+."""

import argparse
from concurrent.futures import ThreadPoolExecutor
from functools import cache
import json
import os
from pathlib import Path
import re
from shutil import which
import subprocess
import tomllib
from urllib.request import urlopen
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parent


def command(binary, *args):
    if not binary:
        return "not found"
    try:
        return subprocess.check_output(
            [binary, *args], stderr=subprocess.STDOUT, text=True, timeout=5
        ).strip()
    except (OSError, subprocess.SubprocessError):
        return "unavailable"


def executable(local, name):
    return str(local) if local.is_file() else which(name)


@cache
def fetch(url):
    try:
        with urlopen(url, timeout=4) as response:
            return response.read()
    except OSError:
        return b""


def sdk_revision(directory):
    properties = directory / "source.properties"
    if properties.is_file():
        revision = re.search(r"^Pkg.Revision\s*=\s*(.*)$", properties.read_text(), re.M)
        if revision:
            return revision[1]
    return None


def xml(data):
    try:
        return ET.fromstring(data)
    except ET.ParseError:
        return ET.Element("missing")


def artifact(module):
    group, name = module.split(":")
    if group.startswith(("androidx.", "com.android.")):
        repo = "https://dl.google.com/dl/android/maven2"
    elif group == "io.kontour":
        repo = "https://maven.kontour.io"
    elif group == "com.diffplug.spotless":
        repo = "https://plugins.gradle.org/m2"
    else:
        repo = "https://repo.maven.apache.org/maven2"
    return f"{repo}/{group.replace('.', '/')}/{name}"


def latest(module):
    if module == "Gradle":
        try:
            return json.loads(fetch("https://services.gradle.org/versions/current") or b"{}").get("version")
        except ValueError:
            return None
    metadata = xml(fetch(f"{artifact(module)}/maven-metadata.xml"))
    # shortcut: numeric stable releases only; expand if a dependency uses stable qualifier suffixes.
    versions = [
        node.text for node in metadata.findall("./versioning/versions/version")
        if node.text and re.fullmatch(r"\d+(?:\.\d+)*", node.text)
    ]
    return max(versions, key=lambda version: tuple(map(int, version.split("."))), default=None)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--latest", action="store_true", help="check release repositories online")
    online = parser.parse_args().latest

    sdk = Path(os.getenv("ANDROID_HOME") or os.getenv("ANDROID_SDK_ROOT") or Path.home() / "Android/Sdk")
    adb = executable(sdk / "platform-tools/adb", "adb")
    emulator = executable(sdk / "emulator/emulator", "emulator")
    java = executable(Path(os.environ["JAVA_HOME"]) / "bin/java", "java") if os.getenv("JAVA_HOME") else which("java")
    print("Installed tools")
    print(f"ADB: {command(adb, 'version')}")
    emulator_version = sdk_revision(Path(emulator).resolve().parent) if emulator else None
    if not emulator_version:
        output = command(emulator, "-version")
        emulator_version = next(
            (line for line in output.splitlines() if "emulator version" in line.lower()),
            "version unavailable" if emulator else "not found",
        )
    print(f"Emulator: {emulator_version}")
    print(f"AVDs: {', '.join(command(emulator, '-list-avds').splitlines()) or 'none'}")
    print(f"Java: {command(java, '-version')}")
    for package in ("platforms", "build-tools", "cmdline-tools"):
        installed = [
            f"{path.parent.name} ({sdk_revision(path.parent) or 'unknown revision'})"
            for path in sorted((sdk / package).glob("*/source.properties"))
        ]
        print(f"SDK {package}: {', '.join(installed) or 'none found'}")

    gradle = ROOT / "gradle"
    wrapper = (gradle / "wrapper/gradle-wrapper.properties").read_text()
    wrapper_version = re.search(r"gradle-(.+?)-(?:all|bin)\.zip", wrapper)[1]
    daemon = (gradle / "gradle-daemon-jvm.properties").read_text()
    print(f"Gradle daemon Java requirement: {re.search(r'^toolchainVersion=(.*)', daemon, re.M)[1]}")

    catalog = tomllib.loads((gradle / "libs.versions.toml").read_text())
    versions = catalog["versions"]
    rows = [("Gradle", wrapper_version, "Gradle")]
    for key in ("compileSdk", "compileSdkMinor", "targetSdk", "minSdk"):
        rows.append((key, versions[key], None))
    rows.append(("ktlint", versions["ktlint"], "com.pinterest.ktlint:ktlint-cli"))

    bom = catalog["libraries"]["compose-bom"]["module"]
    bom_version = versions[catalog["libraries"]["compose-bom"]["version"]["ref"]]
    bom_pom = f"{bom_version}/compose-bom-{bom_version}.pom"
    gradle_cache = Path(os.getenv("GRADLE_USER_HOME") or Path.home() / ".gradle")
    cached_pom = next(gradle_cache.glob(f"caches/modules-2/files-2.1/androidx.compose/compose-bom/{bom_version}/*/*.pom"), None)
    bom_data = cached_pom.read_bytes() if cached_pom else b""
    if not bom_data and online:
        bom_data = fetch(f"{artifact(bom)}/{bom_pom}")
    managed = {
        f"{dep.findtext('{*}groupId')}:{dep.findtext('{*}artifactId')}": dep.findtext("{*}version")
        for dep in xml(bom_data).findall("./{*}dependencyManagement/{*}dependencies/{*}dependency")
    }
    for library in catalog["libraries"].values():
        module = library["module"]
        version = library.get("version", {})
        if isinstance(version, dict):
            version = versions[version["ref"]] if "ref" in version else managed.get(module) or f"via Compose BOM {bom_version}"
        rows.append((module, version, module))
    for plugin in catalog["plugins"].values():
        name = plugin["id"]
        rows.append((name, versions[plugin["version"]["ref"]], f"{name}:{name}.gradle.plugin"))

    modules = sorted({module for _, _, module in rows if module})
    releases = {}
    if online:
        with ThreadPoolExecutor(max_workers=8) as pool:
            releases = dict(zip(modules, pool.map(latest, modules)))
    print("\nProject versions")
    for name, version, module in rows:
        update = f" | latest {releases.get(module) or 'unavailable'}" if online and module else ""
        print(f"{name}: {version}{update}")


if __name__ == "__main__":
    main()
