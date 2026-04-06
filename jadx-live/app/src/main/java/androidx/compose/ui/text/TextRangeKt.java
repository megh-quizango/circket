package androidx.compose.ui.text;

import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextRangeKt {
    public static final long TextRange(int i10, int i11) {
        return TextRange.m6295constructorimpl(packWithCheck(i10, i11));
    }

    /* JADX INFO: renamed from: coerceIn-8ffj60Q, reason: not valid java name */
    public static final long m6312coerceIn8ffj60Q(long j10, int i10, int i11) {
        int iM6306getStartimpl = TextRange.m6306getStartimpl(j10);
        if (iM6306getStartimpl < i10) {
            iM6306getStartimpl = i10;
        }
        if (iM6306getStartimpl > i11) {
            iM6306getStartimpl = i11;
        }
        int iM6301getEndimpl = TextRange.m6301getEndimpl(j10);
        if (iM6301getEndimpl >= i10) {
            i10 = iM6301getEndimpl;
        }
        if (i10 <= i11) {
            i11 = i10;
        }
        return (iM6306getStartimpl == TextRange.m6306getStartimpl(j10) && i11 == TextRange.m6301getEndimpl(j10)) ? j10 : TextRange(iM6306getStartimpl, i11);
    }

    private static final long packWithCheck(int i10, int i11) {
        if (!(i10 >= 0 && i11 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    /* JADX INFO: renamed from: substring-FDrldGo, reason: not valid java name */
    public static final String m6313substringFDrldGo(CharSequence charSequence, long j10) {
        return charSequence.subSequence(TextRange.m6304getMinimpl(j10), TextRange.m6303getMaximpl(j10)).toString();
    }

    public static final long TextRange(int i10) {
        return TextRange(i10, i10);
    }
}
