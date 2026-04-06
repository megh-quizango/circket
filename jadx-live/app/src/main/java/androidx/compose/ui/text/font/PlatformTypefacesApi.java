package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontVariation;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class PlatformTypefacesApi implements PlatformTypefaces {
    /* JADX INFO: renamed from: createAndroidTypefaceUsingTypefaceStyle-RetOiIg, reason: not valid java name */
    private final android.graphics.Typeface m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(String str, FontWeight fontWeight, int i10) {
        if (FontStyle.m6417equalsimpl0(i10, FontStyle.Companion.m6424getNormal_LCdwA()) && s.b(fontWeight, FontWeight.Companion.getNormal()) && (str == null || str.length() == 0)) {
            return android.graphics.Typeface.DEFAULT;
        }
        int iM6369getAndroidTypefaceStyleFO1MlWM = AndroidFontUtils_androidKt.m6369getAndroidTypefaceStyleFO1MlWM(fontWeight, i10);
        return (str == null || str.length() == 0) ? android.graphics.Typeface.defaultFromStyle(iM6369getAndroidTypefaceStyleFO1MlWM) : android.graphics.Typeface.create(str, iM6369getAndroidTypefaceStyleFO1MlWM);
    }

    /* JADX INFO: renamed from: createAndroidTypefaceUsingTypefaceStyle-RetOiIg$default, reason: not valid java name */
    public static /* synthetic */ android.graphics.Typeface m6448createAndroidTypefaceUsingTypefaceStyleRetOiIg$default(PlatformTypefacesApi platformTypefacesApi, String str, FontWeight fontWeight, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        if ((i11 & 4) != 0) {
            i10 = FontStyle.Companion.m6424getNormal_LCdwA();
        }
        return platformTypefacesApi.m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(str, fontWeight, i10);
    }

    /* JADX INFO: renamed from: loadNamedFromTypefaceCacheOrNull-RetOiIg, reason: not valid java name */
    private final android.graphics.Typeface m6449loadNamedFromTypefaceCacheOrNullRetOiIg(String str, FontWeight fontWeight, int i10) {
        if (str.length() == 0) {
            return null;
        }
        android.graphics.Typeface typefaceM6447createAndroidTypefaceUsingTypefaceStyleRetOiIg = m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(str, fontWeight, i10);
        if (s.b(typefaceM6447createAndroidTypefaceUsingTypefaceStyleRetOiIg, android.graphics.Typeface.create(android.graphics.Typeface.DEFAULT, AndroidFontUtils_androidKt.m6369getAndroidTypefaceStyleFO1MlWM(fontWeight, i10))) || s.b(typefaceM6447createAndroidTypefaceUsingTypefaceStyleRetOiIg, m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(null, fontWeight, i10))) {
            return null;
        }
        return typefaceM6447createAndroidTypefaceUsingTypefaceStyleRetOiIg;
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: createDefault-FO1MlWM */
    public android.graphics.Typeface mo6444createDefaultFO1MlWM(FontWeight fontWeight, int i10) {
        return m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(null, fontWeight, i10);
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: createNamed-RetOiIg */
    public android.graphics.Typeface mo6445createNamedRetOiIg(GenericFontFamily genericFontFamily, FontWeight fontWeight, int i10) {
        android.graphics.Typeface typefaceM6449loadNamedFromTypefaceCacheOrNullRetOiIg = m6449loadNamedFromTypefaceCacheOrNullRetOiIg(PlatformTypefaces_androidKt.getWeightSuffixForFallbackFamilyName(genericFontFamily.getName(), fontWeight), fontWeight, i10);
        return typefaceM6449loadNamedFromTypefaceCacheOrNullRetOiIg == null ? m6447createAndroidTypefaceUsingTypefaceStyleRetOiIg(genericFontFamily.getName(), fontWeight, i10) : typefaceM6449loadNamedFromTypefaceCacheOrNullRetOiIg;
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* JADX INFO: renamed from: optionalOnDeviceFontFamilyByName-78DK7lM */
    public android.graphics.Typeface mo6446optionalOnDeviceFontFamilyByName78DK7lM(String str, FontWeight fontWeight, int i10, FontVariation.Settings settings, Context context) {
        FontFamily.Companion companion = FontFamily.Companion;
        return PlatformTypefaces_androidKt.setFontVariationSettings(s.b(str, companion.getSansSerif().getName()) ? mo6445createNamedRetOiIg(companion.getSansSerif(), fontWeight, i10) : s.b(str, companion.getSerif().getName()) ? mo6445createNamedRetOiIg(companion.getSerif(), fontWeight, i10) : s.b(str, companion.getMonospace().getName()) ? mo6445createNamedRetOiIg(companion.getMonospace(), fontWeight, i10) : s.b(str, companion.getCursive().getName()) ? mo6445createNamedRetOiIg(companion.getCursive(), fontWeight, i10) : m6449loadNamedFromTypefaceCacheOrNullRetOiIg(str, fontWeight, i10), settings, context);
    }
}
