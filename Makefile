
.DEFAULT_GOAL := run

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# CONFIGURATION
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

export ANDROID_HOME ?= $(HOME)/Android/Sdk

APP_ID   ?= dev.androidstarter.template.debug
ACTIVITY ?= dev.androidstarter.template.MainActivity

API := 37.0
ABI := x86_64

ADB      := $(ANDROID_HOME)/platform-tools/adb
EMULATOR := $(ANDROID_HOME)/emulator/emulator
AVDMGR   := $(ANDROID_HOME)/cmdline-tools/latest/bin/avdmanager
GRADLE   := ./gradlew --console=plain

# Emulator configuration

EMU_RAM   ?= 4096
EMU_CORES ?= 2
EMU_GPU   ?= host

EMU_FLAGS := -memory $(EMU_RAM) \
             -cores $(EMU_CORES) \
             -gpu $(EMU_GPU) \
             -no-boot-anim \
             -no-audio

ATD_AVD    := Atom_ATD_API_37
AOSP_AVD   := Atom_AOSP_API_37
GOOGLE_AVD := Atom_Google_APIs_API_37
PLAY_AVD   := Atom_Google_Play_API_37

AVD ?= $(AOSP_AVD)

EMU_LOG_DIR := $(HOME)/.cache/android-emulator

.PHONY: run run-device update-device build install launch restart uninstall \
        devices logs errors screenshot \
        emu aosp atd google play headless cold software \
        avds stop wait boot emulog doctor \
        check lint unit test format clean \
        setup setup-atd setup-aosp setup-google setup-play \
        help

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# DAILY DEVELOPMENT
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

run: install
	@$(ADB) shell am start -n $(APP_ID)/$(ACTIVITY)

run-device:
	@serial=$$("$(ADB)" -d get-serialno) && \
		$(MAKE) run ANDROID_SERIAL="$$serial"

update-device: build
	@serial=$$("$(ADB)" -d get-serialno) && \
		android --sdk="$(ANDROID_HOME)" install --device="$$serial" --use-delta-install \
			--apks=app/build/outputs/apk/debug/app-debug.apk && \
		"$(ADB)" -s "$$serial" shell am start -n "$(APP_ID)/$(ACTIVITY)"

build:
	@$(GRADLE) :app:assembleDebug

install:
	@$(GRADLE) :app:installDebug

launch:
	@$(ADB) shell am start -n $(APP_ID)/$(ACTIVITY)

restart:
	@$(ADB) shell am force-stop $(APP_ID)
	@$(ADB) shell am start -n $(APP_ID)/$(ACTIVITY)

uninstall:
	@$(ADB) uninstall $(APP_ID)

devices:
	@$(ADB) devices

logs:
	@pid=$$($(ADB) shell pidof -s $(APP_ID)); \
	if [ -z "$$pid" ]; then \
		echo "Application is not running"; exit 1; \
	fi; \
	$(ADB) logcat --pid=$$pid

errors:
	@$(ADB) logcat '*:E'

screenshot:
	@$(ADB) exec-out screencap -p > screenshot.png
	@echo "Saved screenshot.png"

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# EMULATOR SHORTCUTS
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

define start_emulator
	@mkdir -p "$(EMU_LOG_DIR)"
	@echo "Starting $(1)"
	@echo "RAM: $(EMU_RAM) MB | CPU: $(EMU_CORES) | GPU: $(EMU_GPU)"
	@echo "Logs: $(EMU_LOG_DIR)/$(1).log"
	@$(EMULATOR) -avd $(1) $(EMU_FLAGS) $(2) \
		> "$(EMU_LOG_DIR)/$(1).log" 2>&1
endef

emu: aosp

aosp:
	$(call start_emulator,$(AOSP_AVD))

atd:
	$(call start_emulator,$(ATD_AVD))

google:
	$(call start_emulator,$(GOOGLE_AVD))

play:
	$(call start_emulator,$(PLAY_AVD))

headless:
	$(call start_emulator,$(AVD),-no-window)

cold:
	$(call start_emulator,$(AVD),-no-snapshot-load)

software:
	@$(MAKE) aosp EMU_GPU=software

avds:
	@$(EMULATOR) -list-avds

stop:
	@$(ADB) -e emu kill

wait:
	@timeout 180 $(ADB) wait-for-device
	@timeout 180 sh -c 'until [ "$$($(ADB) shell getprop sys.boot_completed 2>/dev/null | tr -d "\r")" = "1" ]; do sleep 2; done'
	@echo "Android boot completed"

boot:
	@$(ADB) shell getprop sys.boot_completed

emulog:
	@tail -n 50 -F "$(EMU_LOG_DIR)/$(AVD).log"

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# SYSTEM DIAGNOSTICS
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

