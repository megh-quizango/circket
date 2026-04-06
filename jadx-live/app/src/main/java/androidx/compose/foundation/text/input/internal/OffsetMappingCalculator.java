package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class OffsetMappingCalculator {
    public static final int $stable = 8;
    private int[] ops = OpArray.m1205constructorimpl(10);
    private int opsSize;

    /* JADX INFO: renamed from: map-fzxv0v0, reason: not valid java name */
    private final long m1200mapfzxv0v0(int i10, boolean z10) {
        int i11;
        int iMin;
        int[] iArr = this.ops;
        int i12 = this.opsSize;
        if (i12 >= 0) {
            if (z10) {
                int i13 = 0;
                iMin = i10;
                while (i13 < i12) {
                    int i14 = i13 * 3;
                    int i15 = iArr[i14];
                    int i16 = iArr[i14 + 1];
                    int i17 = iArr[i14 + 2];
                    long jM1201mapStepC6uMEY = m1201mapStepC6uMEY(iMin, i15, i16, i17, z10);
                    long jM1201mapStepC6uMEY2 = m1201mapStepC6uMEY(i10, i15, i16, i17, z10);
                    int iMin2 = Math.min(TextRange.m6306getStartimpl(jM1201mapStepC6uMEY), TextRange.m6306getStartimpl(jM1201mapStepC6uMEY2));
                    int iMax = Math.max(TextRange.m6301getEndimpl(jM1201mapStepC6uMEY), TextRange.m6301getEndimpl(jM1201mapStepC6uMEY2));
                    i13++;
                    iMin = iMin2;
                    i10 = iMax;
                }
            } else {
                int i18 = i12 - 1;
                iMin = i10;
                while (-1 < i18) {
                    int i19 = i18 * 3;
                    int i20 = iArr[i19];
                    int i21 = iArr[i19 + 1];
                    int i22 = iArr[i19 + 2];
                    boolean z11 = z10;
                    long jM1201mapStepC6uMEY3 = m1201mapStepC6uMEY(iMin, i20, i21, i22, z11);
                    long jM1201mapStepC6uMEY4 = m1201mapStepC6uMEY(i10, i20, i21, i22, z11);
                    iMin = Math.min(TextRange.m6306getStartimpl(jM1201mapStepC6uMEY3), TextRange.m6306getStartimpl(jM1201mapStepC6uMEY4));
                    i10 = Math.max(TextRange.m6301getEndimpl(jM1201mapStepC6uMEY3), TextRange.m6301getEndimpl(jM1201mapStepC6uMEY4));
                    i18--;
                    z10 = z11;
                }
            }
            i11 = i10;
            i10 = iMin;
        } else {
            i11 = i10;
        }
        return TextRangeKt.TextRange(i10, i11);
    }

    /* JADX INFO: renamed from: mapStep-C6u-MEY, reason: not valid java name */
    private final long m1201mapStepC6uMEY(int i10, int i11, int i12, int i13, boolean z10) {
        int i14 = z10 ? i12 : i13;
        if (z10) {
            i12 = i13;
        }
        return i10 < i11 ? TextRangeKt.TextRange(i10) : i10 == i11 ? i14 == 0 ? TextRangeKt.TextRange(i11, i12 + i11) : TextRangeKt.TextRange(i11) : i10 < i11 + i14 ? i12 == 0 ? TextRangeKt.TextRange(i11) : TextRangeKt.TextRange(i11, i12 + i11) : TextRangeKt.TextRange((i10 - i14) + i12);
    }

    /* JADX INFO: renamed from: mapFromDest--jx7JFs, reason: not valid java name */
    public final long m1202mapFromDestjx7JFs(int i10) {
        return m1200mapfzxv0v0(i10, false);
    }

    /* JADX INFO: renamed from: mapFromSource--jx7JFs, reason: not valid java name */
    public final long m1203mapFromSourcejx7JFs(int i10) {
        return m1200mapfzxv0v0(i10, true);
    }

    public final void recordEditOperation(int i10, int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException(a5.a.h(i12, "Expected newLen to be ≥ 0, was ").toString());
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(iMin, i11) - iMin;
        if (iMax >= 2 || iMax != i12) {
            int i13 = this.opsSize + 1;
            if (i13 > OpArray.m1212getSizeimpl(this.ops)) {
                this.ops = OpArray.m1207copyOfpSmdads(this.ops, Math.max(i13 * 2, OpArray.m1212getSizeimpl(this.ops) * 2));
            }
            OpArray.m1214setimpl(this.ops, this.opsSize, iMin, iMax, i12);
            this.opsSize = i13;
        }
    }
}
