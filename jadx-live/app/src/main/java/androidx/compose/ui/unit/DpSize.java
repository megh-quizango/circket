package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class DpSize {
    private final long packedValue;
    public static final Companion Companion = new Companion(null);
    private static final long Zero = m6928constructorimpl(0);
    private static final long Unspecified = m6928constructorimpl(androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-MYxV2XQ, reason: not valid java name */
        public final long m6946getUnspecifiedMYxV2XQ() {
            return DpSize.Unspecified;
        }

        /* JADX INFO: renamed from: getZero-MYxV2XQ, reason: not valid java name */
        public final long m6947getZeroMYxV2XQ() {
            return DpSize.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ DpSize(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DpSize m6925boximpl(long j10) {
        return new DpSize(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public static final float m6926component1D9Ej5fM(long j10) {
        return m6937getWidthD9Ej5fM(j10);
    }

    @Stable
    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public static final float m6927component2D9Ej5fM(long j10) {
        return m6935getHeightD9Ej5fM(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6928constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-DwJknco, reason: not valid java name */
    public static final long m6929copyDwJknco(long j10, float f, float f8) {
        return m6928constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
    }

    /* JADX INFO: renamed from: copy-DwJknco$default, reason: not valid java name */
    public static /* synthetic */ long m6930copyDwJknco$default(long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = m6937getWidthD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f8 = m6935getHeightD9Ej5fM(j10);
        }
        return m6929copyDwJknco(j10, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m6932divGh9hcWk(long j10, int i10) {
        float f = i10;
        return m6928constructorimpl((((long) Float.floatToRawIntBits(Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j10) / f))) << 32) | (((long) Float.floatToRawIntBits(Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j10) / f))) & 4294967295L));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6933equalsimpl(long j10, Object obj) {
        return (obj instanceof DpSize) && j10 == ((DpSize) obj).m6945unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6934equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m6935getHeightD9Ej5fM(long j10) {
        return Dp.m6839constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Stable
    /* JADX INFO: renamed from: getHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6936getHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m6937getWidthD9Ej5fM(long j10) {
        return Dp.m6839constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Stable
    /* JADX INFO: renamed from: getWidth-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6938getWidthD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6939hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-e_xh8Ic, reason: not valid java name */
    public static final long m6940minuse_xh8Ic(long j10, long j11) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j10) - m6937getWidthD9Ej5fM(j11));
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j10) - m6935getHeightD9Ej5fM(j11));
        return m6928constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM6839constructorimpl2))));
    }

    @Stable
    /* JADX INFO: renamed from: plus-e_xh8Ic, reason: not valid java name */
    public static final long m6941pluse_xh8Ic(long j10, long j11) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j11) + m6937getWidthD9Ej5fM(j10));
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j11) + m6935getHeightD9Ej5fM(j10));
        return m6928constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM6839constructorimpl2))));
    }

    @Stable
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m6943timesGh9hcWk(long j10, int i10) {
        float f = i10;
        return m6928constructorimpl((((long) Float.floatToRawIntBits(Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j10) * f))) << 32) | (((long) Float.floatToRawIntBits(Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j10) * f))) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6944toStringimpl(long j10) {
        if (j10 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return "DpSize.Unspecified";
        }
        return ((Object) Dp.m6850toStringimpl(m6937getWidthD9Ej5fM(j10))) + " x " + ((Object) Dp.m6850toStringimpl(m6935getHeightD9Ej5fM(j10)));
    }

    public boolean equals(Object obj) {
        return m6933equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m6939hashCodeimpl(this.packedValue);
    }

    @Stable
    public String toString() {
        return m6944toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6945unboximpl() {
        return this.packedValue;
    }

    @Stable
    /* JADX INFO: renamed from: div-Gh9hcWk, reason: not valid java name */
    public static final long m6931divGh9hcWk(long j10, float f) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j10) / f);
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j10) / f);
        return m6928constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (((long) Float.floatToRawIntBits(fM6839constructorimpl2)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: times-Gh9hcWk, reason: not valid java name */
    public static final long m6942timesGh9hcWk(long j10, float f) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6937getWidthD9Ej5fM(j10) * f);
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6935getHeightD9Ej5fM(j10) * f);
        return m6928constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (((long) Float.floatToRawIntBits(fM6839constructorimpl2)) & 4294967295L));
    }
}
