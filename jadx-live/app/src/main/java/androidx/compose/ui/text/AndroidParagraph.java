package androidx.compose.ui.text;

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.selection.WordBoundary_androidKt;
import androidx.compose.ui.text.android.selection.WordIterator;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.o;
import e9.p0;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class AndroidParagraph implements Paragraph {
    public static final int $stable = 8;
    private final CharSequence charSequence;
    private final long constraints;
    private final TextLayout layout;
    private final int maxLines;
    private final int overflow;
    private final AndroidParagraphIntrinsics paragraphIntrinsics;
    private final List<Rect> placeholderRects;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResolvedTextDirection.values().length];
            try {
                iArr[ResolvedTextDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResolvedTextDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i10, int i11, long j10, k kVar) {
        this(androidParagraphIntrinsics, i10, i11, j10);
    }

    private final TextLayout constructTextLayout(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        return new TextLayout(charSequence, getWidth(), getTextPaint$ui_text(), i10, truncateAt, this.paragraphIntrinsics.getTextDirectionHeuristic$ui_text(), 1.0f, 0.0f, AndroidParagraphHelper_androidKt.isIncludeFontPaddingEnabled(this.paragraphIntrinsics.getStyle()), true, i12, i14, i15, i16, i13, i11, null, null, this.paragraphIntrinsics.getLayoutIntrinsics$ui_text(), 196736, null);
    }

    public static /* synthetic */ TextLayout constructTextLayout$default(AndroidParagraph androidParagraph, int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence, int i17, Object obj) {
        return androidParagraph.constructTextLayout(i10, i11, truncateAt, i12, i13, i14, i15, i16, (i17 & 256) != 0 ? androidParagraph.charSequence : charSequence);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCharSequence$ui_text$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getRangeForRect_8_6BmAI$lambda$6(TextInclusionStrategy textInclusionStrategy, RectF rectF, RectF rectF2) {
        return textInclusionStrategy.isIncluded(RectHelper_androidKt.toComposeRect(rectF), RectHelper_androidKt.toComposeRect(rectF2));
    }

    private final ShaderBrushSpan[] getShaderBrushSpans(TextLayout textLayout) {
        if (!(textLayout.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = textLayout.getText();
        s.e(text, "null cannot be cast to non-null type android.text.Spanned");
        if (!hasSpan((Spanned) text, ShaderBrushSpan.class)) {
            return null;
        }
        CharSequence text2 = textLayout.getText();
        s.e(text2, "null cannot be cast to non-null type android.text.Spanned");
        return (ShaderBrushSpan[]) ((Spanned) text2).getSpans(0, textLayout.getText().length(), ShaderBrushSpan.class);
    }

    @VisibleForTesting
    public static /* synthetic */ void getTextLocale$ui_text$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getTextPaint$ui_text$annotations() {
    }

    private final boolean hasSpan(Spanned spanned, Class<?> cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    private final void paint(Canvas canvas) {
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        if (getDidExceedMaxLines()) {
            nativeCanvas.save();
            nativeCanvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.layout.paint(nativeCanvas);
        if (getDidExceedMaxLines()) {
            nativeCanvas.restore();
        }
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q, reason: not valid java name */
    public void mo6120fillBoundingBoxes8ffj60Q(long j10, float[] fArr, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        this.layout.fillBoundingBoxes(TextRange.m6304getMinimpl(j10), TextRange.m6303getMaximpl(j10), fArr, i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public ResolvedTextDirection getBidiRunDirection(int i10) {
        return this.layout.isRtlCharAt(i10) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public Rect getBoundingBox(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.charSequence.length()) {
            z10 = true;
        }
        if (!z10) {
            StringBuilder sbP = a5.a.p(i10, "offset(", ") is out of bounds [0,");
            sbP.append(this.charSequence.length());
            sbP.append(')');
            InlineClassHelperKt.throwIllegalArgumentException(sbP.toString());
        }
        RectF boundingBox = this.layout.getBoundingBox(i10);
        return new Rect(boundingBox.left, boundingBox.top, boundingBox.right, boundingBox.bottom);
    }

    public final CharSequence getCharSequence$ui_text() {
        return this.charSequence;
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long m6121getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public Rect getCursorRect(int i10) {
        if (!(i10 >= 0 && i10 <= this.charSequence.length())) {
            StringBuilder sbP = a5.a.p(i10, "offset(", ") is out of bounds [0,");
            sbP.append(this.charSequence.length());
            sbP.append(']');
            InlineClassHelperKt.throwIllegalArgumentException(sbP.toString());
        }
        float primaryHorizontal$default = TextLayout.getPrimaryHorizontal$default(this.layout, i10, false, 2, null);
        int lineForOffset = this.layout.getLineForOffset(i10);
        return new Rect(primaryHorizontal$default, this.layout.getLineTop(lineForOffset), primaryHorizontal$default, this.layout.getLineBottom(lineForOffset));
    }

    @Override // androidx.compose.ui.text.Paragraph
    public boolean getDidExceedMaxLines() {
        return this.layout.getDidExceedMaxLines();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getFirstBaseline() {
        return getLineBaseline(0);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getHeight() {
        return this.layout.getHeight();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getHorizontalPosition(int i10, boolean z10) {
        return z10 ? TextLayout.getPrimaryHorizontal$default(this.layout, i10, false, 2, null) : TextLayout.getSecondaryHorizontal$default(this.layout, i10, false, 2, null);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLastBaseline() {
        return getLineBaseline(getLineCount() - 1);
    }

    public final float getLineAscent$ui_text(int i10) {
        return this.layout.getLineAscent(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineBaseline(int i10) {
        return this.layout.getLineBaseline(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineBottom(int i10) {
        return this.layout.getLineBottom(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineCount() {
        return this.layout.getLineCount();
    }

    public final float getLineDescent$ui_text(int i10) {
        return this.layout.getLineDescent(i10);
    }

    public final int getLineEllipsisCount$ui_text(int i10) {
        return this.layout.getLineEllipsisCount(i10);
    }

    public final int getLineEllipsisOffset$ui_text(int i10) {
        return this.layout.getLineEllipsisOffset(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineEnd(int i10, boolean z10) {
        return z10 ? this.layout.getLineVisibleEnd(i10) : this.layout.getLineEnd(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineForOffset(int i10) {
        return this.layout.getLineForOffset(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineForVerticalPosition(float f) {
        return this.layout.getLineForVertical((int) f);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineHeight(int i10) {
        return this.layout.getLineHeight(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineLeft(int i10) {
        return this.layout.getLineLeft(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineRight(int i10) {
        return this.layout.getLineRight(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public int getLineStart(int i10) {
        return this.layout.getLineStart(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineTop(int i10) {
        return this.layout.getLineTop(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getLineWidth(int i10) {
        return this.layout.getLineWidth(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getMaxIntrinsicWidth() {
        return this.paragraphIntrinsics.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getMinIntrinsicWidth() {
        return this.paragraphIntrinsics.getMinIntrinsicWidth();
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public int mo6122getOffsetForPositionk4lQ0M(long j10) {
        return this.layout.getOffsetForHorizontal(this.layout.getLineForVertical((int) Float.intBitsToFloat((int) (4294967295L & j10))), Float.intBitsToFloat((int) (j10 >> 32)));
    }

    /* JADX INFO: renamed from: getOverflow-gIe3tQ8, reason: not valid java name */
    public final int m6123getOverflowgIe3tQ8() {
        return this.overflow;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public ResolvedTextDirection getParagraphDirection(int i10) {
        return this.layout.getParagraphDirection(this.layout.getLineForOffset(i10)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final AndroidParagraphIntrinsics getParagraphIntrinsics() {
        return this.paragraphIntrinsics;
    }

    @Override // androidx.compose.ui.text.Paragraph
    public Path getPathForRange(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.charSequence.length())) {
            StringBuilder sbO = a5.a.o(i10, i11, "start(", ") or end(", ") is out of range [0..");
            sbO.append(this.charSequence.length());
            sbO.append("], or start > end!");
            InlineClassHelperKt.throwIllegalArgumentException(sbO.toString());
        }
        android.graphics.Path path = new android.graphics.Path();
        this.layout.getSelectionPath(i10, i11, path);
        return AndroidPath_androidKt.asComposePath(path);
    }

    @Override // androidx.compose.ui.text.Paragraph
    public List<Rect> getPlaceholderRects() {
        return this.placeholderRects;
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public long mo6124getRangeForRect86BmAI(Rect rect, int i10, TextInclusionStrategy textInclusionStrategy) {
        int[] rangeForRect = this.layout.getRangeForRect(RectHelper_androidKt.toAndroidRectF(rect), AndroidParagraph_androidKt.m6140toLayoutTextGranularityduNsdkg(i10), new androidx.compose.runtime.snapshots.e(textInclusionStrategy, 1));
        return rangeForRect == null ? TextRange.Companion.m6311getZerod9O1mEE() : TextRangeKt.TextRange(rangeForRect[0], rangeForRect[1]);
    }

    public final Locale getTextLocale$ui_text() {
        return this.paragraphIntrinsics.getTextPaint$ui_text().getTextLocale();
    }

    public final AndroidTextPaint getTextPaint$ui_text() {
        return this.paragraphIntrinsics.getTextPaint$ui_text();
    }

    @Override // androidx.compose.ui.text.Paragraph
    public float getWidth() {
        return Constraints.m6792getMaxWidthimpl(this.constraints);
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    public long mo6125getWordBoundaryjx7JFs(int i10) {
        WordIterator wordIterator = this.layout.getWordIterator();
        return TextRangeKt.TextRange(WordBoundary_androidKt.getWordStart(wordIterator, i10), WordBoundary_androidKt.getWordEnd(wordIterator, i10));
    }

    @Override // androidx.compose.ui.text.Paragraph
    public boolean isLineEllipsized(int i10) {
        return this.layout.isLineEllipsized(i10);
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: paint-LG529CI, reason: not valid java name */
    public void mo6126paintLG529CI(Canvas canvas, long j10, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i10) {
        int iM6568getBlendMode0nO6VwU = getTextPaint$ui_text().m6568getBlendMode0nO6VwU();
        AndroidTextPaint textPaint$ui_text = getTextPaint$ui_text();
        textPaint$ui_text.m6573setColor8_81llA(j10);
        textPaint$ui_text.setShadow(shadow);
        textPaint$ui_text.setTextDecoration(textDecoration);
        textPaint$ui_text.setDrawStyle(drawStyle);
        textPaint$ui_text.m6570setBlendModes9anfk8(i10);
        paint(canvas);
        getTextPaint$ui_text().m6570setBlendModes9anfk8(iM6568getBlendMode0nO6VwU);
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: paint-RPmYEkk, reason: not valid java name */
    public void mo6127paintRPmYEkk(Canvas canvas, long j10, Shadow shadow, TextDecoration textDecoration) {
        AndroidTextPaint textPaint$ui_text = getTextPaint$ui_text();
        textPaint$ui_text.m6573setColor8_81llA(j10);
        textPaint$ui_text.setShadow(shadow);
        textPaint$ui_text.setTextDecoration(textDecoration);
        paint(canvas);
    }

    @Override // androidx.compose.ui.text.Paragraph
    /* JADX INFO: renamed from: paint-hn5TExg, reason: not valid java name */
    public void mo6128painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i10) {
        int iM6568getBlendMode0nO6VwU = getTextPaint$ui_text().m6568getBlendMode0nO6VwU();
        AndroidTextPaint textPaint$ui_text = getTextPaint$ui_text();
        float width = getWidth();
        textPaint$ui_text.m6571setBrush12SF9DM(brush, Size.m3948constructorimpl((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), f);
        textPaint$ui_text.setShadow(shadow);
        textPaint$ui_text.setTextDecoration(textDecoration);
        textPaint$ui_text.setDrawStyle(drawStyle);
        textPaint$ui_text.m6570setBlendModes9anfk8(i10);
        paint(canvas);
        getTextPaint$ui_text().m6570setBlendModes9anfk8(iM6568getBlendMode0nO6VwU);
    }

    public /* synthetic */ AndroidParagraph(String str, TextStyle textStyle, List list, List list2, int i10, int i11, long j10, FontFamily.Resolver resolver, Density density, k kVar) {
        this(str, textStyle, list, list2, i10, i11, j10, resolver, density);
    }

    private AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i10, int i11, long j10) {
        CharSequence charSequence$ui_text;
        TextUtils.TruncateAt truncateAt;
        int i12;
        AndroidParagraph androidParagraph;
        int i13;
        int i14;
        List<Rect> list;
        Rect rect;
        float horizontalPosition;
        float lineBaseline;
        int heightPx;
        float lineTop;
        float heightPx2;
        float lineBaseline2;
        this.paragraphIntrinsics = androidParagraphIntrinsics;
        this.maxLines = i10;
        this.overflow = i11;
        this.constraints = j10;
        if (Constraints.m6793getMinHeightimpl(j10) != 0 || Constraints.m6794getMinWidthimpl(j10) != 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i10 < 1) {
            InlineClassHelperKt.throwIllegalArgumentException("maxLines should be greater than 0");
        }
        TextStyle style = androidParagraphIntrinsics.getStyle();
        TextOverflow.Companion companion = TextOverflow.Companion;
        if (AndroidParagraph_androidKt.shouldAttachIndentationFixSpan(style, TextOverflow.m6765equalsimpl0(i11, companion.m6775getEllipsisgIe3tQ8()))) {
            charSequence$ui_text = AndroidParagraph_androidKt.attachIndentationFixSpan(androidParagraphIntrinsics.getCharSequence$ui_text());
        } else {
            charSequence$ui_text = androidParagraphIntrinsics.getCharSequence$ui_text();
        }
        this.charSequence = charSequence$ui_text;
        int iM6135toLayoutAlignaXe7zB0 = AndroidParagraph_androidKt.m6135toLayoutAlignaXe7zB0(style.m6347getTextAligne0LSkKk());
        boolean zM6719equalsimpl0 = TextAlign.m6719equalsimpl0(style.m6347getTextAligne0LSkKk(), TextAlign.Companion.m6725getJustifye0LSkKk());
        int iM6137toLayoutHyphenationFrequency3fSNIE = AndroidParagraph_androidKt.m6137toLayoutHyphenationFrequency3fSNIE(style.getParagraphStyle$ui_text().m6206getHyphensvmbZdU8());
        int iM6136toLayoutBreakStrategyxImikfE = AndroidParagraph_androidKt.m6136toLayoutBreakStrategyxImikfE(LineBreak.m6631getStrategyfcGXIks(style.m6344getLineBreakrAG3T2k()));
        int iM6138toLayoutLineBreakStylehpcqdu8 = AndroidParagraph_androidKt.m6138toLayoutLineBreakStylehpcqdu8(LineBreak.m6632getStrictnessusljTpc(style.m6344getLineBreakrAG3T2k()));
        int iM6139toLayoutLineBreakWordStylewPN0Rpw = AndroidParagraph_androidKt.m6139toLayoutLineBreakWordStylewPN0Rpw(LineBreak.m6633getWordBreakjp8hJ3c(style.m6344getLineBreakrAG3T2k()));
        if (TextOverflow.m6765equalsimpl0(i11, companion.m6775getEllipsisgIe3tQ8())) {
            truncateAt = TextUtils.TruncateAt.END;
        } else if (TextOverflow.m6765equalsimpl0(i11, companion.m6776getMiddleEllipsisgIe3tQ8())) {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        } else {
            truncateAt = TextOverflow.m6765equalsimpl0(i11, companion.m6777getStartEllipsisgIe3tQ8()) ? TextUtils.TruncateAt.START : null;
        }
        CharSequence charSequence = charSequence$ui_text;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        TextLayout textLayoutConstructTextLayout$default = constructTextLayout$default(this, iM6135toLayoutAlignaXe7zB0, zM6719equalsimpl0 ? 1 : 0, truncateAt2, i10, iM6137toLayoutHyphenationFrequency3fSNIE, iM6136toLayoutBreakStrategyxImikfE, iM6138toLayoutLineBreakStylehpcqdu8, iM6139toLayoutLineBreakWordStylewPN0Rpw, null, 256, null);
        if (Build.VERSION.SDK_INT >= 35 || getTextPaint$ui_text().getLetterSpacing() == 0.0f || (!(TextOverflow.m6765equalsimpl0(i11, companion.m6777getStartEllipsisgIe3tQ8()) || TextOverflow.m6765equalsimpl0(i11, companion.m6776getMiddleEllipsisgIe3tQ8())) || textLayoutConstructTextLayout$default.getLineEllipsisCount(0) <= 0)) {
            i12 = i10;
        } else {
            int lineEllipsisOffset = textLayoutConstructTextLayout$default.getLineEllipsisOffset(0);
            i12 = i10;
            textLayoutConstructTextLayout$default = constructTextLayout(iM6135toLayoutAlignaXe7zB0, zM6719equalsimpl0 ? 1 : 0, truncateAt2, i12, iM6137toLayoutHyphenationFrequency3fSNIE, iM6136toLayoutBreakStrategyxImikfE, iM6138toLayoutLineBreakStylehpcqdu8, iM6139toLayoutLineBreakWordStylewPN0Rpw, TextUtils.concat(charSequence.subSequence(0, lineEllipsisOffset), "…", charSequence.subSequence(textLayoutConstructTextLayout$default.getLineEllipsisCount(0) + lineEllipsisOffset, charSequence.length())));
        }
        if (TextOverflow.m6765equalsimpl0(i11, companion.m6775getEllipsisgIe3tQ8()) && textLayoutConstructTextLayout$default.getHeight() > Constraints.m6791getMaxHeightimpl(j10) && i12 > 1) {
            int iNumberOfLinesThatFitMaxHeight = AndroidParagraph_androidKt.numberOfLinesThatFitMaxHeight(textLayoutConstructTextLayout$default, Constraints.m6791getMaxHeightimpl(j10));
            if (iNumberOfLinesThatFitMaxHeight < 0 || iNumberOfLinesThatFitMaxHeight == i12) {
                androidParagraph = this;
                i13 = 2;
                i14 = 0;
            } else {
                int i15 = iNumberOfLinesThatFitMaxHeight < 1 ? 1 : iNumberOfLinesThatFitMaxHeight;
                i14 = 0;
                i13 = 2;
                androidParagraph = this;
                textLayoutConstructTextLayout$default = constructTextLayout$default(androidParagraph, iM6135toLayoutAlignaXe7zB0, zM6719equalsimpl0 ? 1 : 0, truncateAt2, i15, iM6137toLayoutHyphenationFrequency3fSNIE, iM6136toLayoutBreakStrategyxImikfE, iM6138toLayoutLineBreakStylehpcqdu8, iM6139toLayoutLineBreakWordStylewPN0Rpw, null, 256, null);
            }
            androidParagraph.layout = textLayoutConstructTextLayout$default;
        } else {
            androidParagraph = this;
            i13 = 2;
            i14 = 0;
            androidParagraph.layout = textLayoutConstructTextLayout$default;
        }
        androidParagraph.getTextPaint$ui_text().m6571setBrush12SF9DM(style.getBrush(), Size.m3948constructorimpl((((long) Float.floatToRawIntBits(androidParagraph.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(androidParagraph.getWidth())) << 32)), style.getAlpha());
        ShaderBrushSpan[] shaderBrushSpans = androidParagraph.getShaderBrushSpans(androidParagraph.layout);
        if (shaderBrushSpans != null) {
            kotlin.jvm.internal.e eVarL = s.l(shaderBrushSpans);
            while (eVarL.hasNext()) {
                ((ShaderBrushSpan) eVarL.next()).m6594setSizeuvyYCjk(Size.m3948constructorimpl((((long) Float.floatToRawIntBits(androidParagraph.getHeight())) & 4294967295L) | (((long) Float.floatToRawIntBits(androidParagraph.getWidth())) << 32)));
            }
        }
        CharSequence charSequence2 = androidParagraph.charSequence;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            Object[] spans = spanned.getSpans(i14, charSequence2.length(), PlaceholderSpan.class);
            ArrayList arrayList = new ArrayList(spans.length);
            int length = spans.length;
            for (int i16 = i14; i16 < length; i16++) {
                PlaceholderSpan placeholderSpan = (PlaceholderSpan) spans[i16];
                int spanStart = spanned.getSpanStart(placeholderSpan);
                int spanEnd = spanned.getSpanEnd(placeholderSpan);
                int lineForOffset = androidParagraph.layout.getLineForOffset(spanStart);
                int i17 = lineForOffset >= androidParagraph.maxLines ? 1 : i14;
                int i18 = (androidParagraph.layout.getLineEllipsisCount(lineForOffset) <= 0 || spanEnd <= androidParagraph.layout.getLineEllipsisOffset(lineForOffset)) ? i14 : 1;
                int i19 = spanEnd > androidParagraph.layout.getLineEnd(lineForOffset) ? 1 : i14;
                if (i18 == 0 && i19 == 0 && i17 == 0) {
                    int i20 = WhenMappings.$EnumSwitchMapping$0[androidParagraph.getBidiRunDirection(spanStart).ordinal()];
                    if (i20 == 1) {
                        horizontalPosition = androidParagraph.getHorizontalPosition(spanStart, true);
                    } else if (i20 == i13) {
                        horizontalPosition = androidParagraph.getHorizontalPosition(spanStart, true) - placeholderSpan.getWidthPx();
                    } else {
                        throw new o();
                    }
                    float widthPx = placeholderSpan.getWidthPx() + horizontalPosition;
                    TextLayout textLayout = androidParagraph.layout;
                    switch (placeholderSpan.getVerticalAlign()) {
                        case 0:
                            lineBaseline = textLayout.getLineBaseline(lineForOffset);
                            heightPx = placeholderSpan.getHeightPx();
                            lineTop = lineBaseline - heightPx;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 1:
                            lineTop = textLayout.getLineTop(lineForOffset);
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 2:
                            lineBaseline = textLayout.getLineBottom(lineForOffset);
                            heightPx = placeholderSpan.getHeightPx();
                            lineTop = lineBaseline - heightPx;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 3:
                            lineTop = ((textLayout.getLineBottom(lineForOffset) + textLayout.getLineTop(lineForOffset)) - placeholderSpan.getHeightPx()) / i13;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 4:
                            heightPx2 = placeholderSpan.getFontMetrics().ascent;
                            lineBaseline2 = textLayout.getLineBaseline(lineForOffset);
                            lineTop = lineBaseline2 + heightPx2;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 5:
                            lineBaseline = textLayout.getLineBaseline(lineForOffset) + placeholderSpan.getFontMetrics().descent;
                            heightPx = placeholderSpan.getHeightPx();
                            lineTop = lineBaseline - heightPx;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetrics = placeholderSpan.getFontMetrics();
                            heightPx2 = ((fontMetrics.ascent + fontMetrics.descent) - placeholderSpan.getHeightPx()) / i13;
                            lineBaseline2 = textLayout.getLineBaseline(lineForOffset);
                            lineTop = lineBaseline2 + heightPx2;
                            rect = new Rect(horizontalPosition, lineTop, widthPx, placeholderSpan.getHeightPx() + lineTop);
                            break;
                        default:
                            throw new IllegalStateException("unexpected verticalAlignment");
                    }
                } else {
                    rect = null;
                }
                arrayList.add(rect);
            }
            list = arrayList;
        } else {
            list = p0.f1915j;
        }
        androidParagraph.placeholderRects = list;
    }

    private AndroidParagraph(String str, TextStyle textStyle, List<? extends AnnotatedString.Range<? extends AnnotatedString.Annotation>> list, List<AnnotatedString.Range<Placeholder>> list2, int i10, int i11, long j10, FontFamily.Resolver resolver, Density density) {
        this(new AndroidParagraphIntrinsics(str, textStyle, list, list2, resolver, density), i10, i11, j10, null);
    }
}
