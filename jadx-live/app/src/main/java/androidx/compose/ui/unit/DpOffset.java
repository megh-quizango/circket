package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class DpOffset {
    private final long packedValue;
    public static final Companion Companion = new Companion(null);
    private static final long Zero = m6895constructorimpl(0);
    private static final long Unspecified = m6895constructorimpl(androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-RKDOV3M, reason: not valid java name */
        public final long m6909getUnspecifiedRKDOV3M() {
            return DpOffset.Unspecified;
        }

        /* JADX INFO: renamed from: getZero-RKDOV3M, reason: not valid java name */
        public final long m6910getZeroRKDOV3M() {
            return DpOffset.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ DpOffset(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DpOffset m6894boximpl(long j10) {
        return new DpOffset(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6895constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-tPigGR8, reason: not valid java name */
    public static final long m6896copytPigGR8(long j10, float f, float f8) {
        return m6895constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L));
    }

    /* JADX INFO: renamed from: copy-tPigGR8$default, reason: not valid java name */
    public static /* synthetic */ long m6897copytPigGR8$default(long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = m6900getXD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f8 = m6902getYD9Ej5fM(j10);
        }
        return m6896copytPigGR8(j10, f, f8);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6898equalsimpl(long j10, Object obj) {
        return (obj instanceof DpOffset) && j10 == ((DpOffset) obj).m6908unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6899equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m6900getXD9Ej5fM(long j10) {
        return Dp.m6839constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    @Stable
    /* JADX INFO: renamed from: getX-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6901getXD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m6902getYD9Ej5fM(long j10) {
        return Dp.m6839constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Stable
    /* JADX INFO: renamed from: getY-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m6903getYD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6904hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    @Stable
    /* JADX INFO: renamed from: minus-CB-Mgk4, reason: not valid java name */
    public static final long m6905minusCBMgk4(long j10, long j11) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6900getXD9Ej5fM(j10) - m6900getXD9Ej5fM(j11));
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6902getYD9Ej5fM(j10) - m6902getYD9Ej5fM(j11));
        return m6895constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM6839constructorimpl2))));
    }

    @Stable
    /* JADX INFO: renamed from: plus-CB-Mgk4, reason: not valid java name */
    public static final long m6906plusCBMgk4(long j10, long j11) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(m6900getXD9Ej5fM(j11) + m6900getXD9Ej5fM(j10));
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(m6902getYD9Ej5fM(j11) + m6902getYD9Ej5fM(j10));
        return m6895constructorimpl((((long) Float.floatToRawIntBits(fM6839constructorimpl)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fM6839constructorimpl2))));
    }

    @Stable
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6907toStringimpl(long j10) {
        if (j10 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) Dp.m6850toStringimpl(m6900getXD9Ej5fM(j10))) + ", " + ((Object) Dp.m6850toStringimpl(m6902getYD9Ej5fM(j10))) + ')';
    }

    public boolean equals(Object obj) {
        return m6898equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m6904hashCodeimpl(this.packedValue);
    }

    @Stable
    public String toString() {
        return m6907toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6908unboximpl() {
        return this.packedValue;
    }
}
