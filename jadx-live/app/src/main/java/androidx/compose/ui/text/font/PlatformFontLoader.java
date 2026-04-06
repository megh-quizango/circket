package androidx.compose.ui.text.font;

import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface PlatformFontLoader {
    Object awaitLoad(Font font, e<Object> eVar);

    Object getCacheKey();

    Object loadBlocking(Font font);
}
