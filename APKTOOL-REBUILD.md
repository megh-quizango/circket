# Apktool Rebuild

This workspace now contains an exact apktool-style copy of the decompiled app at:

`C:\Users\megh\AndroidStudioProjects\Cricket\apktool-live`

The quickest way to rebuild the same app again is:

```powershell
.\build-apktool-live.ps1
```

Artifacts:

- Unsigned rebuild: `C:\Users\megh\AndroidStudioProjects\Cricket\apktool-live-rebuilt.apk`
- Debug-signed rebuild: `C:\Users\megh\AndroidStudioProjects\Cricket\apktool-live-rebuilt-debug.apk`

Notes:

- This is a direct rebuild from apktool output, so it preserves the original app resources, manifest, smali, and flow as closely as possible.
- The existing Gradle `app` module in this workspace is still the starter Android Studio template and is not the rebuilt target app.
- If you want, the next step can be converting this rebuilt apktool project into a maintainable Gradle Android Studio source project, but that is a separate porting effort from the exact rebuild.
