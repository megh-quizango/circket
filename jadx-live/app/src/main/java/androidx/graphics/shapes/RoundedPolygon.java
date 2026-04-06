package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import d9.q;
import e9.c0;
import e9.d0;
import e9.m0;
import f9.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RoundedPolygon {
    public static final Companion Companion = new Companion(null);
    private final float centerX;
    private final float centerY;
    private final List<Cubic> cubics;
    private final List<Feature> features;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoundedPolygon(List<? extends Feature> features, float f, float f8) {
        ArrayList arrayListJ;
        ArrayList arrayListJ2;
        Cubic cubic;
        List<Cubic> cubics;
        s.g(features, "features");
        this.features = features;
        this.centerX = f;
        this.centerY = f8;
        b bVarB = c0.b();
        int i10 = 0;
        Cubic cubic2 = null;
        if (features.size() <= 0 || ((Feature) features.get(0)).getCubics().size() != 3) {
            arrayListJ = null;
            arrayListJ2 = null;
        } else {
            q qVarSplit = ((Feature) features.get(0)).getCubics().get(1).split(0.5f);
            Cubic cubic3 = (Cubic) qVarSplit.f1832j;
            Cubic cubic4 = (Cubic) qVarSplit.k;
            arrayListJ2 = d0.j(((Feature) features.get(0)).getCubics().get(0), cubic3);
            arrayListJ = d0.j(cubic4, ((Feature) features.get(0)).getCubics().get(2));
        }
        int size = features.size();
        if (size >= 0) {
            int i11 = 0;
            Cubic cubic5 = null;
            while (true) {
                if (i11 == 0 && arrayListJ != null) {
                    cubics = arrayListJ;
                } else if (i11 != this.features.size()) {
                    cubics = this.features.get(i11).getCubics();
                } else if (arrayListJ2 == null) {
                    break;
                } else {
                    cubics = arrayListJ2;
                }
                int size2 = cubics.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    Cubic cubic6 = cubics.get(i12);
                    if (!cubic6.zeroLength$graphics_shapes_release()) {
                        if (cubic5 != null) {
                            bVarB.add(cubic5);
                        }
                        if (cubic2 == null) {
                            cubic2 = cubic6;
                            cubic5 = cubic2;
                        } else {
                            cubic5 = cubic6;
                        }
                    } else if (cubic5 != null) {
                        cubic5.getPoints$graphics_shapes_release()[6] = cubic6.getAnchor1X();
                        cubic5.getPoints$graphics_shapes_release()[7] = cubic6.getAnchor1Y();
                    }
                }
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
            cubic = cubic2;
            cubic2 = cubic5;
        } else {
            cubic = null;
        }
        if (cubic2 != null && cubic != null) {
            bVarB.add(CubicKt.Cubic(cubic2.getAnchor0X(), cubic2.getAnchor0Y(), cubic2.getControl0X(), cubic2.getControl0Y(), cubic2.getControl1X(), cubic2.getControl1Y(), cubic.getAnchor0X(), cubic.getAnchor0Y()));
        }
        b bVarA = c0.a(bVarB);
        this.cubics = bVarA;
        Object obj = bVarA.get(bVarA.size() - 1);
        int size3 = bVarA.size();
        while (i10 < size3) {
            Cubic cubic7 = this.cubics.get(i10);
            Cubic cubic8 = (Cubic) obj;
            if (Math.abs(cubic7.getAnchor0X() - cubic8.getAnchor1X()) > 1.0E-4f || Math.abs(cubic7.getAnchor0Y() - cubic8.getAnchor1Y()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i10++;
            obj = cubic7;
        }
    }

    public static /* synthetic */ float[] calculateBounds$default(RoundedPolygon roundedPolygon, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return roundedPolygon.calculateBounds(fArr, z10);
    }

    public static /* synthetic */ float[] calculateMaxBounds$default(RoundedPolygon roundedPolygon, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        return roundedPolygon.calculateMaxBounds(fArr);
    }

    public final float[] calculateBounds() {
        return calculateBounds$default(this, null, false, 3, null);
    }

    public final float[] calculateMaxBounds(float[] bounds) {
        s.g(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.cubics.size();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            Cubic cubic = this.cubics.get(i10);
            float fDistanceSquared = Utils.distanceSquared(cubic.getAnchor0X() - this.centerX, cubic.getAnchor0Y() - this.centerY);
            long jM7124pointOnCurveOOQOV4g$graphics_shapes_release = cubic.m7124pointOnCurveOOQOV4g$graphics_shapes_release(0.5f);
            fMax = Math.max(fMax, Math.max(fDistanceSquared, Utils.distanceSquared(PointKt.m7136getXDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release) - this.centerX, PointKt.m7137getYDnnuFBc(jM7124pointOnCurveOOQOV4g$graphics_shapes_release) - this.centerY)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        float f = this.centerX;
        bounds[0] = f - fSqrt;
        float f8 = this.centerY;
        bounds[1] = f8 - fSqrt;
        bounds[2] = f + fSqrt;
        bounds[3] = f8 + fSqrt;
        return bounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoundedPolygon) {
            return s.b(this.features, ((RoundedPolygon) obj).features);
        }
        return false;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    public final List<Feature> getFeatures$graphics_shapes_release() {
        return this.features;
    }

    public int hashCode() {
        return this.features.hashCode();
    }

    public final RoundedPolygon normalized() {
        float[] fArrCalculateBounds$default = calculateBounds$default(this, null, false, 3, null);
        float f = fArrCalculateBounds$default[2] - fArrCalculateBounds$default[0];
        float f8 = fArrCalculateBounds$default[3] - fArrCalculateBounds$default[1];
        final float fMax = Math.max(f, f8);
        float f10 = 2;
        final float f11 = ((fMax - f) / f10) - fArrCalculateBounds$default[0];
        final float f12 = ((fMax - f8) / f10) - fArrCalculateBounds$default[1];
        return transformed(new PointTransformer() { // from class: androidx.graphics.shapes.RoundedPolygon.normalized.1
            @Override // androidx.graphics.shapes.PointTransformer
            /* JADX INFO: renamed from: transform-XgqJiTY */
            public final long mo7145transformXgqJiTY(float f13, float f14) {
                float f15 = f13 + f11;
                float f16 = fMax;
                return FloatFloatPair.m4constructorimpl(f15 / f16, (f14 + f12) / f16);
            }
        });
    }

    public String toString() {
        return "[RoundedPolygon. Cubics = " + m0.G(this.cubics, null, null, null, null, 63) + " || Features = " + m0.G(this.features, null, null, null, null, 63) + " || Center = (" + this.centerX + ", " + this.centerY + ")]";
    }

    public final RoundedPolygon transformed(PointTransformer f) {
        s.g(f, "f");
        long jM7143transformedso9K2fw = PointKt.m7143transformedso9K2fw(FloatFloatPair.m4constructorimpl(this.centerX, this.centerY), f);
        b bVarB = c0.b();
        int size = this.features.size();
        for (int i10 = 0; i10 < size; i10++) {
            bVarB.add(this.features.get(i10).transformed$graphics_shapes_release(f));
        }
        return new RoundedPolygon(c0.a(bVarB), PointKt.m7136getXDnnuFBc(jM7143transformedso9K2fw), PointKt.m7137getYDnnuFBc(jM7143transformedso9K2fw));
    }

    public final float[] calculateBounds(float[] bounds) {
        s.g(bounds, "bounds");
        return calculateBounds$default(this, bounds, false, 2, null);
    }

    public final float[] calculateBounds(float[] bounds, boolean z10) {
        s.g(bounds, "bounds");
        if (bounds.length >= 4) {
            int size = this.cubics.size();
            float fMax = Float.MIN_VALUE;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = Float.MIN_VALUE;
            for (int i10 = 0; i10 < size; i10++) {
                this.cubics.get(i10).calculateBounds$graphics_shapes_release(bounds, z10);
                fMin = Math.min(fMin, bounds[0]);
                fMin2 = Math.min(fMin2, bounds[1]);
                fMax = Math.max(fMax, bounds[2]);
                fMax2 = Math.max(fMax2, bounds[3]);
            }
            bounds[0] = fMin;
            bounds[1] = fMin2;
            bounds[2] = fMax;
            bounds[3] = fMax2;
            return bounds;
        }
        throw new IllegalArgumentException("Required bounds size of 4");
    }
}
