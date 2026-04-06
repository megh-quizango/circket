package androidx.compose.animation;

import androidx.compose.runtime.internal.StabilityInferred;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AndroidFlingSpline {
    public static final int $stable;
    public static final AndroidFlingSpline INSTANCE = new AndroidFlingSpline();
    private static final int NbSamples = 100;
    private static final float[] SplinePositions;
    private static final float[] SplineTimes;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    public static final class FlingResult {
        public static final int $stable = 0;
        private final float distanceCoefficient;
        private final float velocityCoefficient;

        public FlingResult(float f, float f8) {
            this.distanceCoefficient = f;
            this.velocityCoefficient = f8;
        }

        public static /* synthetic */ FlingResult copy$default(FlingResult flingResult, float f, float f8, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = flingResult.distanceCoefficient;
            }
            if ((i10 & 2) != 0) {
                f8 = flingResult.velocityCoefficient;
            }
            return flingResult.copy(f, f8);
        }

        public final float component1() {
            return this.distanceCoefficient;
        }

        public final float component2() {
            return this.velocityCoefficient;
        }

        public final FlingResult copy(float f, float f8) {
            return new FlingResult(f, f8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlingResult)) {
                return false;
            }
            FlingResult flingResult = (FlingResult) obj;
            return Float.compare(this.distanceCoefficient, flingResult.distanceCoefficient) == 0 && Float.compare(this.velocityCoefficient, flingResult.velocityCoefficient) == 0;
        }

        public final float getDistanceCoefficient() {
            return this.distanceCoefficient;
        }

        public final float getVelocityCoefficient() {
            return this.velocityCoefficient;
        }

        public int hashCode() {
            return Float.hashCode(this.velocityCoefficient) + (Float.hashCode(this.distanceCoefficient) * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
            sb.append(this.distanceCoefficient);
            sb.append(", velocityCoefficient=");
            return a5.a.l(sb, this.velocityCoefficient, ')');
        }
    }

    static {
        float[] fArr = new float[101];
        SplinePositions = fArr;
        float[] fArr2 = new float[101];
        SplineTimes = fArr2;
        SplineBasedDecayKt.computeSplineInfo(fArr, fArr2, 100);
        $stable = 8;
    }

    private AndroidFlingSpline() {
    }

    public final double deceleration(float f, float f8) {
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) f8));
    }

    public final FlingResult flingPosition(float f) {
        float f8 = 0.0f;
        float f10 = 1.0f;
        float fB = h.b(f, 0.0f, 1.0f);
        float f11 = 100;
        int i10 = (int) (f11 * fB);
        if (i10 < 100) {
            float f12 = i10 / f11;
            int i11 = i10 + 1;
            float f13 = i11 / f11;
            float[] fArr = SplinePositions;
            float f14 = fArr[i10];
            float f15 = (fArr[i11] - f14) / (f13 - f12);
            float fA = a5.a.a(fB, f12, f15, f14);
            f8 = f15;
            f10 = fA;
        }
        return new FlingResult(f10, f8);
    }
}
