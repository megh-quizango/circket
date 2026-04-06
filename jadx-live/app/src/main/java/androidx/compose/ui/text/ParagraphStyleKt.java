package androidx.compose.ui.text;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextIndentKt;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ParagraphStyleKt {
    private static final long DefaultLineHeight = TextUnit.Companion.m7044getUnspecifiedXSAIIZE();

    /* JADX INFO: renamed from: fastMerge-j5T8yCg, reason: not valid java name */
    public static final ParagraphStyle m6214fastMergej5T8yCg(ParagraphStyle paragraphStyle, int i10, int i11, long j10, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i12, int i13, TextMotion textMotion) {
        long j11;
        long j12;
        int iM6211getTextAligne0LSkKk = i10;
        TextIndent textIndent2 = textIndent;
        TextAlign.Companion companion = TextAlign.Companion;
        if (TextAlign.m6719equalsimpl0(iM6211getTextAligne0LSkKk, companion.m6729getUnspecifiede0LSkKk()) || TextAlign.m6719equalsimpl0(iM6211getTextAligne0LSkKk, paragraphStyle.m6211getTextAligne0LSkKk())) {
            if (TextUnit.m7031getRawTypeimpl(j10) == 0) {
                j11 = 0;
                j12 = j10;
            } else {
                j11 = 0;
                j12 = j10;
                if (TextUnit.m7030equalsimpl0(j12, paragraphStyle.m6209getLineHeightXSAIIZE())) {
                }
            }
            if ((textIndent2 == null || textIndent2.equals(paragraphStyle.getTextIndent())) && ((TextDirection.m6733equalsimpl0(i11, TextDirection.Companion.m6742getUnspecifieds_7Xco()) || TextDirection.m6733equalsimpl0(i11, paragraphStyle.m6213getTextDirections_7Xco())) && ((platformParagraphStyle == null || platformParagraphStyle.equals(paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || lineHeightStyle.equals(paragraphStyle.getLineHeightStyle())) && ((LineBreak.m6630equalsimpl0(i12, LineBreak.Companion.m6644getUnspecifiedrAG3T2k()) || LineBreak.m6630equalsimpl0(i12, paragraphStyle.m6208getLineBreakrAG3T2k())) && ((Hyphens.m6617equalsimpl0(i13, Hyphens.Companion.m6623getUnspecifiedvmbZdU8()) || Hyphens.m6617equalsimpl0(i13, paragraphStyle.m6206getHyphensvmbZdU8())) && (textMotion == null || textMotion.equals(paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j11 = 0;
            j12 = j10;
        }
        long jM6209getLineHeightXSAIIZE = TextUnit.m7031getRawTypeimpl(j12) == j11 ? paragraphStyle.m6209getLineHeightXSAIIZE() : j12;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (TextAlign.m6719equalsimpl0(iM6211getTextAligne0LSkKk, companion.m6729getUnspecifiede0LSkKk())) {
            iM6211getTextAligne0LSkKk = paragraphStyle.m6211getTextAligne0LSkKk();
        }
        return new ParagraphStyle(iM6211getTextAligne0LSkKk, !TextDirection.m6733equalsimpl0(i11, TextDirection.Companion.m6742getUnspecifieds_7Xco()) ? i11 : paragraphStyle.m6213getTextDirections_7Xco(), jM6209getLineHeightXSAIIZE, textIndent3, mergePlatformStyle(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !LineBreak.m6630equalsimpl0(i12, LineBreak.Companion.m6644getUnspecifiedrAG3T2k()) ? i12 : paragraphStyle.m6208getLineBreakrAG3T2k(), !Hyphens.m6617equalsimpl0(i13, Hyphens.Companion.m6623getUnspecifiedvmbZdU8()) ? i13 : paragraphStyle.m6206getHyphensvmbZdU8(), textMotion == null ? paragraphStyle.getTextMotion() : textMotion, (k) null);
    }

    @Stable
    public static final ParagraphStyle lerp(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f) {
        int iM6722unboximpl = ((TextAlign) SpanStyleKt.lerpDiscrete(TextAlign.m6716boximpl(paragraphStyle.m6211getTextAligne0LSkKk()), TextAlign.m6716boximpl(paragraphStyle2.m6211getTextAligne0LSkKk()), f)).m6722unboximpl();
        int iM6736unboximpl = ((TextDirection) SpanStyleKt.lerpDiscrete(TextDirection.m6730boximpl(paragraphStyle.m6213getTextDirections_7Xco()), TextDirection.m6730boximpl(paragraphStyle2.m6213getTextDirections_7Xco()), f)).m6736unboximpl();
        long jM6253lerpTextUnitInheritableC3pnCVY = SpanStyleKt.m6253lerpTextUnitInheritableC3pnCVY(paragraphStyle.m6209getLineHeightXSAIIZE(), paragraphStyle2.m6209getLineHeightXSAIIZE(), f);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.Companion.getNone();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.Companion.getNone();
        }
        return new ParagraphStyle(iM6722unboximpl, iM6736unboximpl, jM6253lerpTextUnitInheritableC3pnCVY, TextIndentKt.lerp(textIndent, textIndent2, f), lerpPlatformStyle(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f), (LineHeightStyle) SpanStyleKt.lerpDiscrete(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f), ((LineBreak) SpanStyleKt.lerpDiscrete(LineBreak.m6624boximpl(paragraphStyle.m6208getLineBreakrAG3T2k()), LineBreak.m6624boximpl(paragraphStyle2.m6208getLineBreakrAG3T2k()), f)).m6636unboximpl(), ((Hyphens) SpanStyleKt.lerpDiscrete(Hyphens.m6614boximpl(paragraphStyle.m6206getHyphensvmbZdU8()), Hyphens.m6614boximpl(paragraphStyle2.m6206getHyphensvmbZdU8()), f)).m6620unboximpl(), (TextMotion) SpanStyleKt.lerpDiscrete(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f), (k) null);
    }

    private static final PlatformParagraphStyle lerpPlatformStyle(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f) {
        if (platformParagraphStyle == null && platformParagraphStyle2 == null) {
            return null;
        }
        if (platformParagraphStyle == null) {
            platformParagraphStyle = PlatformParagraphStyle.Companion.getDefault();
        }
        if (platformParagraphStyle2 == null) {
            platformParagraphStyle2 = PlatformParagraphStyle.Companion.getDefault();
        }
        return AndroidTextStyle_androidKt.lerp(platformParagraphStyle, platformParagraphStyle2, f);
    }

    private static final PlatformParagraphStyle mergePlatformStyle(ParagraphStyle paragraphStyle, PlatformParagraphStyle platformParagraphStyle) {
        return paragraphStyle.getPlatformStyle() == null ? platformParagraphStyle : platformParagraphStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().merge(platformParagraphStyle);
    }

    public static final ParagraphStyle resolveParagraphStyleDefaults(ParagraphStyle paragraphStyle, LayoutDirection layoutDirection) {
        int iM6211getTextAligne0LSkKk = paragraphStyle.m6211getTextAligne0LSkKk();
        TextAlign.Companion companion = TextAlign.Companion;
        int iM6728getStarte0LSkKk = TextAlign.m6719equalsimpl0(iM6211getTextAligne0LSkKk, companion.m6729getUnspecifiede0LSkKk()) ? companion.m6728getStarte0LSkKk() : paragraphStyle.m6211getTextAligne0LSkKk();
        int iM6352resolveTextDirectionIhaHGbI = TextStyleKt.m6352resolveTextDirectionIhaHGbI(layoutDirection, paragraphStyle.m6213getTextDirections_7Xco());
        long jM6209getLineHeightXSAIIZE = TextUnit.m7031getRawTypeimpl(paragraphStyle.m6209getLineHeightXSAIIZE()) == 0 ? DefaultLineHeight : paragraphStyle.m6209getLineHeightXSAIIZE();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.Companion.getNone();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int iM6208getLineBreakrAG3T2k = paragraphStyle.m6208getLineBreakrAG3T2k();
        LineBreak.Companion companion2 = LineBreak.Companion;
        int iM6643getSimplerAG3T2k = LineBreak.m6630equalsimpl0(iM6208getLineBreakrAG3T2k, companion2.m6644getUnspecifiedrAG3T2k()) ? companion2.m6643getSimplerAG3T2k() : paragraphStyle.m6208getLineBreakrAG3T2k();
        int iM6206getHyphensvmbZdU8 = paragraphStyle.m6206getHyphensvmbZdU8();
        Hyphens.Companion companion3 = Hyphens.Companion;
        int iM6622getNonevmbZdU8 = Hyphens.m6617equalsimpl0(iM6206getHyphensvmbZdU8, companion3.m6623getUnspecifiedvmbZdU8()) ? companion3.m6622getNonevmbZdU8() : paragraphStyle.m6206getHyphensvmbZdU8();
        TextMotion textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = TextMotion.Companion.getStatic();
        }
        return new ParagraphStyle(iM6728getStarte0LSkKk, iM6352resolveTextDirectionIhaHGbI, jM6209getLineHeightXSAIIZE, textIndent2, platformStyle, lineHeightStyle, iM6643getSimplerAG3T2k, iM6622getNonevmbZdU8, textMotion, (k) null);
    }
}
