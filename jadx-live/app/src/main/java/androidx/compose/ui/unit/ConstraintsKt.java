package androidx.compose.ui.unit;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Stable;
import d9.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ConstraintsKt {
    private static final long FocusMask = 3;
    private static final int Infinity = Integer.MAX_VALUE;
    private static final int MaxAllowedForMaxFocusBits = 8190;
    private static final int MaxAllowedForMaxNonFocusBits = 262142;
    private static final int MaxAllowedForMinFocusBits = 32766;
    private static final int MaxAllowedForMinNonFocusBits = 65534;
    public static final long MaxDimensionsAndFocusMask = -8589934589L;
    private static final int MaxFocusBits = 18;
    private static final int MaxFocusMask = 262143;
    private static final int MaxNonFocusBits = 13;
    private static final int MaxNonFocusMask = 8191;
    private static final int MinFocusBits = 16;
    private static final int MinFocusMask = 65535;
    private static final int MinNonFocusBits = 15;
    private static final int MinNonFocusMask = 32767;

    @Stable
    public static final long Constraints(int i10, int i11, int i12, int i13) {
        if (!((i12 >= 0) & (i11 >= i10) & (i13 >= i12) & (i10 >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return createConstraints(i10, i11, i12, i13);
    }

    public static /* synthetic */ long Constraints$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return Constraints(i10, i11, i12, i13);
    }

    private static final int addMaxWithMinimum(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 + i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    private static final int bitOffsetToIndex(int i10) {
        return (i10 >> 1) + (i10 & 1);
    }

    public static final int bitsNeedForSizeUnchecked(int i10) {
        if (i10 < MaxNonFocusMask) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        return i10 < MaxFocusMask ? 18 : 255;
    }

    @Stable
    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m6806constrain4WqzIAM(long j10, long j11) {
        int i10 = (int) (j11 >> 32);
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        if (i10 < iM6794getMinWidthimpl) {
            i10 = iM6794getMinWidthimpl;
        }
        if (i10 <= iM6792getMaxWidthimpl) {
            iM6792getMaxWidthimpl = i10;
        }
        int i11 = (int) (j11 & 4294967295L);
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        if (i11 < iM6793getMinHeightimpl) {
            i11 = iM6793getMinHeightimpl;
        }
        if (i11 <= iM6791getMaxHeightimpl) {
            iM6791getMaxHeightimpl = i11;
        }
        return IntSize.m7005constructorimpl((((long) iM6792getMaxWidthimpl) << 32) | (((long) iM6791getMaxHeightimpl) & 4294967295L));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m6807constrainN9IONVI(long j10, long j11) {
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        int iM6794getMinWidthimpl2 = Constraints.m6794getMinWidthimpl(j11);
        if (iM6794getMinWidthimpl2 < iM6794getMinWidthimpl) {
            iM6794getMinWidthimpl2 = iM6794getMinWidthimpl;
        }
        if (iM6794getMinWidthimpl2 > iM6792getMaxWidthimpl) {
            iM6794getMinWidthimpl2 = iM6792getMaxWidthimpl;
        }
        int iM6792getMaxWidthimpl2 = Constraints.m6792getMaxWidthimpl(j11);
        if (iM6792getMaxWidthimpl2 >= iM6794getMinWidthimpl) {
            iM6794getMinWidthimpl = iM6792getMaxWidthimpl2;
        }
        if (iM6794getMinWidthimpl <= iM6792getMaxWidthimpl) {
            iM6792getMaxWidthimpl = iM6794getMinWidthimpl;
        }
        int iM6793getMinHeightimpl2 = Constraints.m6793getMinHeightimpl(j11);
        if (iM6793getMinHeightimpl2 < iM6793getMinHeightimpl) {
            iM6793getMinHeightimpl2 = iM6793getMinHeightimpl;
        }
        if (iM6793getMinHeightimpl2 > iM6791getMaxHeightimpl) {
            iM6793getMinHeightimpl2 = iM6791getMaxHeightimpl;
        }
        int iM6791getMaxHeightimpl2 = Constraints.m6791getMaxHeightimpl(j11);
        if (iM6791getMaxHeightimpl2 >= iM6793getMinHeightimpl) {
            iM6793getMinHeightimpl = iM6791getMaxHeightimpl2;
        }
        if (iM6793getMinHeightimpl <= iM6791getMaxHeightimpl) {
            iM6791getMaxHeightimpl = iM6793getMinHeightimpl;
        }
        return Constraints(iM6794getMinWidthimpl2, iM6792getMaxWidthimpl, iM6793getMinHeightimpl2, iM6791getMaxHeightimpl);
    }

    @Stable
    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m6808constrainHeightK40F9xA(long j10, int i10) {
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        if (i10 < iM6793getMinHeightimpl) {
            i10 = iM6793getMinHeightimpl;
        }
        return i10 > iM6791getMaxHeightimpl ? iM6791getMaxHeightimpl : i10;
    }

    @Stable
    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m6809constrainWidthK40F9xA(long j10, int i10) {
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        if (i10 < iM6794getMinWidthimpl) {
            i10 = iM6794getMinWidthimpl;
        }
        return i10 > iM6792getMaxWidthimpl ? iM6792getMaxWidthimpl : i10;
    }

    public static final long createConstraints(int i10, int i11, int i12, int i13) {
        int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
        int iBitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i14);
        int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int iBitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i15);
        if (iBitsNeedForSizeUnchecked + iBitsNeedForSizeUnchecked2 > 31) {
            throwInvalidConstraintException(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i13 + 1;
        int i18 = iBitsNeedForSizeUnchecked2 - 13;
        return Constraints.m6780constructorimpl((((long) (i16 & (~(i16 >> 31)))) << 33) | ((long) ((i18 >> 1) + (i18 & 1))) | (((long) i10) << 2) | (((long) i12) << (iBitsNeedForSizeUnchecked2 + 2)) | (((long) (i17 & (~(i17 >> 31)))) << (iBitsNeedForSizeUnchecked2 + 33)));
    }

    public static /* synthetic */ void getMaxDimensionsAndFocusMask$annotations() {
    }

    private static final int heightMask(int i10) {
        return (1 << (18 - i10)) - 1;
    }

    private static final int indexToBitOffset(int i10) {
        return (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
    }

    @Stable
    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m6810isSatisfiedBy4WqzIAM(long j10, long j11) {
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10);
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        int i10 = (int) (j11 >> 32);
        if (iM6794getMinWidthimpl > i10 || i10 > iM6792getMaxWidthimpl) {
            return false;
        }
        int i11 = (int) (j11 & 4294967295L);
        return Constraints.m6793getMinHeightimpl(j10) <= i11 && i11 <= Constraints.m6791getMaxHeightimpl(j10);
    }

    private static final int maxAllowedForSize(int i10) {
        if (i10 < MaxNonFocusMask) {
            return MaxAllowedForMaxNonFocusBits;
        }
        if (i10 < 32767) {
            return 65534;
        }
        if (i10 < 65535) {
            return MaxAllowedForMinFocusBits;
        }
        if (i10 < MaxFocusMask) {
            return MaxAllowedForMaxFocusBits;
        }
        throwInvalidConstraintsSizeException(i10);
        throw new i();
    }

    private static final int minHeightOffsets(int i10) {
        return i10 + 15;
    }

    @Stable
    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m6811offsetNN6EwU(long j10, int i10, int i11) {
        int iM6794getMinWidthimpl = Constraints.m6794getMinWidthimpl(j10) + i10;
        if (iM6794getMinWidthimpl < 0) {
            iM6794getMinWidthimpl = 0;
        }
        int iM6792getMaxWidthimpl = Constraints.m6792getMaxWidthimpl(j10);
        if (iM6792getMaxWidthimpl != Integer.MAX_VALUE && (iM6792getMaxWidthimpl = iM6792getMaxWidthimpl + i10) < 0) {
            iM6792getMaxWidthimpl = 0;
        }
        int iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10) + i11;
        if (iM6793getMinHeightimpl < 0) {
            iM6793getMinHeightimpl = 0;
        }
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10);
        return Constraints(iM6794getMinWidthimpl, iM6792getMaxWidthimpl, iM6793getMinHeightimpl, (iM6791getMaxHeightimpl == Integer.MAX_VALUE || (iM6791getMaxHeightimpl = iM6791getMaxHeightimpl + i11) >= 0) ? iM6791getMaxHeightimpl : 0);
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m6812offsetNN6EwU$default(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m6811offsetNN6EwU(j10, i10, i11);
    }

    public static final void throwInvalidConstraintException(int i10, int i11) {
        throw new IllegalArgumentException(b.o(i10, i11, "Can't represent a width of ", " and height of ", " in Constraints"));
    }

    public static final Void throwInvalidConstraintsSizeException(int i10) {
        throw new IllegalArgumentException(b.p(i10, "Can't represent a size of ", " in Constraints"));
    }

    private static final int widthMask(int i10) {
        return (1 << (i10 + 13)) - 1;
    }
}
