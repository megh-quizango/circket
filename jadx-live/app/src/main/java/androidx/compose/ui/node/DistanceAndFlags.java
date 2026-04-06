package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceAndFlags {
    private final long packedValue;

    private /* synthetic */ DistanceAndFlags(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DistanceAndFlags m5711boximpl(long j10) {
        return new DistanceAndFlags(j10);
    }

    /* JADX INFO: renamed from: compareTo-9YPOF3E, reason: not valid java name */
    public static final int m5712compareTo9YPOF3E(long j10, long j11) {
        boolean zM5719isInLayerimpl = m5719isInLayerimpl(j10);
        if (zM5719isInLayerimpl != m5719isInLayerimpl(j11)) {
            return zM5719isInLayerimpl ? -1 : 1;
        }
        return (Math.min(m5716getDistanceimpl(j10), m5716getDistanceimpl(j11)) >= 0.0f && m5718isInExpandedBoundsimpl(j10) != m5718isInExpandedBoundsimpl(j11)) ? m5718isInExpandedBoundsimpl(j10) ? -1 : 1 : (int) Math.signum(m5716getDistanceimpl(j10) - m5716getDistanceimpl(j11));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5713constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5714equalsimpl(long j10, Object obj) {
        return (obj instanceof DistanceAndFlags) && j10 == ((DistanceAndFlags) obj).m5721unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5715equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getDistance-impl, reason: not valid java name */
    public static final float m5716getDistanceimpl(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5717hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: isInExpandedBounds-impl, reason: not valid java name */
    public static final boolean m5718isInExpandedBoundsimpl(long j10) {
        return (j10 & 2) != 0;
    }

    /* JADX INFO: renamed from: isInLayer-impl, reason: not valid java name */
    public static final boolean m5719isInLayerimpl(long j10) {
        return (j10 & 1) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5720toStringimpl(long j10) {
        return "DistanceAndFlags(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m5714equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m5717hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m5720toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5721unboximpl() {
        return this.packedValue;
    }
}
