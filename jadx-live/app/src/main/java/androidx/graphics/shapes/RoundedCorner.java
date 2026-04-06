package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import e9.c0;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class RoundedCorner {
    private long center;
    private final float cornerRadius;
    private final float cosAngle;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final long f513d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private final long f514d2;
    private final float expectedRoundCut;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final long f515p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private final long f516p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final long f517p2;
    private final CornerRounding rounding;
    private final float sinAngle;
    private final float smoothing;

    public /* synthetic */ RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding, k kVar) {
        this(j10, j11, j12, cornerRounding);
    }

    private final float calculateActualSmoothingValue(float f) {
        if (f > getExpectedCut()) {
            return this.smoothing;
        }
        float f8 = this.expectedRoundCut;
        if (f <= f8) {
            return 0.0f;
        }
        return ((f - f8) * this.smoothing) / (getExpectedCut() - this.expectedRoundCut);
    }

    /* JADX INFO: renamed from: computeFlankingCurve-oAJzIJU, reason: not valid java name */
    private final Cubic m7146computeFlankingCurveoAJzIJU(float f, float f8, long j10, long j11, long j12, long j13, long j14, float f10) {
        long jM7133getDirectionDnnuFBc = PointKt.m7133getDirectionDnnuFBc(PointKt.m7139minusybeJwSQ(j11, j10));
        long jM7140plusybeJwSQ = PointKt.m7140plusybeJwSQ(j10, PointKt.m7142timesso9K2fw(PointKt.m7142timesso9K2fw(jM7133getDirectionDnnuFBc, f), 1 + f8));
        long jM12unboximpl = j12;
        long jM7138interpolatedLqxh1s = PointKt.m7138interpolatedLqxh1s(jM12unboximpl, PointKt.m7130divso9K2fw(PointKt.m7140plusybeJwSQ(j12, j13), 2.0f), f8);
        long jM7140plusybeJwSQ2 = PointKt.m7140plusybeJwSQ(j14, PointKt.m7142timesso9K2fw(Utils.directionVector(PointKt.m7136getXDnnuFBc(jM7138interpolatedLqxh1s) - PointKt.m7136getXDnnuFBc(j14), PointKt.m7137getYDnnuFBc(jM7138interpolatedLqxh1s) - PointKt.m7137getYDnnuFBc(j14)), f10));
        FloatFloatPair floatFloatPairM7147lineIntersectionCBFvKDc = m7147lineIntersectionCBFvKDc(j11, jM7133getDirectionDnnuFBc, jM7140plusybeJwSQ2, Utils.m7157rotate90DnnuFBc(PointKt.m7139minusybeJwSQ(jM7140plusybeJwSQ2, j14)));
        if (floatFloatPairM7147lineIntersectionCBFvKDc != null) {
            jM12unboximpl = floatFloatPairM7147lineIntersectionCBFvKDc.m12unboximpl();
        }
        return new Cubic(jM7140plusybeJwSQ, PointKt.m7130divso9K2fw(PointKt.m7140plusybeJwSQ(jM7140plusybeJwSQ, PointKt.m7142timesso9K2fw(jM12unboximpl, 2.0f)), 3.0f), jM12unboximpl, jM7140plusybeJwSQ2, null);
    }

    public static /* synthetic */ List getCubics$default(RoundedCorner roundedCorner, float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f8 = f;
        }
        return roundedCorner.getCubics(f, f8);
    }

    /* JADX INFO: renamed from: lineIntersection-CBFvKDc, reason: not valid java name */
    private final FloatFloatPair m7147lineIntersectionCBFvKDc(long j10, long j11, long j12, long j13) {
        long jM7157rotate90DnnuFBc = Utils.m7157rotate90DnnuFBc(j13);
        float fM7132dotProductybeJwSQ = PointKt.m7132dotProductybeJwSQ(j11, jM7157rotate90DnnuFBc);
        if (Math.abs(fM7132dotProductybeJwSQ) < 1.0E-4f) {
            return null;
        }
        float fM7132dotProductybeJwSQ2 = PointKt.m7132dotProductybeJwSQ(PointKt.m7139minusybeJwSQ(j12, j10), jM7157rotate90DnnuFBc);
        if (Math.abs(fM7132dotProductybeJwSQ) < Math.abs(fM7132dotProductybeJwSQ2) * 1.0E-4f) {
            return null;
        }
        return FloatFloatPair.m1boximpl(PointKt.m7140plusybeJwSQ(j10, PointKt.m7142timesso9K2fw(j11, fM7132dotProductybeJwSQ2 / fM7132dotProductybeJwSQ)));
    }

    /* JADX INFO: renamed from: getCenter-1ufDz9w, reason: not valid java name */
    public final long m7148getCenter1ufDz9w() {
        return this.center;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getCosAngle() {
        return this.cosAngle;
    }

    public final List<Cubic> getCubics(float f) {
        return getCubics$default(this, f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: getD1-1ufDz9w, reason: not valid java name */
    public final long m7149getD11ufDz9w() {
        return this.f513d1;
    }

    /* JADX INFO: renamed from: getD2-1ufDz9w, reason: not valid java name */
    public final long m7150getD21ufDz9w() {
        return this.f514d2;
    }

    public final float getExpectedCut() {
        return (1 + this.smoothing) * this.expectedRoundCut;
    }

    public final float getExpectedRoundCut() {
        return this.expectedRoundCut;
    }

    /* JADX INFO: renamed from: getP0-1ufDz9w, reason: not valid java name */
    public final long m7151getP01ufDz9w() {
        return this.f515p0;
    }

    /* JADX INFO: renamed from: getP1-1ufDz9w, reason: not valid java name */
    public final long m7152getP11ufDz9w() {
        return this.f516p1;
    }

    /* JADX INFO: renamed from: getP2-1ufDz9w, reason: not valid java name */
    public final long m7153getP21ufDz9w() {
        return this.f517p2;
    }

    public final CornerRounding getRounding() {
        return this.rounding;
    }

    public final float getSinAngle() {
        return this.sinAngle;
    }

    public final float getSmoothing() {
        return this.smoothing;
    }

    /* JADX INFO: renamed from: setCenter-DnnuFBc, reason: not valid java name */
    public final void m7154setCenterDnnuFBc(long j10) {
        this.center = j10;
    }

    private RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding) {
        this.f515p0 = j10;
        this.f516p1 = j11;
        this.f517p2 = j12;
        this.rounding = cornerRounding;
        long jM7133getDirectionDnnuFBc = PointKt.m7133getDirectionDnnuFBc(PointKt.m7139minusybeJwSQ(j10, j11));
        this.f513d1 = jM7133getDirectionDnnuFBc;
        long jM7133getDirectionDnnuFBc2 = PointKt.m7133getDirectionDnnuFBc(PointKt.m7139minusybeJwSQ(j12, j11));
        this.f514d2 = jM7133getDirectionDnnuFBc2;
        float radius = cornerRounding != null ? cornerRounding.getRadius() : 0.0f;
        this.cornerRadius = radius;
        this.smoothing = cornerRounding != null ? cornerRounding.getSmoothing() : 0.0f;
        float fM7132dotProductybeJwSQ = PointKt.m7132dotProductybeJwSQ(jM7133getDirectionDnnuFBc, jM7133getDirectionDnnuFBc2);
        this.cosAngle = fM7132dotProductybeJwSQ;
        float f = 1;
        float fSqrt = (float) Math.sqrt(f - Utils.square(fM7132dotProductybeJwSQ));
        this.sinAngle = fSqrt;
        this.expectedRoundCut = ((double) fSqrt) > 0.001d ? ((fM7132dotProductybeJwSQ + f) * radius) / fSqrt : 0.0f;
        this.center = FloatFloatPair.m4constructorimpl(0.0f, 0.0f);
    }

    public final List<Cubic> getCubics(float f, float f8) {
        float fMin = Math.min(f, f8);
        float f10 = this.expectedRoundCut;
        if (f10 < 1.0E-4f || fMin < 1.0E-4f || this.cornerRadius < 1.0E-4f) {
            long j10 = this.f516p1;
            this.center = j10;
            return c0.c(Cubic.Companion.straightLine(PointKt.m7136getXDnnuFBc(j10), PointKt.m7137getYDnnuFBc(this.f516p1), PointKt.m7136getXDnnuFBc(this.f516p1), PointKt.m7137getYDnnuFBc(this.f516p1)));
        }
        float fMin2 = Math.min(fMin, f10);
        float fCalculateActualSmoothingValue = calculateActualSmoothingValue(f);
        float fCalculateActualSmoothingValue2 = calculateActualSmoothingValue(f8);
        float f11 = (this.cornerRadius * fMin2) / this.expectedRoundCut;
        this.center = PointKt.m7140plusybeJwSQ(this.f516p1, PointKt.m7142timesso9K2fw(PointKt.m7133getDirectionDnnuFBc(PointKt.m7130divso9K2fw(PointKt.m7140plusybeJwSQ(this.f513d1, this.f514d2), 2.0f)), (float) Math.sqrt(Utils.square(fMin2) + Utils.square(f11))));
        long jM7140plusybeJwSQ = PointKt.m7140plusybeJwSQ(this.f516p1, PointKt.m7142timesso9K2fw(this.f513d1, fMin2));
        long jM7140plusybeJwSQ2 = PointKt.m7140plusybeJwSQ(this.f516p1, PointKt.m7142timesso9K2fw(this.f514d2, fMin2));
        Cubic cubicM7146computeFlankingCurveoAJzIJU = m7146computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue, this.f516p1, this.f515p0, jM7140plusybeJwSQ, jM7140plusybeJwSQ2, this.center, f11);
        Cubic cubicReverse = m7146computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue2, this.f516p1, this.f517p2, jM7140plusybeJwSQ2, jM7140plusybeJwSQ, this.center, f11).reverse();
        return d0.i(cubicM7146computeFlankingCurveoAJzIJU, Cubic.Companion.circularArc(PointKt.m7136getXDnnuFBc(this.center), PointKt.m7137getYDnnuFBc(this.center), cubicM7146computeFlankingCurveoAJzIJU.getAnchor1X(), cubicM7146computeFlankingCurveoAJzIJU.getAnchor1Y(), cubicReverse.getAnchor0X(), cubicReverse.getAnchor0Y()), cubicReverse);
    }

    public /* synthetic */ RoundedCorner(long j10, long j11, long j12, CornerRounding cornerRounding, int i10, k kVar) {
        this(j10, j11, j12, (i10 & 8) != 0 ? null : cornerRounding, null);
    }
}
