$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$true
Set-Location $PSScriptRoot
New-Item -ItemType Directory -Force assets | Out-Null
Copy-Item index.html assets/index.html
$bt="$env:ANDROID_SDK_ROOT/build-tools/35.0.0"
$jar="$env:ANDROID_SDK_ROOT/platforms/android-36/android.jar"
New-Item -ItemType Directory -Force classes | Out-Null
& "$bt/aapt2.exe" link -I $jar --manifest AndroidManifest.xml -A assets -o base.apk
javac -encoding UTF-8 -source 8 -target 8 -cp $jar -d classes Main.java
jar cf code.jar -C classes .
& "$bt/d8.bat" --min-api 26 --lib $jar code.jar
jar uf base.apk classes.dex
& "$bt/zipalign.exe" -f 4 base.apk aligned.apk
if(!(Test-Path study.jks)){keytool -genkeypair -alias study -keystore study.jks -keyalg RSA -validity 9000 -dname CN=Suixing}
& "$bt/apksigner.bat" sign --ks study.jks --out SuixingQuiz.apk aligned.apk
& "$bt/apksigner.bat" verify SuixingQuiz.apk
