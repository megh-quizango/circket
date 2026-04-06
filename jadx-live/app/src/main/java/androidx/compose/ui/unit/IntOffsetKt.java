package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.util.MathHelpersKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class IntOffsetKt {
    @Stable
    public static final long IntOffset(int i10, int i11) {
        return IntOffset.m6961constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-81ZRxRo, reason: not valid java name */
    public static final long m6979lerp81ZRxRo(long j10, long j11, float f) {
        return IntOffset.m6961constructorimpl((((long) MathHelpersKt.lerp(IntOffset.m6967getXimpl(j10), IntOffset.m6967getXimpl(j11), f)) << 32) | (((long) MathHelpersKt.lerp(IntOffset.m6968getYimpl(j10), IntOffset.m6968getYimpl(j11), f)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: minus-Nv-tHpc, reason: not valid java name */
    public static final long m6980minusNvtHpc(long j10, long j11) {
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) - IntOffset.m6967getXimpl(j11))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - IntOffset.m6968getYimpl(j11))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: minus-oCl6YwE, reason: not valid java name */
    public static final long m6981minusoCl6YwE(long j10, long j11) {
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6967getXimpl(j10) - Float.intBitsToFloat((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(j10) - Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: plus-Nv-tHpc, reason: not valid java name */
    public static final long m6982plusNvtHpc(long j10, long j11) {
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) + IntOffset.m6967getXimpl(j11))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) + IntOffset.m6968getYimpl(j11))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: plus-oCl6YwE, reason: not valid java name */
    public static final long m6983plusoCl6YwE(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) + IntOffset.m6967getXimpl(j10);
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) + IntOffset.m6968getYimpl(j10))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: round-k-4lQ0M, reason: not valid java name */
    public static final long m6984roundk4lQ0M(long j10) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j10 >> 32)));
        return IntOffset.m6961constructorimpl((((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: toOffset--gyyYBs, reason: not valid java name */
    public static final long m6985toOffsetgyyYBs(long j10) {
        float fM6967getXimpl = IntOffset.m6967getXimpl(j10);
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(j10))) & 4294967295L) | (Float.floatToRawIntBits(fM6967getXimpl) << 32));
    }
}
