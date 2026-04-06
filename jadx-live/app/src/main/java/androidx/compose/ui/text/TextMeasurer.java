package androidx.compose.ui.text;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import e9.p0;
import java.util.List;
import kotlin.jvm.internal.k;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class TextMeasurer {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int cacheSize;
    private final Density defaultDensity;
    private final FontFamily.Resolver defaultFontFamilyResolver;
    private final LayoutDirection defaultLayoutDirection;
    private final TextLayoutCache textLayoutCache;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextLayoutResult layout(TextLayoutInput textLayoutInput) {
            MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(textLayoutInput.getText(), TextStyleKt.resolveDefaults(textLayoutInput.getStyle(), textLayoutInput.getLayoutDirection()), textLayoutInput.getPlaceholders(), textLayoutInput.getDensity(), textLayoutInput.getFontFamilyResolver());
            int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(textLayoutInput.m6272getConstraintsmsEJaDk());
            int iM6792getMaxWidthimpl = ((textLayoutInput.getSoftWrap() || TextMeasurerKt.m6284isEllipsisMW5ApA(textLayoutInput.m6273getOverflowgIe3tQ8())) && Constraints.m6788getHasBoundedWidthimpl(textLayoutInput.m6272getConstraintsmsEJaDk())) ? Constraints.m6792getMaxWidthimpl(textLayoutInput.m6272getConstraintsmsEJaDk()) : Integer.MAX_VALUE;
            int maxLines = (textLayoutInput.getSoftWrap() || !TextMeasurerKt.m6284isEllipsisMW5ApA(textLayoutInput.m6273getOverflowgIe3tQ8())) ? textLayoutInput.getMaxLines() : 1;
            if (iM6794getMinWidthimpl != iM6792getMaxWidthimpl) {
                iM6792getMaxWidthimpl = h.c(ParagraphKt.ceilToInt(multiParagraphIntrinsics.getMaxIntrinsicWidth()), iM6794getMinWidthimpl, iM6792getMaxWidthimpl);
            }
            return new TextLayoutResult(textLayoutInput, new MultiParagraph(multiParagraphIntrinsics, Constraints.Companion.m6801fitPrioritizingWidthZbe2FdA(0, iM6792getMaxWidthimpl, 0, Constraints.m6791getMaxHeightimpl(textLayoutInput.m6272getConstraintsmsEJaDk())), maxLines, textLayoutInput.m6273getOverflowgIe3tQ8(), (k) null), ConstraintsKt.m6806constrain4WqzIAM(textLayoutInput.m6272getConstraintsmsEJaDk(), IntSize.m7005constructorimpl((((long) ((int) Math.ceil(r5.getWidth()))) << 32) | (((long) ((int) Math.ceil(r5.getHeight()))) & 4294967295L))), null);
        }

        private Companion() {
        }
    }

    public TextMeasurer(FontFamily.Resolver resolver, Density density, LayoutDirection layoutDirection, int i10) {
        this.defaultFontFamilyResolver = resolver;
        this.defaultDensity = density;
        this.defaultLayoutDirection = layoutDirection;
        this.cacheSize = i10;
        this.textLayoutCache = i10 > 0 ? new TextLayoutCache(i10) : null;
    }

    /* JADX INFO: renamed from: measure-wNUYSr0$default, reason: not valid java name */
    public static /* synthetic */ TextLayoutResult m6279measurewNUYSr0$default(TextMeasurer textMeasurer, String str, TextStyle textStyle, int i10, boolean z10, int i11, long j10, LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            textStyle = TextStyle.Companion.getDefault();
        }
        TextStyle textStyle2 = textStyle;
        if ((i12 & 4) != 0) {
            i10 = TextOverflow.Companion.m6774getClipgIe3tQ8();
        }
        return textMeasurer.m6281measurewNUYSr0(str, textStyle2, i10, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : j10, (i12 & 64) != 0 ? textMeasurer.defaultLayoutDirection : layoutDirection, (i12 & 128) != 0 ? textMeasurer.defaultDensity : density, (i12 & 256) != 0 ? textMeasurer.defaultFontFamilyResolver : resolver, (i12 & 512) != 0 ? false : z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: measure-xDpz5zY$default, reason: not valid java name */
    public static /* synthetic */ TextLayoutResult m6280measurexDpz5zY$default(TextMeasurer textMeasurer, AnnotatedString annotatedString, TextStyle textStyle, int i10, boolean z10, int i11, List list, long j10, LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            textStyle = TextStyle.Companion.getDefault();
        }
        return textMeasurer.m6282measurexDpz5zY(annotatedString, textStyle, (i12 & 4) != 0 ? TextOverflow.Companion.m6774getClipgIe3tQ8() : i10, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? p0.f1915j : list, (i12 & 64) != 0 ? ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null) : j10, (i12 & 128) != 0 ? textMeasurer.defaultLayoutDirection : layoutDirection, (i12 & 256) != 0 ? textMeasurer.defaultDensity : density, (i12 & 512) != 0 ? textMeasurer.defaultFontFamilyResolver : resolver, (i12 & 1024) != 0 ? false : z11);
    }

    @Stable
    /* JADX INFO: renamed from: measure-wNUYSr0, reason: not valid java name */
    public final TextLayoutResult m6281measurewNUYSr0(String str, TextStyle textStyle, int i10, boolean z10, int i11, long j10, LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, boolean z11) {
        return m6280measurexDpz5zY$default(this, new AnnotatedString(str, null, 2, null), textStyle, i10, z10, i11, null, j10, layoutDirection, density, resolver, z11, 32, null);
    }

    @Stable
    /* JADX INFO: renamed from: measure-xDpz5zY, reason: not valid java name */
    public final TextLayoutResult m6282measurexDpz5zY(AnnotatedString annotatedString, TextStyle textStyle, int i10, boolean z10, int i11, List<AnnotatedString.Range<Placeholder>> list, long j10, LayoutDirection layoutDirection, Density density, FontFamily.Resolver resolver, boolean z11) {
        TextLayoutCache textLayoutCache;
        TextLayoutInput textLayoutInput = new TextLayoutInput(annotatedString, textStyle, list, i11, z10, i10, density, layoutDirection, resolver, j10, (k) null);
        TextLayoutResult textLayoutResult = (z11 || (textLayoutCache = this.textLayoutCache) == null) ? null : textLayoutCache.get(textLayoutInput);
        if (textLayoutResult != null) {
            return textLayoutResult.m6275copyO0kMr_c(textLayoutInput, ConstraintsKt.m6806constrain4WqzIAM(j10, IntSize.m7005constructorimpl((((long) ParagraphKt.ceilToInt(textLayoutResult.getMultiParagraph().getWidth())) << 32) | (((long) ParagraphKt.ceilToInt(textLayoutResult.getMultiParagraph().getHeight())) & 4294967295L))));
        }
        TextLayoutResult textLayoutResultLayout = Companion.layout(textLayoutInput);
        TextLayoutCache textLayoutCache2 = this.textLayoutCache;
        if (textLayoutCache2 != null) {
            textLayoutCache2.put(textLayoutInput, textLayoutResultLayout);
        }
        return textLayoutResultLayout;
    }

    public /* synthetic */ TextMeasurer(FontFamily.Resolver resolver, Density density, LayoutDirection layoutDirection, int i10, int i11, k kVar) {
        this(resolver, density, layoutDirection, (i11 & 8) != 0 ? 8 : i10);
    }
}
