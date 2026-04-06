package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import d9.q;
import e9.t;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public class Cubic {
    public static final Companion Companion = new Companion(null);
    private final float[] points;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final Cubic circularArc(float f, float f8, float f10, float f11, float f12, float f13) {
            float f14 = f10 - f;
            float f15 = f11 - f8;
            long jDirectionVector = Utils.directionVector(f14, f15);
            float f16 = f12 - f;
            float f17 = f13 - f8;
            long jDirectionVector2 = Utils.directionVector(f16, f17);
            long jM7157rotate90DnnuFBc = Utils.m7157rotate90DnnuFBc(jDirectionVector);
            long jM7157rotate90DnnuFBc2 = Utils.m7157rotate90DnnuFBc(jDirectionVector2);
            boolean z10 = PointKt.m7131dotProduct5P9i7ZU(jM7157rotate90DnnuFBc, f16, f17) >= 0.0f;
            float fM7132dotProductybeJwSQ = PointKt.m7132dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
            if (fM7132dotProductybeJwSQ > 0.999f) {
                return straightLine(f10, f11, f12, f13);
            }
            float fSqrt = (((((float) Math.sqrt(2 * r9)) - ((float) Math.sqrt(r5 - (fM7132dotProductybeJwSQ * fM7132dotProductybeJwSQ)))) * ((Utils.distance(f14, f15) * 4.0f) / 3.0f)) / (1 - fM7132dotProductybeJwSQ)) * (z10 ? 1.0f : -1.0f);
            return CubicKt.Cubic(f10, f11, (PointKt.m7136getXDnnuFBc(jM7157rotate90DnnuFBc) * fSqrt) + f10, (PointKt.m7137getYDnnuFBc(jM7157rotate90DnnuFBc) * fSqrt) + f11, f12 - (PointKt.m7136getXDnnuFBc(jM7157rotate90DnnuFBc2) * fSqrt), f13 - (PointKt.m7137getYDnnuFBc(jM7157rotate90DnnuFBc2) * fSqrt), f12, f13);
        }

        public final Cubic straightLine(float f, float f8, float f10, float f11) {
            return CubicKt.Cubic(f, f8, Utils.interpolate(f, f10, 0.33333334f), Utils.interpolate(f8, f11, 0.33333334f), Utils.interpolate(f, f10, 0.6666667f), Utils.interpolate(f8, f11, 0.6666667f), f10, f11);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Cubic() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void calculateBounds$graphics_shapes_release$default(Cubic cubic, float[] fArr, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBounds");
        }
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        cubic.calculateBounds$graphics_shapes_release(fArr, z10);
    }

    public static final Cubic circularArc(float f, float f8, float f10, float f11, float f12, float f13) {
        return Companion.circularArc(f, f8, f10, f11, f12, f13);
    }

    public static final Cubic straightLine(float f, float f8, float f10, float f11) {
        return Companion.straightLine(f, f8, f10, f11);
    }

    private final boolean zeroIsh(float f) {
        return Math.abs(f) < 1.0E-4f;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cb A[PHI: r3 r7
  0x01cb: PHI (r3v15 float) = (r3v12 float), (r3v21 float) binds: [B:85:0x021a, B:62:0x01c9] A[DONT_GENERATE, DONT_INLINE]
  0x01cb: PHI (r7v14 float) = (r7v10 float), (r7v16 float) binds: [B:85:0x021a, B:62:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021d A[PHI: r9 r13
  0x021d: PHI (r9v5 float) = (r9v2 float), (r9v3 float), (r9v3 float), (r9v2 float), (r9v2 float), (r9v2 float) binds: [B:65:0x01d4, B:77:0x0203, B:79:0x0207, B:51:0x01a8, B:54:0x01b2, B:56:0x01b6] A[DONT_GENERATE, DONT_INLINE]
  0x021d: PHI (r13v13 float) = (r13v9 float), (r13v10 float), (r13v10 float), (r13v9 float), (r13v9 float), (r13v9 float) binds: [B:65:0x01d4, B:77:0x0203, B:79:0x0207, B:51:0x01a8, B:54:0x01b2, B:56:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void calculateBounds$graphics_shapes_release(float[] r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.Cubic.calculateBounds$graphics_shapes_release(float[], boolean):void");
    }

    public final Cubic div(float f) {
        return times(1.0f / f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Cubic) {
            return Arrays.equals(this.points, ((Cubic) obj).points);
        }
        return false;
    }

    public final float getAnchor0X() {
        return this.points[0];
    }

    public final float getAnchor0Y() {
        return this.points[1];
    }

    public final float getAnchor1X() {
        return this.points[6];
    }

    public final float getAnchor1Y() {
        return this.points[7];
    }

    public final float getControl0X() {
        return this.points[2];
    }

    public final float getControl0Y() {
        return this.points[3];
    }

    public final float getControl1X() {
        return this.points[4];
    }

    public final float getControl1Y() {
        return this.points[5];
    }

    public final float[] getPoints$graphics_shapes_release() {
        return this.points;
    }

    public int hashCode() {
        return Arrays.hashCode(this.points);
    }

    public final Cubic plus(Cubic o) {
        s.g(o, "o");
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.points[i10] + o.points[i10];
        }
        return new Cubic(fArr);
    }

    /* JADX INFO: renamed from: pointOnCurve-OOQOV4g$graphics_shapes_release, reason: not valid java name */
    public final long m7124pointOnCurveOOQOV4g$graphics_shapes_release(float f) {
        float f8 = 1 - f;
        float f10 = f8 * f8 * f8;
        float f11 = 3 * f;
        float f12 = f11 * f8 * f8;
        float f13 = f11 * f * f8;
        float f14 = f * f * f;
        return FloatFloatPair.m4constructorimpl((getAnchor1X() * f14) + (getControl1X() * f13) + (getControl0X() * f12) + (getAnchor0X() * f10), (getAnchor1Y() * f14) + (getControl1Y() * f13) + (getControl0Y() * f12) + (getAnchor0Y() * f10));
    }

    public final Cubic reverse() {
        return CubicKt.Cubic(getAnchor1X(), getAnchor1Y(), getControl1X(), getControl1Y(), getControl0X(), getControl0Y(), getAnchor0X(), getAnchor0Y());
    }

    public final q split(float f) {
        float f8 = 1 - f;
        long jM7124pointOnCurveOOQOV4g$graphics_shapes_release = m7124pointOnCurveOOQOV4g$graphics_shapes_release(f);
        float f10 = f8 * f8;
        float f11 = 2 * f8 * f;
        float f12 = f * f;
        return new q(CubicKt.Cubic(getAnchor0X(), getAnchor0Y(), (getAnchor0X() * f8) + (getControl0X() * f), (getAnchor0Y() * f8) + (getControl0Y() * f), (getControl1X() * f12) + (getControl0X() * f11) + (getAnchor0X() * f10), (getControl1Y() * f12) + (getControl0Y() * f11) + (getAnchor0Y() * f10), PointKt.m7136getXDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m7137getYDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release)), CubicKt.Cubic(PointKt.m7136getXDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m7137getYDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release), (getAnchor1X() * f12) + (getControl1X() * f11) + (getControl0X() * f10), (getAnchor1Y() * f12) + (getControl1Y() * f11) + (getControl0Y() * f10), (getAnchor1X() * f) + (getControl1X() * f8), (getAnchor1Y() * f) + (getControl1Y() * f8), getAnchor1X(), getAnchor1Y()));
    }

    public final Cubic times(float f) {
        float[] fArr = new float[8];
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = this.points[i10] * f;
        }
        return new Cubic(fArr);
    }

    public String toString() {
        return "anchor0: (" + getAnchor0X() + ", " + getAnchor0Y() + ") control0: (" + getControl0X() + ", " + getControl0Y() + "), control1: (" + getControl1X() + ", " + getControl1Y() + "), anchor1: (" + getAnchor1X() + ", " + getAnchor1Y() + ')';
    }

    public final Cubic transformed(PointTransformer f) {
        s.g(f, "f");
        MutableCubic mutableCubic = new MutableCubic();
        t.m(0, this.points, mutableCubic.getPoints$graphics_shapes_release(), 14);
        mutableCubic.transform(f);
        return mutableCubic;
    }

    public final boolean zeroLength$graphics_shapes_release() {
        return Math.abs(getAnchor0X() - getAnchor1X()) < 1.0E-4f && Math.abs(getAnchor0Y() - getAnchor1Y()) < 1.0E-4f;
    }

    public /* synthetic */ Cubic(long j10, long j11, long j12, long j13, k kVar) {
        this(j10, j11, j12, j13);
    }

    public final Cubic div(int i10) {
        return div(i10);
    }

    public final Cubic times(int i10) {
        return times(i10);
    }

    public Cubic(float[] points) {
        s.g(points, "points");
        this.points = points;
        if (points.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public /* synthetic */ Cubic(float[] fArr, int i10, k kVar) {
        this((i10 & 1) != 0 ? new float[8] : fArr);
    }

    private Cubic(long j10, long j11, long j12, long j13) {
        this(new float[]{PointKt.m7136getXDnnuFBc(j10), PointKt.m7137getYDnnuFBc(j10), PointKt.m7136getXDnnuFBc(j11), PointKt.m7137getYDnnuFBc(j11), PointKt.m7136getXDnnuFBc(j12), PointKt.m7137getYDnnuFBc(j12), PointKt.m7136getXDnnuFBc(j13), PointKt.m7137getYDnnuFBc(j13)});
    }
}
