#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
ANDROID_HOME="${ANDROID_HOME:-$HOME/Library/Android/sdk}"
ADB="$ANDROID_HOME/platform-tools/adb"
EMULATOR="$ANDROID_HOME/emulator/emulator"
AVD_NAME="IdiomCatcher_Emulator"

if [ ! -x "$ADB" ]; then
  echo "Android SDK not found. Set ANDROID_HOME or install Android SDK."
  exit 1
fi

device_ready() {
  $ADB devices | awk 'NR>1 && $2 == "device" { found=1; exit } END { exit !found }'
}

boot_completed() {
  [ "$($ADB shell getprop sys.boot_completed 2>/dev/null | tr -d '\r')" = "1" ]
}

if ! device_ready; then
  if [ ! -x "$EMULATOR" ]; then
    echo "No device connected and emulator not found at $EMULATOR"
    echo "Connect a phone with USB debugging, or open Android Studio > Device Manager."
    exit 1
  fi

  if ! "$EMULATOR" -list-avds | grep -qx "$AVD_NAME"; then
    echo "Creating emulator $AVD_NAME..."
    SDKMGR="$ANDROID_HOME/cmdline-tools/latest/bin/sdkmanager"
    AVDMGR="$ANDROID_HOME/cmdline-tools/latest/bin/avdmanager"
    if [ ! -x "$SDKMGR" ] || [ ! -x "$AVDMGR" ]; then
      echo "Missing cmdline-tools. Install via Android Studio > SDK Manager > SDK Tools > Android SDK Command-line Tools."
      exit 1
    fi
    yes | "$SDKMGR" "system-images;android-35;google_apis_playstore;arm64-v8a" >/dev/null
    echo no | "$AVDMGR" create avd -n "$AVD_NAME" -k "system-images;android-35;google_apis_playstore;arm64-v8a" -d pixel_7 >/dev/null
  fi

  echo "Starting emulator $AVD_NAME..."
  "$EMULATOR" -avd "$AVD_NAME" -no-snapshot-save >/dev/null 2>&1 &

  for _ in $(seq 1 60); do
    if device_ready && boot_completed; then
      break
    fi
    sleep 5
  done

  if ! device_ready; then
    echo "Emulator failed to start. Open Android Studio > Device Manager and launch a device manually."
    exit 1
  fi
fi

cd "$ROOT_DIR"
./gradlew :IdiomCatcher:installDebug
$ADB shell am start -n com.idiom.catcher.android/.MainActivity
