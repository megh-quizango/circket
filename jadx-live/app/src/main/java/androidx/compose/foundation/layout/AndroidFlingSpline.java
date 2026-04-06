package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class AndroidFlingSpline {
    private static final int NbSamples = 100;
    public static final AndroidFlingSpline INSTANCE = new AndroidFlingSpline();
    private static final float[] SplinePositions = new float[101];
    private static final float[] SplineTimes = new float[101];

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class FlingResult {
        private final long packedValue;

        private /* synthetic */ FlingResult(long j10) {
            this.packedValue = j10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ FlingResult m564boximpl(long j10) {
            return new FlingResult(j10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static long m565constructorimpl(long j10) {
            return j10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m566equalsimpl(long j10, Object obj) {
            return (obj instanceof FlingResult) && j10 == ((FlingResult) obj).m572unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m567equalsimpl0(long j10, long j11) {
            return j10 == j11;
        }

        /* JADX INFO: renamed from: getDistanceCoefficient-impl, reason: not valid java name */
        public static final float m568getDistanceCoefficientimpl(long j10) {
            return Float.intBitsToFloat((int) (j10 >> 32));
        }

        /* JADX INFO: renamed from: getVelocityCoefficient-impl, reason: not valid java name */
        public static final float m569getVelocityCoefficientimpl(long j10) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m570hashCodeimpl(long j10) {
            return Long.hashCode(j10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m571toStringimpl(long j10) {
            return "FlingResult(packedValue=" + j10 + ')';
        }

        public boolean equals(Object obj) {
            return m566equalsimpl(this.packedValue, obj);
        }

        public int hashCode() {
            return m570hashCodeimpl(this.packedValue);
        }

        public String toString() {
            return m571toStringimpl(this.packedValue);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ long m572unboximpl() {
            return this.packedValue;
        }
    }

    static {
        float f;
        float f8;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18 = 0.0f;
        int i10 = 0;
        float f19 = 0.0f;
        while (true) {
            float f20 = 1.0f;
            if (i10 >= 100) {
                SplineTimes[100] = 1.0f;
                SplinePositions[100] = 1.0f;
                return;
            }
            float f21 = i10 / 100;
            float f22 = 1.0f;
            while (true) {
                f = ((f22 - f18) / 2.0f) + f18;
                f8 = f20 - f;
                f10 = f * 3.0f * f8;
                f11 = f * f * f;
                float fD = a5.a.D(f, 0.35000002f, f8 * 0.175f, f10) + f11;
                f12 = f20;
                f13 = f21;
                if (Math.abs(fD - f21) < 1.0E-5d) {
                    break;
                }
                if (fD > f13) {
                    f22 = f;
                } else {
                    f18 = f;
                }
                f20 = f12;
                f21 = f13;
            }
            SplinePositions[i10] = (((f8 * 0.5f) + f) * f10) + f11;
            float f23 = f12;
            while (true) {
                f14 = ((f23 - f19) / 2.0f) + f19;
                f15 = f12 - f14;
                f16 = f14 * 3.0f * f15;
                f17 = f14 * f14 * f14;
                float fD2 = a5.a.D(f15, 0.5f, f14, f16) + f17;
                if (Math.abs(fD2 - f13) >= 1.0E-5d) {
                    if (fD2 > f13) {
                        f23 = f14;
                    } else {
                        f19 = f14;
                    }
                }
            }
            SplineTimes[i10] = (((f14 * 0.35000002f) + (f15 * 0.175f)) * f16) + f17;
            i10++;
        }
    }

    private AndroidFlingSpline() {
    }

    public final double deceleration(float f, float f8) {
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) f8));
    }

    /* JADX INFO: renamed from: flingPosition-LfoxSSI, reason: not valid java name */
    public final long m563flingPositionLfoxSSI(float f) {
        float fA;
        float f8;
        float f10 = 100;
        int i10 = (int) (f10 * f);
        if (i10 < 100) {
            float f11 = i10 / f10;
            int i11 = i10 + 1;
            float f12 = i11 / f10;
            float[] fArr = SplinePositions;
            float f13 = fArr[i10];
            f8 = (fArr[i11] - f13) / (f12 - f11);
            fA = a5.a.a(f, f11, f8, f13);
        } else {
            fA = 1.0f;
            f8 = 0.0f;
        }
        return FlingResult.m565constructorimpl((((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32));
    }
}
