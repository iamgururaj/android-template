"""Initialize a fresh Android template checkout."""
import argparse
import re
from pathlib import Path
from xml.sax.saxutils import escape

parser = argparse.ArgumentParser(description=__doc__)
parser.add_argument("name")
parser.add_argument("package")
args = parser.parse_args()
name = args.name.strip()
package = args.package
if not re.fullmatch(r"[\w][\w &.'-]*", name):
    parser.error("Use letters, numbers, spaces, ampersands, periods, apostrophes or hyphens.")
keywords = set("as break class continue do else false for fun if in interface is null object package return super this throw true try typealias typeof val var when while abstract assert boolean byte case catch char const continue default double enum extends final finally float goto implements import instanceof int interface long native new private protected public short static strictfp switch synchronized throws transient void volatile".split())
if not re.fullmatch(r"[a-z][a-z0-9_]*(\.[a-z][a-z0-9_]*)+", package) or keywords.intersection(package.split(".")):
    parser.error("Use a lowercase dotted package name without Kotlin keywords.")
root = Path(__file__).resolve().parent
old = "dev.androidstarter.template"
old_path = old.replace(".", "/")
new_path = package.replace(".", "/")
sources = list((root / "app/src").glob("*/kotlin"))
if not all((base / old_path).is_dir() for base in sources):
    parser.error("Run this initializer on a fresh template.")
# Move individual files so packages nested inside the template package also work.
moves = [(p, base / new_path / p.relative_to(base / old_path))
         for base in sources for p in (base / old_path).rglob("*") if p.is_file()]
if any(dest.exists() and dest != src for src, dest in moves):
    parser.error("Destination already exists.")
files = [root / f for f in ("Makefile", "README.md", "commands.md", "AGENTS.md", "app/build.gradle.kts")]
files.extend(src for src, _ in moves)
for path in files:
    content = path.read_text().replace(old, package).replace(old_path, new_path)
    path.write_text(content)
for src, dest in moves:
    dest.parent.mkdir(parents=True, exist_ok=True)
    src.rename(dest)
for path in (root / "app/src/main/res/values/strings.xml", root / "app/src/debug/res/values/launcher.xml"):
    path.write_text(path.read_text().replace("Android Template", escape(name).replace("'", "\\'")))
settings = root / "settings.gradle.kts"
settings.write_text(settings.read_text().replace('"android-template"', '"' + package.split(".")[-1] + '"'))
