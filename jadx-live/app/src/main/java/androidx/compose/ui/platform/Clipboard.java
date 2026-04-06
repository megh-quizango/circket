package androidx.compose.ui.platform;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface Clipboard {
    Object getClipEntry(i9.e<? super ClipEntry> eVar);

    android.content.ClipboardManager getNativeClipboard();

    Object setClipEntry(ClipEntry clipEntry, i9.e<? super r0> eVar);
}
