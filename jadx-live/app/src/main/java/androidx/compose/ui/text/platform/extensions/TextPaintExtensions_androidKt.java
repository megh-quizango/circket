package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextPaintExtensions_androidKt {
    public static final SpanStyle applySpanStyle(AndroidTextPaint androidTextPaint, SpanStyle spanStyle, g gVar, Density density, boolean z10) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(spanStyle.m6248getFontSizeXSAIIZE());
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            androidTextPaint.setTextSize(density.mo373toPxR2X_6o(spanStyle.m6248getFontSizeXSAIIZE()));
        } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
            androidTextPaint.setTextSize(TextUnit.m7033getValueimpl(spanStyle.m6248getFontSizeXSAIIZE()) * androidTextPaint.getTextSize());
        }
        if (hasFontAttributes(spanStyle)) {
            FontFamily fontFamily = spanStyle.getFontFamily();
            FontWeight fontWeight = spanStyle.getFontWeight();
            if (fontWeight == null) {
                fontWeight = FontWeight.Companion.getNormal();
            }
            FontStyle fontStyleM6249getFontStyle4Lr2A7w = spanStyle.m6249getFontStyle4Lr2A7w();
            FontStyle fontStyleM6414boximpl = FontStyle.m6414boximpl(fontStyleM6249getFontStyle4Lr2A7w != null ? fontStyleM6249getFontStyle4Lr2A7w.m6420unboximpl() : FontStyle.Companion.m6424getNormal_LCdwA());
            FontSynthesis fontSynthesisM6250getFontSynthesisZQGJjVo = spanStyle.m6250getFontSynthesisZQGJjVo();
            androidTextPaint.setTypeface((Typeface) gVar.invoke(fontFamily, fontWeight, fontStyleM6414boximpl, FontSynthesis.m6425boximpl(fontSynthesisM6250getFontSynthesisZQGJjVo != null ? fontSynthesisM6250getFontSynthesisZQGJjVo.m6433unboximpl() : FontSynthesis.Companion.m6434getAllGVVA2EU())));
        }
        if (spanStyle.getLocaleList() != null && !s.b(spanStyle.getLocaleList(), LocaleList.Companion.getCurrent())) {
            LocaleListHelperMethods.INSTANCE.setTextLocales(androidTextPaint, spanStyle.getLocaleList());
        }
        if (spanStyle.getFontFeatureSettings() != null && !s.b(spanStyle.getFontFeatureSettings(), "")) {
            androidTextPaint.setFontFeatureSettings(spanStyle.getFontFeatureSettings());
        }
        if (spanStyle.getTextGeometricTransform() != null && !s.b(spanStyle.getTextGeometricTransform(), TextGeometricTransform.Companion.getNone$ui_text())) {
            androidTextPaint.setTextScaleX(spanStyle.getTextGeometricTransform().getScaleX() * androidTextPaint.getTextScaleX());
            androidTextPaint.setTextSkewX(spanStyle.getTextGeometricTransform().getSkewX() + androidTextPaint.getTextSkewX());
        }
        androidTextPaint.m6573setColor8_81llA(spanStyle.m6247getColor0d7_KjU());
        androidTextPaint.m6571setBrush12SF9DM(spanStyle.getBrush(), Size.Companion.m3965getUnspecifiedNHjbRc(), spanStyle.getAlpha());
        androidTextPaint.setShadow(spanStyle.getShadow());
        androidTextPaint.setTextDecoration(spanStyle.getTextDecoration());
        androidTextPaint.setDrawStyle(spanStyle.getDrawStyle());
        if (TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(spanStyle.m6251getLetterSpacingXSAIIZE()), companion.m7066getSpUIouoOA()) && TextUnit.m7033getValueimpl(spanStyle.m6251getLetterSpacingXSAIIZE()) != 0.0f) {
            float textScaleX = androidTextPaint.getTextScaleX() * androidTextPaint.getTextSize();
            float fMo373toPxR2X_6o = density.mo373toPxR2X_6o(spanStyle.m6251getLetterSpacingXSAIIZE());
            if (textScaleX != 0.0f) {
                androidTextPaint.setLetterSpacing(fMo373toPxR2X_6o / textScaleX);
            }
        } else if (TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(spanStyle.m6251getLetterSpacingXSAIIZE()), companion.m7065getEmUIouoOA())) {
            androidTextPaint.setLetterSpacing(TextUnit.m7033getValueimpl(spanStyle.m6251getLetterSpacingXSAIIZE()));
        }
        return m6588generateFallbackSpanStyle62GTOB8(spanStyle.m6251getLetterSpacingXSAIIZE(), z10, spanStyle.m6245getBackground0d7_KjU(), spanStyle.m6246getBaselineShift5SSeXJ0());
    }

    public static /* synthetic */ SpanStyle applySpanStyle$default(AndroidTextPaint androidTextPaint, SpanStyle spanStyle, g gVar, Density density, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return applySpanStyle(androidTextPaint, spanStyle, gVar, density, z10);
    }

    public static final float correctBlurRadius(float f) {
        if (f == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f;
    }

    /* JADX INFO: renamed from: generateFallbackSpanStyle-62GTOB8, reason: not valid java name */
    private static final SpanStyle m6588generateFallbackSpanStyle62GTOB8(long j10, boolean z10, long j11, BaselineShift baselineShift) {
        long jM4168getUnspecified0d7_KjU = j11;
        boolean z11 = false;
        boolean z12 = z10 && TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), TextUnitType.Companion.m7066getSpUIouoOA()) && TextUnit.m7033getValueimpl(j10) != 0.0f;
        Color.Companion companion = Color.Companion;
        boolean z13 = (Color.m4133equalsimpl0(jM4168getUnspecified0d7_KjU, companion.m4168getUnspecified0d7_KjU()) || Color.m4133equalsimpl0(jM4168getUnspecified0d7_KjU, companion.m4167getTransparent0d7_KjU())) ? false : true;
        if (baselineShift != null) {
            if (!BaselineShift.m6598equalsimpl0(baselineShift.m6601unboximpl(), BaselineShift.Companion.m6605getNoney9eOQZs())) {
                z11 = true;
            }
        }
        if (!z12 && !z13 && !z11) {
            return null;
        }
        long jM7044getUnspecifiedXSAIIZE = z12 ? j10 : TextUnit.Companion.m7044getUnspecifiedXSAIIZE();
        if (!z13) {
            jM4168getUnspecified0d7_KjU = companion.m4168getUnspecified0d7_KjU();
        }
        return new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, jM7044getUnspecifiedXSAIIZE, z11 ? baselineShift : null, (TextGeometricTransform) null, (LocaleList) null, jM4168getUnspecified0d7_KjU, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63103, (k) null);
    }

    public static final boolean hasFontAttributes(SpanStyle spanStyle) {
        return (spanStyle.getFontFamily() == null && spanStyle.m6249getFontStyle4Lr2A7w() == null && spanStyle.getFontWeight() == null) ? false : true;
    }

    public static final void setTextMotion(AndroidTextPaint androidTextPaint, TextMotion textMotion) {
        if (textMotion == null) {
            textMotion = TextMotion.Companion.getStatic();
        }
        androidTextPaint.setFlags(textMotion.getSubpixelTextPositioning$ui_text() ? androidTextPaint.getFlags() | 128 : androidTextPaint.getFlags() & (-129));
        int iM6751getLinearity4e0Vf04$ui_text = textMotion.m6751getLinearity4e0Vf04$ui_text();
        TextMotion.Linearity.Companion companion = TextMotion.Linearity.Companion;
        if (TextMotion.Linearity.m6755equalsimpl0(iM6751getLinearity4e0Vf04$ui_text, companion.m6760getLinear4e0Vf04())) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
        } else if (TextMotion.Linearity.m6755equalsimpl0(iM6751getLinearity4e0Vf04$ui_text, companion.m6759getFontHinting4e0Vf04())) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
        } else if (!TextMotion.Linearity.m6755equalsimpl0(iM6751getLinearity4e0Vf04$ui_text, companion.m6761getNone4e0Vf04())) {
            androidTextPaint.getFlags();
        } else {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        }
    }
}
