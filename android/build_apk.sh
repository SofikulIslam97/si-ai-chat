#!/bin/bash
set -ex
P=~/workspace/apk_build/freeaichat
SDK=~/workspace/tools/android/sdk
export JAVA_HOME=~/workspace/tools/android/jdk
export PATH="$JAVA_HOME/bin:$SDK/build-tools/34.0.0:$PATH"
AJAR="$SDK/platforms/android-34/android.jar"
BT="$SDK/build-tools/34.0.0"
cd "$P"

cp ~/workspace/your_files/phri-ai-cyaatt/phri-ai-cyaatt.html assets/index.html

rm -rf classes dexout res.zip base.apk withdex.apk aligned.apk FreeAIChat.apk
mkdir -p classes dexout

javac -source 8 -target 8 -cp "$AJAR" -d classes src/com/si/freeaichat/MainActivity.java
"$BT/d8" --lib "$AJAR" --output dexout $(find classes -name '*.class')
"$BT/aapt2" compile --dir res -o res.zip
"$BT/aapt2" link -o base.apk -I "$AJAR" --manifest AndroidManifest.xml res.zip
python3 - <<'PY'
import zipfile, shutil
shutil.copy("base.apk", "withdex.apk")
z = zipfile.ZipFile("withdex.apk", "a", zipfile.ZIP_DEFLATED)
z.write("dexout/classes.dex", "classes.dex")
z.write("assets/index.html", "assets/index.html")
z.close()
print("dex+assets added")
PY
"$BT/zipalign" -f 4 withdex.apk aligned.apk
if [ ! -f debug.keystore ]; then
  keytool -genkeypair -keystore debug.keystore -alias androiddebugkey \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass android -keypass android -dname "CN=Si Free AI Chat, O=Personal, C=BD"
fi
"$BT/apksigner" sign --ks debug.keystore --ks-pass pass:android --key-pass pass:android \
  --out FreeAIChat.apk aligned.apk
"$BT/apksigner" verify --verbose FreeAIChat.apk
"$BT/aapt2" dump badging FreeAIChat.apk | head -4
ls -la FreeAIChat.apk
echo "=== APK BUILD DONE ==="
