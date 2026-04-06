package androidx.compose.ui.node;

import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TouchBoundsExpansion {
    private static final long IS_LAYOUT_DIRECTION_AWARE = Long.MIN_VALUE;
    private static final int MASK = 32767;
    public static final int MAX_VALUE = 32767;
    private static final int SHIFT = 15;
    private final long packedValue;
    public static final Companion Companion = new Companion(null);
    private static final long None = TouchBoundsExpansionKt.TouchBoundsExpansion$default(0, 0, 0, 0, 14, null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: Absolute-vsh68fg$default, reason: not valid java name */
        public static /* synthetic */ long m5951Absolutevsh68fg$default(Companion companion, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = 0;
            }
            if ((i14 & 2) != 0) {
                i11 = 0;
            }
            if ((i14 & 4) != 0) {
                i12 = 0;
            }
            if ((i14 & 8) != 0) {
                i13 = 0;
            }
            return companion.m5952Absolutevsh68fg(i10, i11, i12, i13);
        }

        private final long trimAndShift(int i10, int i11) {
            return ((long) (i10 & 32767)) << (i11 * 15);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int unpack(long j10, int i10) {
            return ((int) (j10 >> (i10 * 15))) & 32767;
        }

        /* JADX INFO: renamed from: Absolute-vsh68fg, reason: not valid java name */
        public final long m5952Absolutevsh68fg(int i10, int i11, int i12, int i13) {
            if (!(i10 >= 0 && i10 < 32768)) {
                InlineClassHelperKt.throwIllegalArgumentException("Start must be in the range of 0 .. 32767");
            }
            if (!(i11 >= 0 && i11 < 32768)) {
                InlineClassHelperKt.throwIllegalArgumentException("Top must be in the range of 0 .. 32767");
            }
            if (!(i12 >= 0 && i12 < 32768)) {
                InlineClassHelperKt.throwIllegalArgumentException("End must be in the range of 0 .. 32767");
            }
            if (!(i13 >= 0 && i13 < 32768)) {
                InlineClassHelperKt.throwIllegalArgumentException("Bottom must be in the range of 0 .. 32767");
            }
            return TouchBoundsExpansion.m5940constructorimpl(pack$ui_release(i10, i11, i12, i13, false));
        }

        /* JADX INFO: renamed from: getNone-RZrCHBk, reason: not valid java name */
        public final long m5953getNoneRZrCHBk() {
            return TouchBoundsExpansion.None;
        }

        public final long pack$ui_release(int i10, int i11, int i12, int i13, boolean z10) {
            return trimAndShift(i11, 1) | trimAndShift(i10, 0) | trimAndShift(i12, 2) | trimAndShift(i13, 3) | (z10 ? Long.MIN_VALUE : 0L);
        }

        private Companion() {
        }
    }

    private /* synthetic */ TouchBoundsExpansion(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TouchBoundsExpansion m5937boximpl(long j10) {
        return new TouchBoundsExpansion(j10);
    }

    /* JADX INFO: renamed from: computeLeft-impl$ui_release, reason: not valid java name */
    public static final int m5938computeLeftimpl$ui_release(long j10, LayoutDirection layoutDirection) {
        return (!m5948isLayoutDirectionAwareimpl(j10) || layoutDirection == LayoutDirection.Ltr) ? m5945getStartimpl(j10) : m5944getEndimpl(j10);
    }

    /* JADX INFO: renamed from: computeRight-impl$ui_release, reason: not valid java name */
    public static final int m5939computeRightimpl$ui_release(long j10, LayoutDirection layoutDirection) {
        return (!m5948isLayoutDirectionAwareimpl(j10) || layoutDirection == LayoutDirection.Ltr) ? m5944getEndimpl(j10) : m5945getStartimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5940constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5941equalsimpl(long j10, Object obj) {
        return (obj instanceof TouchBoundsExpansion) && j10 == ((TouchBoundsExpansion) obj).m5950unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5942equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getBottom-impl, reason: not valid java name */
    public static final int m5943getBottomimpl(long j10) {
        return Companion.unpack(j10, 3);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m5944getEndimpl(long j10) {
        return Companion.unpack(j10, 2);
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m5945getStartimpl(long j10) {
        return Companion.unpack(j10, 0);
    }

    /* JADX INFO: renamed from: getTop-impl, reason: not valid java name */
    public static final int m5946getTopimpl(long j10) {
        return Companion.unpack(j10, 1);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5947hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: isLayoutDirectionAware-impl, reason: not valid java name */
    public static final boolean m5948isLayoutDirectionAwareimpl(long j10) {
        return (j10 & Long.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5949toStringimpl(long j10) {
        return "TouchBoundsExpansion(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m5941equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m5947hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m5949toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5950unboximpl() {
        return this.packedValue;
    }
}
