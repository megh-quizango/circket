package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import e9.p0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ParagraphKt {
    public static final int DefaultMaxLines = Integer.MAX_VALUE;

    @d9.e
    public static final Paragraph Paragraph(String str, TextStyle textStyle, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, int i10, boolean z10, float f, Density density, Font.ResourceLoader resourceLoader) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.ActualParagraph(str, textStyle, list, list2, i10, z10, f, density, resourceLoader);
    }

    public static /* synthetic */ Paragraph Paragraph$default(String str, TextStyle textStyle, List list, List list2, int i10, boolean z10, float f, Density density, Font.ResourceLoader resourceLoader, int i11, Object obj) {
        int i12 = i11 & 4;
        p0 p0Var = p0.f1915j;
        if (i12 != 0) {
            list = p0Var;
        }
        if ((i11 & 8) != 0) {
            list2 = p0Var;
        }
        if ((i11 & 16) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        return Paragraph(str, textStyle, (List<AnnotatedString.Range<SpanStyle>>) list, (List<AnnotatedString.Range<Placeholder>>) list2, i10, z10, f, density, resourceLoader);
    }

    @d9.e
    /* JADX INFO: renamed from: Paragraph-UdtVg6A, reason: not valid java name */
    public static final /* synthetic */ Paragraph m6183ParagraphUdtVg6A(String str, TextStyle textStyle, long j10, Density density, FontFamily.Resolver resolver, List list, List list2, int i10, boolean z10) {
        TextOverflow.Companion companion = TextOverflow.Companion;
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6565ActualParagraphXGqx6AY(str, textStyle, list, list2, i10, z10 ? companion.m6775getEllipsisgIe3tQ8() : companion.m6774getClipgIe3tQ8(), j10, density, resolver);
    }

    /* JADX INFO: renamed from: Paragraph-UdtVg6A$default, reason: not valid java name */
    public static /* synthetic */ Paragraph m6184ParagraphUdtVg6A$default(String str, TextStyle textStyle, long j10, Density density, FontFamily.Resolver resolver, List list, List list2, int i10, boolean z10, int i11, Object obj) {
        int i12 = i11 & 32;
        p0 p0Var = p0.f1915j;
        if (i12 != 0) {
            list = p0Var;
        }
        if ((i11 & 64) != 0) {
            list2 = p0Var;
        }
        if ((i11 & 128) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        return m6183ParagraphUdtVg6A(str, textStyle, j10, density, resolver, list, list2, i10, z10);
    }

    /* JADX INFO: renamed from: Paragraph-Ul8oQg4, reason: not valid java name */
    public static final Paragraph m6185ParagraphUl8oQg4(String str, TextStyle textStyle, long j10, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, int i10, int i11) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6565ActualParagraphXGqx6AY(str, textStyle, list, list2, i10, i11, j10, density, resolver);
    }

    /* JADX INFO: renamed from: Paragraph-Ul8oQg4$default, reason: not valid java name */
    public static /* synthetic */ Paragraph m6186ParagraphUl8oQg4$default(String str, TextStyle textStyle, long j10, Density density, FontFamily.Resolver resolver, List list, List list2, int i10, int i11, int i12, Object obj) {
        int i13 = i12 & 32;
        p0 p0Var = p0.f1915j;
        if (i13 != 0) {
            list = p0Var;
        }
        if ((i12 & 64) != 0) {
            list2 = p0Var;
        }
        if ((i12 & 128) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 256) != 0) {
            i11 = TextOverflow.Companion.m6774getClipgIe3tQ8();
        }
        return m6185ParagraphUl8oQg4(str, textStyle, j10, density, resolver, list, list2, i10, i11);
    }

    @d9.e
    /* JADX INFO: renamed from: Paragraph-_EkL_-Y, reason: not valid java name */
    public static final /* synthetic */ Paragraph m6187Paragraph_EkL_Y(ParagraphIntrinsics paragraphIntrinsics, long j10, int i10, boolean z10) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6564ActualParagraph4FmOz70(paragraphIntrinsics, i10, z10 ? TextOverflow.Companion.m6775getEllipsisgIe3tQ8() : TextOverflow.Companion.m6774getClipgIe3tQ8(), j10);
    }

    /* JADX INFO: renamed from: Paragraph-_EkL_-Y$default, reason: not valid java name */
    public static /* synthetic */ Paragraph m6188Paragraph_EkL_Y$default(ParagraphIntrinsics paragraphIntrinsics, long j10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return m6187Paragraph_EkL_Y(paragraphIntrinsics, j10, i10, z10);
    }

    /* JADX INFO: renamed from: Paragraph-czeN-Hc, reason: not valid java name */
    public static final Paragraph m6189ParagraphczeNHc(ParagraphIntrinsics paragraphIntrinsics, long j10, int i10, int i11) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6564ActualParagraph4FmOz70(paragraphIntrinsics, i10, i11, j10);
    }

    /* JADX INFO: renamed from: Paragraph-czeN-Hc$default, reason: not valid java name */
    public static /* synthetic */ Paragraph m6190ParagraphczeNHc$default(ParagraphIntrinsics paragraphIntrinsics, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 8) != 0) {
            i11 = TextOverflow.Companion.m6774getClipgIe3tQ8();
        }
        return m6189ParagraphczeNHc(paragraphIntrinsics, j10, i10, i11);
    }

    public static final int ceilToInt(float f) {
        return (int) Math.ceil(f);
    }

    @d9.e
    public static final Paragraph Paragraph(String str, TextStyle textStyle, float f, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, int i10, boolean z10) {
        TextOverflow.Companion companion = TextOverflow.Companion;
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6565ActualParagraphXGqx6AY(str, textStyle, list, list2, i10, z10 ? companion.m6775getEllipsisgIe3tQ8() : companion.m6774getClipgIe3tQ8(), ConstraintsKt.Constraints$default(0, ceilToInt(f), 0, 0, 13, null), density, resolver);
    }

    public static /* synthetic */ Paragraph Paragraph$default(String str, TextStyle textStyle, float f, Density density, FontFamily.Resolver resolver, List list, List list2, int i10, boolean z10, int i11, Object obj) {
        int i12 = i11 & 32;
        p0 p0Var = p0.f1915j;
        if (i12 != 0) {
            list = p0Var;
        }
        if ((i11 & 64) != 0) {
            list2 = p0Var;
        }
        if ((i11 & 128) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 256) != 0) {
            z10 = false;
        }
        return Paragraph(str, textStyle, f, density, resolver, (List<AnnotatedString.Range<SpanStyle>>) list, (List<AnnotatedString.Range<Placeholder>>) list2, i10, z10);
    }

    public static /* synthetic */ Paragraph Paragraph$default(ParagraphIntrinsics paragraphIntrinsics, int i10, boolean z10, float f, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return Paragraph(paragraphIntrinsics, i10, z10, f);
    }

    @d9.e
    public static final Paragraph Paragraph(ParagraphIntrinsics paragraphIntrinsics, int i10, boolean z10, float f) {
        return androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6564ActualParagraph4FmOz70(paragraphIntrinsics, i10, z10 ? TextOverflow.Companion.m6775getEllipsisgIe3tQ8() : TextOverflow.Companion.m6774getClipgIe3tQ8(), ConstraintsKt.Constraints$default(0, ceilToInt(f), 0, 0, 13, null));
    }
}
