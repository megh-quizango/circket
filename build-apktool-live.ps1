$ErrorActionPreference = "Stop"
Set-StrictMode -Version Latest

$workspace = Split-Path -Parent $MyInvocation.MyCommand.Path
$apktoolProject = Join-Path $workspace "apktool-live"
$frameworkDir = Join-Path $workspace ".apktool-framework"
$unsignedApk = Join-Path $workspace "apktool-live-rebuilt.apk"
$alignedApk = Join-Path $workspace "apktool-live-rebuilt-aligned.apk"
$signedApk = Join-Path $workspace "apktool-live-rebuilt-debug.apk"
$sdkRoot = "C:\Users\megh\AppData\Local\Android\Sdk"
$debugKeystore = "C:\Users\megh\.android\debug.keystore"

if (-not (Test-Path $apktoolProject)) {
    throw "Missing apktool project at $apktoolProject"
}

if (-not (Test-Path $sdkRoot)) {
    throw "Android SDK not found at $sdkRoot"
}

if (-not (Test-Path $debugKeystore)) {
    throw "Debug keystore not found at $debugKeystore"
}

New-Item -ItemType Directory -Force -Path $frameworkDir | Out-Null

$latestBuildTools = Get-ChildItem (Join-Path $sdkRoot "build-tools") -Directory |
    Sort-Object Name -Descending |
    Select-Object -First 1

if ($null -eq $latestBuildTools) {
    throw "No Android build-tools directory found under $sdkRoot"
}

$zipalign = Join-Path $latestBuildTools.FullName "zipalign.exe"
$apksigner = Join-Path $latestBuildTools.FullName "apksigner.bat"

if (-not (Test-Path $zipalign)) {
    throw "zipalign.exe not found at $zipalign"
}

if (-not (Test-Path $apksigner)) {
    throw "apksigner.bat not found at $apksigner"
}

Write-Host "Building APK from $apktoolProject"
apktool b $apktoolProject -p $frameworkDir -o $unsignedApk

Write-Host "Aligning APK with $zipalign"
& $zipalign -p -f 4 $unsignedApk $alignedApk

Write-Host "Signing APK with debug keystore"
& $apksigner sign `
    --ks $debugKeystore `
    --ks-key-alias androiddebugkey `
    --ks-pass pass:android `
    --key-pass pass:android `
    --out $signedApk `
    $alignedApk

Write-Host ""
Write-Host "Unsigned APK: $unsignedApk"
Write-Host "Debug APK:    $signedApk"
