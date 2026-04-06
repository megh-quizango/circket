package androidx.graphics.shapes;

import androidx.annotation.IntRange;
import androidx.collection.FloatFloatPair;
import androidx.collection.MutableFloatList;
import androidx.graphics.shapes.Feature;
import d9.q;
import e9.c0;
import e9.e0;
import e9.m0;
import e9.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RoundedPolygonKt {
    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10) {
        return RoundedPolygon$default(i10, 0.0f, 0.0f, 0.0f, null, null, 62, null);
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(int i10, float f, float f8, float f10, CornerRounding cornerRounding, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f8 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 16) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i11 & 32) != 0) {
            list = null;
        }
        List list2 = list;
        return RoundedPolygon(i10, f, f8, f10, cornerRounding, list2);
    }

    private static final long calculateCenter(float[] fArr) {
        float f = 0.0f;
        int i10 = 0;
        float f8 = 0.0f;
        while (i10 < fArr.length) {
            int i11 = i10 + 1;
            f += fArr[i10];
            i10 += 2;
            f8 += fArr[i11];
        }
        float f10 = 2;
        return FloatFloatPair.m4constructorimpl((f / fArr.length) / f10, (f8 / fArr.length) / f10);
    }

    private static final float[] verticesFromNumVerts(int i10, float f, float f8, float f10) {
        float[] fArr = new float[i10 * 2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            float f11 = f;
            long jM7140plusybeJwSQ = PointKt.m7140plusybeJwSQ(Utils.m7156radialToCartesianL6JJ3z0$default(f11, (Utils.getFloatPi() / i10) * 2 * i11, 0L, 4, null), FloatFloatPair.m4constructorimpl(f8, f10));
            int i13 = i12 + 1;
            fArr[i12] = PointKt.m7136getXDnnuFBc(jM7140plusybeJwSQ);
            i12 += 2;
            fArr[i13] = PointKt.m7137getYDnnuFBc(jM7140plusybeJwSQ);
            i11++;
            f = f11;
        }
        return fArr;
    }

    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f) {
        return RoundedPolygon$default(i10, f, 0.0f, 0.0f, null, null, 60, null);
    }

    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f, float f8) {
        return RoundedPolygon$default(i10, f, f8, 0.0f, null, null, 56, null);
    }

    public static /* synthetic */ RoundedPolygon RoundedPolygon$default(float[] fArr, CornerRounding cornerRounding, List list, float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        if ((i10 & 8) != 0) {
            f = Float.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            f8 = Float.MIN_VALUE;
        }
        return RoundedPolygon(fArr, cornerRounding, (List<CornerRounding>) list, f, f8);
    }

    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f, float f8, float f10) {
        return RoundedPolygon$default(i10, f, f8, f10, null, null, 48, null);
    }

    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f, float f8, float f10, CornerRounding rounding) {
        s.g(rounding, "rounding");
        return RoundedPolygon$default(i10, f, f8, f10, rounding, null, 32, null);
    }

    public static final RoundedPolygon RoundedPolygon(float[] vertices) {
        s.g(vertices, "vertices");
        return RoundedPolygon$default(vertices, null, null, 0.0f, 0.0f, 30, null);
    }

    public static final RoundedPolygon RoundedPolygon(float[] vertices, CornerRounding rounding) {
        s.g(vertices, "vertices");
        s.g(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, null, 0.0f, 0.0f, 28, null);
    }

    public static final RoundedPolygon RoundedPolygon(float[] vertices, CornerRounding rounding, List<CornerRounding> list) {
        s.g(vertices, "vertices");
        s.g(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, list, 0.0f, 0.0f, 24, null);
    }

    public static final RoundedPolygon RoundedPolygon(float[] vertices, CornerRounding rounding, List<CornerRounding> list, float f) {
        s.g(vertices, "vertices");
        s.g(rounding, "rounding");
        return RoundedPolygon$default(vertices, rounding, list, f, 0.0f, 16, null);
    }

    public static final RoundedPolygon RoundedPolygon(@IntRange(from = 3) int i10, float f, float f8, float f10, CornerRounding rounding, List<CornerRounding> list) {
        s.g(rounding, "rounding");
        return RoundedPolygon(verticesFromNumVerts(i10, f, f8, f10), rounding, list, f8, f10);
    }

    public static final RoundedPolygon RoundedPolygon(RoundedPolygon source) {
        s.g(source, "source");
        return new RoundedPolygon(source.getFeatures$graphics_shapes_release(), source.getCenterX(), source.getCenterY());
    }

    public static final RoundedPolygon RoundedPolygon(float[] vertices, CornerRounding rounding, List<CornerRounding> list, float f, float f8) {
        long jCalculateCenter;
        q qVar;
        CornerRounding cornerRounding;
        Float fValueOf = Float.valueOf(1.0f);
        s.g(vertices, "vertices");
        s.g(rounding, "rounding");
        if (vertices.length >= 6) {
            int i10 = 2;
            int i11 = 1;
            if (vertices.length % 2 != 1) {
                if (list != null && list.size() * 2 != vertices.length) {
                    throw new IllegalArgumentException("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
                }
                ArrayList arrayList = new ArrayList();
                int length = vertices.length / 2;
                ArrayList arrayList2 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                while (i13 < length) {
                    CornerRounding cornerRounding2 = (list == null || (cornerRounding = list.get(i13)) == null) ? rounding : cornerRounding;
                    int i14 = (((i13 + length) - i11) % length) * 2;
                    int i15 = i13 + 1;
                    int i16 = (i15 % length) * 2;
                    int i17 = i13 * 2;
                    arrayList2.add(new RoundedCorner(FloatFloatPair.m4constructorimpl(vertices[i14], vertices[i14 + i11]), FloatFloatPair.m4constructorimpl(vertices[i17], vertices[i17 + i11]), FloatFloatPair.m4constructorimpl(vertices[i16], vertices[i16 + 1]), cornerRounding2, null));
                    i13 = i15;
                    i11 = i11;
                }
                int i18 = i11;
                f fVarH = h.h(0, length);
                ArrayList arrayList3 = new ArrayList(e0.n(fVarH, 10));
                Iterator it = fVarH.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((w0) it).nextInt();
                    int i19 = (iNextInt + 1) % length;
                    float expectedRoundCut = ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedRoundCut() + ((RoundedCorner) arrayList2.get(i19)).getExpectedRoundCut();
                    float expectedCut = ((RoundedCorner) arrayList2.get(iNextInt)).getExpectedCut() + ((RoundedCorner) arrayList2.get(i19)).getExpectedCut();
                    int i20 = iNextInt * 2;
                    int i21 = i19 * 2;
                    float fDistance = Utils.distance(vertices[i20] - vertices[i21], vertices[i20 + 1] - vertices[i21 + 1]);
                    if (expectedRoundCut > fDistance) {
                        qVar = new q(Float.valueOf(fDistance / expectedRoundCut), Float.valueOf(0.0f));
                    } else if (expectedCut > fDistance) {
                        qVar = new q(fValueOf, Float.valueOf((fDistance - expectedRoundCut) / (expectedCut - expectedRoundCut)));
                    } else {
                        qVar = new q(fValueOf, fValueOf);
                    }
                    arrayList3.add(qVar);
                }
                for (int i22 = 0; i22 < length; i22++) {
                    MutableFloatList mutableFloatList = new MutableFloatList(2);
                    for (int i23 = 0; i23 < 2; i23++) {
                        q qVar2 = (q) arrayList3.get((((i22 + length) - 1) + i23) % length);
                        mutableFloatList.add(((((RoundedCorner) arrayList2.get(i22)).getExpectedCut() - ((RoundedCorner) arrayList2.get(i22)).getExpectedRoundCut()) * ((Number) qVar2.k).floatValue()) + (((RoundedCorner) arrayList2.get(i22)).getExpectedRoundCut() * ((Number) qVar2.f1832j).floatValue()));
                    }
                    arrayList.add(((RoundedCorner) arrayList2.get(i22)).getCubics(mutableFloatList.get(0), mutableFloatList.get(i18)));
                }
                ArrayList arrayList4 = new ArrayList();
                while (i12 < length) {
                    int i24 = i12 + 1;
                    int i25 = i24 % length;
                    int i26 = i12 * 2;
                    long jM4constructorimpl = FloatFloatPair.m4constructorimpl(vertices[i26], vertices[i26 + i18]);
                    int i27 = (((i12 + length) - i18) % length) * i10;
                    long jM4constructorimpl2 = FloatFloatPair.m4constructorimpl(vertices[i27], vertices[i27 + i18]);
                    int i28 = i25 * 2;
                    arrayList4.add(new Feature.Corner((List) arrayList.get(i12), jM4constructorimpl, ((RoundedCorner) arrayList2.get(i12)).m7148getCenter1ufDz9w(), PointKt.m7127clockwiseybeJwSQ(PointKt.m7139minusybeJwSQ(jM4constructorimpl, jM4constructorimpl2), PointKt.m7139minusybeJwSQ(FloatFloatPair.m4constructorimpl(vertices[i28], vertices[i28 + i18]), jM4constructorimpl)), null));
                    arrayList4.add(new Feature.Edge(c0.c(Cubic.Companion.straightLine(((Cubic) m0.H((List) arrayList.get(i12))).getAnchor1X(), ((Cubic) m0.H((List) arrayList.get(i12))).getAnchor1Y(), ((Cubic) m0.B((List) arrayList.get(i25))).getAnchor0X(), ((Cubic) m0.B((List) arrayList.get(i25))).getAnchor0Y()))));
                    i12 = i24;
                    i10 = 2;
                }
                if (f == Float.MIN_VALUE || f8 == Float.MIN_VALUE) {
                    jCalculateCenter = calculateCenter(vertices);
                } else {
                    jCalculateCenter = FloatFloatPair.m4constructorimpl(f, f8);
                }
                return new RoundedPolygon(arrayList4, Float.intBitsToFloat((int) (jCalculateCenter >> 32)), Float.intBitsToFloat((int) (jCalculateCenter & 4294967295L)));
            }
            throw new IllegalArgumentException("The vertices array should have even size");
        }
        throw new IllegalArgumentException("Polygons must have at least 3 vertices");
    }
}
