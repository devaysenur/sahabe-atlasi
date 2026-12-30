#!/bin/bash
# Gerekenler (Ubuntu): apt install aapt apksigner zipalign dalvik-exchange android-sdk-platform-23 default-jdk
set -e
cd "$(dirname "$0")"
J=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf out && mkdir -p out/gen out/cls
aapt package -f -m -J out/gen -M AndroidManifest.xml -S res -A assets -I $J -0 arsc -F out/base.apk
javac -nowarn -source 8 -target 8 -bootclasspath $J -d out/cls $(find src out/gen -name '*.java')
dalvik-exchange --dex --min-sdk-version=24 --output=out/classes.dex out/cls
(cd out && aapt add base.apk classes.dex >/dev/null)
zipalign -f -p 4 out/base.apk out/aligned.apk
# İmza anahtarı depoda yoktur. Yoksa sana özel yeni bir tane üretilir. İkisini de kimseyle paylaşma.
[ -f sifre.txt ] || head -c 18 /dev/urandom | base64 | tr -d '/+=' > sifre.txt
[ -f anahtar.jks ] || keytool -genkeypair -keystore anahtar.jks -storepass "$(cat sifre.txt)" -alias atlas -keyalg RSA -keysize 2048 -validity 10950 -dname "CN=Sahabe Atlasi"
apksigner sign --ks anahtar.jks --ks-pass file:sifre.txt --min-sdk-version 24 --out Sahabe-Atlasi.apk out/aligned.apk
