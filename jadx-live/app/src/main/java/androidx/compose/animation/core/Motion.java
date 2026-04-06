package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Motion {
    private final long packedValue;

    private /* synthetic */ Motion(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Motion m151boximpl(long j10) {
        return new Motion(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m152constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-XB9eQnU, reason: not valid java name */
    public static final long m153copyXB9eQnU(long j10, float f, float f8) {
        return SpringSimulationKt.Motion(f, f8);
    }

    /* JADX INFO: renamed from: copy-XB9eQnU$default, reason: not valid java name */
    public static /* synthetic */ long m154copyXB9eQnU$default(long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = m157getValueimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f8 = m158getVelocityimpl(j10);
        }
        return m153copyXB9eQnU(j10, f, f8);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m155equalsimpl(long j10, Object obj) {
        return (obj instanceof Motion) && j10 == ((Motion) obj).m161unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m156equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m157getValueimpl(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getVelocity-impl, reason: not valid java name */
    public static final float m158getVelocityimpl(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m159hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m160toStringimpl(long j10) {
        return "Motion(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m155equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m159hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m160toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m161unboximpl() {
        return this.packedValue;
    }
}
