package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.FontVariation;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DeviceFontFamilyNameFontKt {
    /* JADX INFO: renamed from: Font-vxs03AY, reason: not valid java name */
    public static final Font m6387Fontvxs03AY(String str, FontWeight fontWeight, int i10, FontVariation.Settings settings) {
        return new DeviceFontFamilyNameFont(str, fontWeight, i10, settings, null);
    }

    /* JADX INFO: renamed from: Font-vxs03AY$default, reason: not valid java name */
    public static /* synthetic */ Font m6388Fontvxs03AY$default(String str, FontWeight fontWeight, int i10, FontVariation.Settings settings, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        if ((i11 & 4) != 0) {
            i10 = FontStyle.Companion.m6424getNormal_LCdwA();
        }
        if ((i11 & 8) != 0) {
            settings = new FontVariation.Settings(new FontVariation.Setting[0]);
        }
        return m6387Fontvxs03AY(str, fontWeight, i10, settings);
    }
}
