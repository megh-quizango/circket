package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.Bullet;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.style.BaselineShiftSpan;
import androidx.compose.ui.text.android.style.FontFeatureSpan;
import androidx.compose.ui.text.android.style.LetterSpacingSpanEm;
import androidx.compose.ui.text.android.style.LetterSpacingSpanPx;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.android.style.ShadowSpan;
import androidx.compose.ui.text.android.style.SkewXSpan;
import androidx.compose.ui.text.android.style.TextDecorationSpan;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.style.CustomBulletSpan;
import androidx.compose.ui.text.platform.style.DrawStyleSpan;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import ba.c0;
import d9.o;
import d9.r0;
import ga.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import s9.f;
import s9.g;
import u9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SpannableExtensions_androidKt {
    /* JADX INFO: renamed from: createLetterSpacingSpan-eAf_CNQ, reason: not valid java name */
    private static final MetricAffectingSpan m6579createLetterSpacingSpaneAf_CNQ(long j10, Density density) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            return new LetterSpacingSpanPx(density.mo373toPxR2X_6o(j10));
        }
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
            return new LetterSpacingSpanEm(TextUnit.m7033getValueimpl(j10));
        }
        return null;
    }

    public static final void flattenFontStylesAndApply(SpanStyle spanStyle, List<AnnotatedString.Range<SpanStyle>> list, f fVar) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            fVar.invoke(merge(spanStyle, list.get(0).getItem()), Integer.valueOf(list.get(0).getStart()), Integer.valueOf(list.get(0).getEnd()));
            return;
        }
        int size = list.size();
        int i10 = size * 2;
        int[] iArr = new int[i10];
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            AnnotatedString.Range<SpanStyle> range = list.get(i11);
            iArr[i11] = range.getStart();
            iArr[i11 + size] = range.getEnd();
        }
        if (i10 > 1) {
            Arrays.sort(iArr);
        }
        if (i10 == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        int i12 = iArr[0];
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = iArr[i13];
            if (i14 != i12) {
                int size3 = list.size();
                SpanStyle spanStyleMerge = spanStyle;
                for (int i15 = 0; i15 < size3; i15++) {
                    AnnotatedString.Range<SpanStyle> range2 = list.get(i15);
                    if (range2.getStart() != range2.getEnd() && AnnotatedStringKt.intersect(i12, i14, range2.getStart(), range2.getEnd())) {
                        spanStyleMerge = merge(spanStyleMerge, range2.getItem());
                    }
                }
                if (spanStyleMerge != null) {
                    fVar.invoke(spanStyleMerge, Integer.valueOf(i12), Integer.valueOf(i14));
                }
                i12 = i14;
            }
        }
    }

    private static final boolean getNeedsLetterSpacingSpan(SpanStyle spanStyle) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(spanStyle.m6251getLetterSpacingXSAIIZE());
        TextUnitType.Companion companion = TextUnitType.Companion;
        return TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA()) || TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(spanStyle.m6251getLetterSpacingXSAIIZE()), companion.m7065getEmUIouoOA());
    }

    private static final boolean hasFontAttributes(TextStyle textStyle) {
        return TextPaintExtensions_androidKt.hasFontAttributes(textStyle.toSpanStyle()) || textStyle.m6339getFontSynthesisZQGJjVo() != null;
    }

    private static final boolean isNonLinearFontScalingActive(Density density) {
        return ((double) density.getFontScale()) > 1.05d;
    }

    private static final SpanStyle merge(SpanStyle spanStyle, SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.merge(spanStyle2);
    }

    /* JADX INFO: renamed from: resolveBulletTextUnitToPx-o2QH7mI, reason: not valid java name */
    private static final float m6580resolveBulletTextUnitToPxo2QH7mI(long j10, float f, Density density) {
        if (TextUnit.m7030equalsimpl0(j10, TextUnit.Companion.m7044getUnspecifiedXSAIIZE())) {
            return f;
        }
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            return density.mo373toPxR2X_6o(j10);
        }
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
            return TextUnit.m7033getValueimpl(j10) * f;
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    private static final float m6581resolveLineHeightInPxo2QH7mI(long j10, float f, Density density) {
        float fM7033getValueimpl;
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            if (!isNonLinearFontScalingActive(density)) {
                return density.mo373toPxR2X_6o(j10);
            }
            fM7033getValueimpl = TextUnit.m7033getValueimpl(j10) / TextUnit.m7033getValueimpl(density.mo377toSpkPz2Gy4(f));
        } else {
            if (!TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
                return Float.NaN;
            }
            fM7033getValueimpl = TextUnit.m7033getValueimpl(j10);
        }
        return fM7033getValueimpl * f;
    }

    /* JADX INFO: renamed from: setBackground-RPmYEkk, reason: not valid java name */
    public static final void m6582setBackgroundRPmYEkk(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            setSpan(spannable, new BackgroundColorSpan(ColorKt.m4186toArgb8_81llA(j10)), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setBaselineShift-0ocSgnM, reason: not valid java name */
    private static final void m6583setBaselineShift0ocSgnM(Spannable spannable, BaselineShift baselineShift, int i10, int i11) {
        if (baselineShift != null) {
            setSpan(spannable, new BaselineShiftSpan(baselineShift.m6601unboximpl()), i10, i11);
        }
    }

    private static final void setBrush(Spannable spannable, Brush brush, float f, int i10, int i11) {
        if (brush != null) {
            if (brush instanceof SolidColor) {
                m6584setColorRPmYEkk(spannable, ((SolidColor) brush).m4483getValue0d7_KjU(), i10, i11);
            } else {
                if (!(brush instanceof ShaderBrush)) {
                    throw new o();
                }
                setSpan(spannable, new ShaderBrushSpan((ShaderBrush) brush, f), i10, i11);
            }
        }
    }

    public static final void setBulletSpans(Spannable spannable, List<? extends AnnotatedString.Range<? extends AnnotatedString.Annotation>> list, float f, Density density, TextIndent textIndent) {
        Density density2 = density;
        float fM7033getValueimpl = 0.0f;
        if (textIndent != null) {
            long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(textIndent.m6747getFirstLineXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
                fM7033getValueimpl = density2.mo373toPxR2X_6o(textIndent.m6747getFirstLineXSAIIZE());
            } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
                fM7033getValueimpl = TextUnit.m7033getValueimpl(textIndent.m6747getFirstLineXSAIIZE()) * f;
            }
        }
        float f8 = fM7033getValueimpl;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            AnnotatedString.Range<? extends AnnotatedString.Annotation> range = list.get(i10);
            AnnotatedString.Annotation item = range.getItem();
            Bullet bullet = item instanceof Bullet ? (Bullet) item : null;
            if (bullet != null) {
                float fM6580resolveBulletTextUnitToPxo2QH7mI = m6580resolveBulletTextUnitToPxo2QH7mI(bullet.m6149getWidthXSAIIZE(), f, density2);
                float fM6580resolveBulletTextUnitToPxo2QH7mI2 = m6580resolveBulletTextUnitToPxo2QH7mI(bullet.m6147getHeightXSAIIZE(), f, density2);
                float fM6580resolveBulletTextUnitToPxo2QH7mI3 = m6580resolveBulletTextUnitToPxo2QH7mI(bullet.m6148getPaddingXSAIIZE(), f, density2);
                if (!Float.isNaN(fM6580resolveBulletTextUnitToPxo2QH7mI) && !Float.isNaN(fM6580resolveBulletTextUnitToPxo2QH7mI2) && !Float.isNaN(fM6580resolveBulletTextUnitToPxo2QH7mI3)) {
                    setSpan(spannable, new CustomBulletSpan(bullet.getShape(), fM6580resolveBulletTextUnitToPxo2QH7mI, fM6580resolveBulletTextUnitToPxo2QH7mI2, fM6580resolveBulletTextUnitToPxo2QH7mI3, bullet.getBrush(), bullet.getAlpha(), bullet.getDrawStyle(), density2, f8), range.getStart(), range.getEnd());
                }
            }
            i10++;
            density2 = density;
        }
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m6584setColorRPmYEkk(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            setSpan(spannable, new ForegroundColorSpan(ColorKt.m4186toArgb8_81llA(j10)), i10, i11);
        }
    }

    private static final void setDrawStyle(Spannable spannable, DrawStyle drawStyle, int i10, int i11) {
        if (drawStyle != null) {
            setSpan(spannable, new DrawStyleSpan(drawStyle), i10, i11);
        }
    }

    private static final void setFontAttributes(Spannable spannable, TextStyle textStyle, List<? extends AnnotatedString.Range<? extends AnnotatedString.Annotation>> list, g gVar) {
        SpanStyle spanStyle;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<? extends AnnotatedString.Annotation> range = list.get(i10);
            if ((range.getItem() instanceof SpanStyle) && (TextPaintExtensions_androidKt.hasFontAttributes((SpanStyle) range.getItem()) || ((SpanStyle) range.getItem()).m6250getFontSynthesisZQGJjVo() != null)) {
                arrayList.add(range);
            }
        }
        if (hasFontAttributes(textStyle)) {
            long j10 = 0;
            long j11 = 0;
            spanStyle = new SpanStyle(j10, j11, textStyle.getFontWeight(), textStyle.m6338getFontStyle4Lr2A7w(), textStyle.m6339getFontSynthesisZQGJjVo(), textStyle.getFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65475, (k) null);
        } else {
            spanStyle = null;
        }
        flattenFontStylesAndApply(spanStyle, arrayList, new b(1, spannable, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 setFontAttributes$lambda$12(Spannable spannable, g gVar, SpanStyle spanStyle, int i10, int i11) {
        FontFamily fontFamily = spanStyle.getFontFamily();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        FontStyle fontStyleM6249getFontStyle4Lr2A7w = spanStyle.m6249getFontStyle4Lr2A7w();
        FontStyle fontStyleM6414boximpl = FontStyle.m6414boximpl(fontStyleM6249getFontStyle4Lr2A7w != null ? fontStyleM6249getFontStyle4Lr2A7w.m6420unboximpl() : FontStyle.Companion.m6424getNormal_LCdwA());
        FontSynthesis fontSynthesisM6250getFontSynthesisZQGJjVo = spanStyle.m6250getFontSynthesisZQGJjVo();
        spannable.setSpan(new TypefaceSpan((Typeface) gVar.invoke(fontFamily, fontWeight, fontStyleM6414boximpl, FontSynthesis.m6425boximpl(fontSynthesisM6250getFontSynthesisZQGJjVo != null ? fontSynthesisM6250getFontSynthesisZQGJjVo.m6433unboximpl() : FontSynthesis.Companion.m6434getAllGVVA2EU()))), i10, i11, 33);
        return r0.f1833a;
    }

    private static final void setFontFeatureSettings(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            setSpan(spannable, new FontFeatureSpan(str), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m6585setFontSizeKmRG4DE(Spannable spannable, long j10, Density density, int i10, int i11) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            setSpan(spannable, new AbsoluteSizeSpan(c.b(density.mo373toPxR2X_6o(j10)), false), i10, i11);
        } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
            setSpan(spannable, new RelativeSizeSpan(TextUnit.m7033getValueimpl(j10)), i10, i11);
        }
    }

    private static final void setGeometricTransform(Spannable spannable, TextGeometricTransform textGeometricTransform, int i10, int i11) {
        if (textGeometricTransform != null) {
            setSpan(spannable, new ScaleXSpan(textGeometricTransform.getScaleX()), i10, i11);
            setSpan(spannable, new SkewXSpan(textGeometricTransform.getSkewX()), i10, i11);
        }
    }

    /* JADX INFO: renamed from: setLineHeight-KmRG4DE, reason: not valid java name */
    public static final void m6586setLineHeightKmRG4DE(Spannable spannable, long j10, float f, Density density, LineHeightStyle lineHeightStyle) {
        float fM6581resolveLineHeightInPxo2QH7mI = m6581resolveLineHeightInPxo2QH7mI(j10, f, density);
        if (Float.isNaN(fM6581resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new LineHeightStyleSpan(fM6581resolveLineHeightInPxo2QH7mI, 0, (spannable.length() == 0 || c0.U(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.Trim.m6708isTrimFirstLineTopimpl$ui_text(lineHeightStyle.m6682getTrimEVpEnUU()), LineHeightStyle.Trim.m6709isTrimLastLineBottomimpl$ui_text(lineHeightStyle.m6682getTrimEVpEnUU()), lineHeightStyle.m6680getAlignmentPIaL0Z0(), LineHeightStyle.Mode.m6697equalsimpl0(lineHeightStyle.m6681getModelzQqcRY(), LineHeightStyle.Mode.Companion.m6702getMinimumlzQqcRY())), 0, spannable.length());
    }

    /* JADX INFO: renamed from: setLineHeight-r9BaKPg, reason: not valid java name */
    public static final void m6587setLineHeightr9BaKPg(Spannable spannable, long j10, float f, Density density) {
        float fM6581resolveLineHeightInPxo2QH7mI = m6581resolveLineHeightInPxo2QH7mI(j10, f, density);
        if (Float.isNaN(fM6581resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new LineHeightSpan(fM6581resolveLineHeightInPxo2QH7mI), 0, spannable.length());
    }

    public static final void setLocaleList(Spannable spannable, LocaleList localeList, int i10, int i11) {
        if (localeList != null) {
            setSpan(spannable, LocaleListHelperMethods.INSTANCE.localeSpan(localeList), i10, i11);
        }
    }

    private static final void setShadow(Spannable spannable, Shadow shadow, int i10, int i11) {
        if (shadow != null) {
            setSpan(spannable, new ShadowSpan(ColorKt.m4186toArgb8_81llA(shadow.m4471getColor0d7_KjU()), Float.intBitsToFloat((int) (shadow.m4472getOffsetF1C5BW0() >> 32)), Float.intBitsToFloat((int) (shadow.m4472getOffsetF1C5BW0() & 4294967295L)), TextPaintExtensions_androidKt.correctBlurRadius(shadow.getBlurRadius())), i10, i11);
        }
    }

    public static final void setSpan(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }

    private static final void setSpanStyle(Spannable spannable, SpanStyle spanStyle, int i10, int i11, Density density) {
        m6583setBaselineShift0ocSgnM(spannable, spanStyle.m6246getBaselineShift5SSeXJ0(), i10, i11);
        m6584setColorRPmYEkk(spannable, spanStyle.m6247getColor0d7_KjU(), i10, i11);
        setBrush(spannable, spanStyle.getBrush(), spanStyle.getAlpha(), i10, i11);
        setTextDecoration(spannable, spanStyle.getTextDecoration(), i10, i11);
        m6585setFontSizeKmRG4DE(spannable, spanStyle.m6248getFontSizeXSAIIZE(), density, i10, i11);
        setFontFeatureSettings(spannable, spanStyle.getFontFeatureSettings(), i10, i11);
        setGeometricTransform(spannable, spanStyle.getTextGeometricTransform(), i10, i11);
        setLocaleList(spannable, spanStyle.getLocaleList(), i10, i11);
        m6582setBackgroundRPmYEkk(spannable, spanStyle.m6245getBackground0d7_KjU(), i10, i11);
        setShadow(spannable, spanStyle.getShadow(), i10, i11);
        setDrawStyle(spannable, spanStyle.getDrawStyle(), i10, i11);
    }

    public static final void setSpanStyles(Spannable spannable, TextStyle textStyle, List<? extends AnnotatedString.Range<? extends AnnotatedString.Annotation>> list, Density density, g gVar) {
        MetricAffectingSpan metricAffectingSpanM6579createLetterSpacingSpaneAf_CNQ;
        setFontAttributes(spannable, textStyle, list, gVar);
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            AnnotatedString.Range<? extends AnnotatedString.Annotation> range = list.get(i10);
            if (range.getItem() instanceof SpanStyle) {
                int start = range.getStart();
                int end = range.getEnd();
                if (start >= 0 && start < spannable.length() && end > start && end <= spannable.length()) {
                    setSpanStyle(spannable, (SpanStyle) range.getItem(), start, end, density);
                    if (getNeedsLetterSpacingSpan((SpanStyle) range.getItem())) {
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                AnnotatedString.Range<? extends AnnotatedString.Annotation> range2 = list.get(i11);
                AnnotatedString.Annotation item = range2.getItem();
                if (item instanceof SpanStyle) {
                    int start2 = range2.getStart();
                    int end2 = range2.getEnd();
                    if (start2 >= 0 && start2 < spannable.length() && end2 > start2 && end2 <= spannable.length() && (metricAffectingSpanM6579createLetterSpacingSpaneAf_CNQ = m6579createLetterSpacingSpaneAf_CNQ(((SpanStyle) item).m6251getLetterSpacingXSAIIZE(), density)) != null) {
                        setSpan(spannable, metricAffectingSpanM6579createLetterSpacingSpaneAf_CNQ, start2, end2);
                    }
                }
            }
        }
    }

    public static final void setTextDecoration(Spannable spannable, TextDecoration textDecoration, int i10, int i11) {
        if (textDecoration != null) {
            TextDecoration.Companion companion = TextDecoration.Companion;
            setSpan(spannable, new TextDecorationSpan(textDecoration.contains(companion.getUnderline()), textDecoration.contains(companion.getLineThrough())), i10, i11);
        }
    }

    public static final void setTextIndent(Spannable spannable, TextIndent textIndent, float f, Density density) {
        if (textIndent != null) {
            if ((TextUnit.m7030equalsimpl0(textIndent.m6747getFirstLineXSAIIZE(), TextUnitKt.getSp(0)) && TextUnit.m7030equalsimpl0(textIndent.m6748getRestLineXSAIIZE(), TextUnitKt.getSp(0))) || TextUnit.m7031getRawTypeimpl(textIndent.m6747getFirstLineXSAIIZE()) == 0 || TextUnit.m7031getRawTypeimpl(textIndent.m6748getRestLineXSAIIZE()) == 0) {
                return;
            }
            long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(textIndent.m6747getFirstLineXSAIIZE());
            TextUnitType.Companion companion = TextUnitType.Companion;
            float fM7033getValueimpl = 0.0f;
            float fMo373toPxR2X_6o = TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA()) ? density.mo373toPxR2X_6o(textIndent.m6747getFirstLineXSAIIZE()) : TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA()) ? TextUnit.m7033getValueimpl(textIndent.m6747getFirstLineXSAIIZE()) * f : 0.0f;
            long jM7032getTypeUIouoOA2 = TextUnit.m7032getTypeUIouoOA(textIndent.m6748getRestLineXSAIIZE());
            if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA2, companion.m7066getSpUIouoOA())) {
                fM7033getValueimpl = density.mo373toPxR2X_6o(textIndent.m6748getRestLineXSAIIZE());
            } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA2, companion.m7065getEmUIouoOA())) {
                fM7033getValueimpl = TextUnit.m7033getValueimpl(textIndent.m6748getRestLineXSAIIZE()) * f;
            }
            setSpan(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fMo373toPxR2X_6o), (int) Math.ceil(fM7033getValueimpl)), 0, spannable.length());
        }
    }
}