doctor:
	@echo "=== CPU Virtualization ==="
	@$(EMULATOR) -accel-check
	@echo ""
	@echo "=== GPU Driver ==="
	@lspci -k | grep -EA3 'VGA|3D|Display'
	@echo ""
	@echo "=== OpenGL ==="
	@glxinfo -B
	@echo ""
	@echo "=== Vulkan ==="
	@vulkaninfo --summary
	@echo ""
	@echo "=== Memory ==="
	@free -h
	@echo ""
	@echo "=== Disk ==="
	@df -h "$(ANDROID_HOME)"
	@echo ""
	@echo "=== Connected Devices ==="
	@$(ADB) devices

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# QUALITY CHECKS
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

check:
	@$(GRADLE) lintDebug testDebugUnitTest spotlessCheck

lint:
	@$(GRADLE) lintDebug

unit:
	@$(GRADLE) testDebugUnitTest

test:
	@$(GRADLE) connectedDebugAndroidTest

format:
	@$(GRADLE) spotlessApply

clean:
	@$(GRADLE) clean

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# ONE-TIME SDK SETUP
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

setup:
	android --sdk="$(ANDROID_HOME)" sdk install cmdline-tools/latest
	android --sdk="$(ANDROID_HOME)" sdk install platform-tools
	android --sdk="$(ANDROID_HOME)" sdk install emulator

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# CREATE API 37 EMULATORS
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

setup-atd:
	android --sdk="$(ANDROID_HOME)" sdk install system-images/android-$(API)/aosp_atd/$(ABI)
	printf 'no\n' | "$(AVDMGR)" create avd \
		-n $(ATD_AVD) \
		-k 'system-images;android-$(API);aosp_atd;$(ABI)' \
		-d small_phone

setup-aosp:
	android --sdk="$(ANDROID_HOME)" sdk install system-images/android-$(API)/default/$(ABI)
	printf 'no\n' | "$(AVDMGR)" create avd \
		-n $(AOSP_AVD) \
		-k 'system-images;android-$(API);default;$(ABI)' \
		-d medium_phone

setup-google:
	android --sdk="$(ANDROID_HOME)" sdk install system-images/android-$(API)/google_apis/$(ABI)
	printf 'no\n' | "$(AVDMGR)" create avd \
		-n $(GOOGLE_AVD) \
		-k 'system-images;android-$(API);google_apis;$(ABI)' \
		-d pixel_6

setup-play:
	android --sdk="$(ANDROID_HOME)" sdk install system-images/android-$(API)/google_apis_playstore/$(ABI)
	printf 'no\n' | "$(AVDMGR)" create avd \
		-n $(PLAY_AVD) \
		-k 'system-images;android-$(API);google_apis_playstore;$(ABI)' \
		-d pixel_6

# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
# HELP
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

help:
	@echo ""
	@echo "DEVELOPMENT"
	@echo "  make             Build, install and launch"
	@echo "  make run-device  Build, install and launch on one USB device"
	@echo "  make update-device  Build, apply delta install and relaunch on one USB device"
	@echo "  make build       Build debug APK"
	@echo "  make install     Build and install"
	@echo "  make launch      Launch application"
	@echo "  make restart     Restart application"
	@echo "  make uninstall   Uninstall application"
	@echo "  make devices     List connected devices"
	@echo "  make logs        Application logs"
	@echo "  make errors      Android error logs"
	@echo "  make screenshot  Capture screen"
	@echo ""
	@echo "EMULATORS"
	@echo "  make emu         Default AOSP emulator"
	@echo "  make aosp        AOSP emulator"
	@echo "  make atd         Lightweight test emulator"
	@echo "  make google      Google APIs emulator"
	@echo "  make play        Google Play emulator"
	@echo "  make headless    Start without window"
	@echo "  make cold        Boot without snapshot"
	@echo "  make software    CPU graphics fallback"
	@echo "  make stop        Stop emulator"
	@echo "  make wait        Wait for boot completion"
	@echo "  make boot        Check boot status"
	@echo "  make avds        List available emulators"
	@echo "  make emulog      View emulator logs"
	@echo "  make doctor      System diagnostics"
	@echo ""
	@echo "QUALITY"
	@echo "  make check       Local quality checks"
	@echo "  make lint        Static analysis"
	@echo "  make unit        Unit tests"
	@echo "  make test        Instrumentation tests"
	@echo "  make format      Format source code"
	@echo "  make clean       Clean build"
	@echo ""
	@echo "SETUP"
	@echo "  make setup         Install SDK tools"
	@echo "  make setup-aosp    Create AOSP emulator"
	@echo "  make setup-atd     Create ATD emulator"
	@echo "  make setup-google  Create Google APIs emulator"
	@echo "  make setup-play    Create Google Play emulator"
	@echo ""
	@echo "OVERRIDES"
	@echo "  EMU_RAM=4096"
	@echo "  EMU_CORES=2"
	@echo "  EMU_GPU=host"
	@echo "  AVD=$(AVD)"
	@echo ""
