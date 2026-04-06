package androidx.graphics.shapes;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.media3.extractor.ts.PsExtractor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e9.d0;
import e9.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import y9.e;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ShapesKt {
    public static final RoundedPolygon circle(RoundedPolygon.Companion companion) {
        s.g(companion, "<this>");
        return circle$default(companion, 0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    public static /* synthetic */ RoundedPolygon circle$default(RoundedPolygon.Companion companion, int i10, float f, float f8, float f10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8;
        }
        if ((i11 & 2) != 0) {
            f = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f8 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f10 = 0.0f;
        }
        return circle(companion, i10, f, f8, f10);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion) {
        s.g(companion, "<this>");
        return pill$default(companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
    }

    public static /* synthetic */ RoundedPolygon pill$default(RoundedPolygon.Companion companion, float f, float f8, float f10, float f11, float f12, int i10, Object obj) {
        float f13;
        float f14;
        float f15;
        float f16;
        RoundedPolygon.Companion companion2;
        float f17;
        if ((i10 & 1) != 0) {
            f = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 16) != 0) {
            f13 = 0.0f;
            f16 = f10;
            f14 = f11;
            f17 = f;
            f15 = f8;
            companion2 = companion;
        } else {
            f13 = f12;
            f14 = f11;
            f15 = f8;
            f16 = f10;
            companion2 = companion;
            f17 = f;
        }
        return pill(companion2, f17, f15, f16, f14, f13);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion) {
        s.g(companion, "<this>");
        return pillStar$default(companion, 0.0f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2047, null);
    }

    public static /* synthetic */ RoundedPolygon pillStar$default(RoundedPolygon.Companion companion, float f, float f8, int i10, float f10, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f11, float f12, float f13, float f14, int i11, Object obj) {
        float f15;
        float f16;
        float f17;
        float f18;
        CornerRounding cornerRounding3;
        List list2;
        float f19;
        CornerRounding cornerRounding4;
        float f20;
        int i12;
        RoundedPolygon.Companion companion2;
        float f21;
        if ((i11 & 1) != 0) {
            f = 2.0f;
        }
        if ((i11 & 2) != 0) {
            f8 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            i10 = 8;
        }
        if ((i11 & 8) != 0) {
            f10 = 0.5f;
        }
        if ((i11 & 16) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i11 & 32) != 0) {
            cornerRounding2 = null;
        }
        if ((i11 & 64) != 0) {
            list = null;
        }
        if ((i11 & 128) != 0) {
            f11 = 0.5f;
        }
        if ((i11 & 256) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 512) != 0) {
            f13 = 0.0f;
        }
        if ((i11 & 1024) != 0) {
            f15 = 0.0f;
            f18 = f12;
            f16 = f13;
            list2 = list;
            f17 = f11;
            cornerRounding4 = cornerRounding;
            cornerRounding3 = cornerRounding2;
            i12 = i10;
            f19 = f10;
            f21 = f;
            f20 = f8;
            companion2 = companion;
        } else {
            f15 = f14;
            f16 = f13;
            f17 = f11;
            f18 = f12;
            cornerRounding3 = cornerRounding2;
            list2 = list;
            f19 = f10;
            cornerRounding4 = cornerRounding;
            f20 = f8;
            i12 = i10;
            companion2 = companion;
            f21 = f;
        }
        return pillStar(companion2, f21, f20, i12, f19, cornerRounding4, cornerRounding3, list2, f17, f18, f16, f15);
    }

    private static final float[] pillStarVerticesFromNumVerts(int i10, float f, float f8, float f10, float f11, float f12, float f13, float f14) {
        int i11;
        float f15;
        float f16;
        float f17;
        long jM4constructorimpl;
        float fMin = Math.min(f, f8);
        float f18 = f8 - f;
        if (f18 < 0.0f) {
            f18 = 0.0f;
        }
        float f19 = f - f8;
        if (f19 < 0.0f) {
            f19 = 0.0f;
        }
        float f20 = 2;
        float f21 = f18 / f20;
        float f22 = f19 / f20;
        float fInterpolate = Utils.interpolate(f10, 1.0f, f11) * Utils.getTwoPi() * fMin;
        float f23 = (f20 * f18) + (f20 * f19) + fInterpolate;
        float f24 = fInterpolate / 4;
        float f25 = f21 + f24;
        float f26 = f25 + f19;
        float f27 = f26 + f24;
        float f28 = f27 + f18;
        float f29 = f28 + f24;
        float f30 = f29 + f19;
        float f31 = f30 + f24;
        float[] fArr = {0.0f, f21, f25, f26, f27, f28, f29, f30, f31, f31 + f21, f23};
        int i12 = i10 * 2;
        float f32 = f23 / i12;
        float f33 = f12 * f23;
        float[] fArr2 = new float[i10 * 4];
        float f34 = f19;
        long jM4constructorimpl2 = FloatFloatPair.m4constructorimpl(f22, f21);
        float f35 = -f22;
        long jM4constructorimpl3 = FloatFloatPair.m4constructorimpl(f35, f21);
        float f36 = -f21;
        long jM4constructorimpl4 = FloatFloatPair.m4constructorimpl(f35, f36);
        long jM4constructorimpl5 = FloatFloatPair.m4constructorimpl(f22, f36);
        float f37 = f18;
        float f38 = f21;
        int i13 = 0;
        float f39 = 0.0f;
        boolean z10 = false;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i12) {
            float f40 = f33 % f23;
            if (f40 < f39) {
                i14 = 0;
            }
            while (true) {
                int i16 = (i14 + 1) % 11;
                float f41 = fArr[i16];
                if (f40 >= f41) {
                    f38 = fArr[(i16 + 1) % 11];
                    i14 = i16;
                    f39 = f41;
                } else {
                    float f42 = (f40 - f39) / (f38 - f39);
                    if (z10) {
                        i11 = i13;
                        f15 = fMin * f10;
                    } else {
                        i11 = i13;
                        f15 = fMin;
                    }
                    switch (i14) {
                        case 0:
                            f16 = f21;
                            float f43 = f15;
                            f17 = f22;
                            jM4constructorimpl = FloatFloatPair.m4constructorimpl(f43, f42 * f16);
                            break;
                        case 1:
                            f16 = f21;
                            float f44 = f15;
                            f17 = f22;
                            jM4constructorimpl = PointKt.m7140plusybeJwSQ(Utils.m7156radialToCartesianL6JJ3z0$default(f44, (Utils.getFloatPi() * f42) / f20, 0L, 4, null), jM4constructorimpl2);
                            break;
                        case 2:
                            f16 = f21;
                            float f45 = f15;
                            f17 = f22;
                            jM4constructorimpl = FloatFloatPair.m4constructorimpl(f17 - (f42 * f34), f45);
                            break;
                        case 3:
                            f16 = f21;
                            float f46 = f15;
                            f17 = f22;
                            jM4constructorimpl = PointKt.m7140plusybeJwSQ(Utils.m7156radialToCartesianL6JJ3z0$default(f46, ((Utils.getFloatPi() * f42) / f20) + (Utils.getFloatPi() / f20), 0L, 4, null), jM4constructorimpl3);
                            break;
                        case 4:
                            f16 = f21;
                            float f47 = f15;
                            f17 = f22;
                            jM4constructorimpl = FloatFloatPair.m4constructorimpl(-f47, f16 - (f42 * f37));
                            break;
                        case 5:
                            f16 = f21;
                            float f48 = f15;
                            f17 = f22;
                            jM4constructorimpl = PointKt.m7140plusybeJwSQ(Utils.m7156radialToCartesianL6JJ3z0$default(f48, ((Utils.getFloatPi() * f42) / f20) + Utils.getFloatPi(), 0L, 4, null), jM4constructorimpl4);
                            break;
                        case 6:
                            f16 = f21;
                            float f49 = f15;
                            f17 = f22;
                            jM4constructorimpl = FloatFloatPair.m4constructorimpl((f42 * f34) + f35, -f49);
                            break;
                        case 7:
                            f16 = f21;
                            float f50 = f15;
                            f17 = f22;
                            jM4constructorimpl = PointKt.m7140plusybeJwSQ(Utils.m7156radialToCartesianL6JJ3z0$default(f50, ((Utils.getFloatPi() * f42) / f20) + (Utils.getFloatPi() * 1.5f), 0L, 4, null), jM4constructorimpl5);
                            break;
                        default:
                            f16 = f21;
                            jM4constructorimpl = FloatFloatPair.m4constructorimpl(f15, (f42 * f21) + f36);
                            f17 = f22;
                            break;
                    }
                    int i17 = i15 + 1;
                    fArr2[i15] = PointKt.m7136getXDnnuFBc(jM4constructorimpl) + f13;
                    i15 += 2;
                    fArr2[i17] = PointKt.m7137getYDnnuFBc(jM4constructorimpl) + f14;
                    f33 += f32;
                    z10 = !z10;
                    f22 = f17;
                    i13 = i11 + 1;
                    f21 = f16;
                }
            }
        }
        return fArr2;
    }

    public static final RoundedPolygon rectangle(RoundedPolygon.Companion companion, float f, float f8, CornerRounding rounding, List<CornerRounding> list, float f10, float f11) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        float f12 = 2;
        float f13 = f / f12;
        float f14 = f10 - f13;
        float f15 = f8 / f12;
        float f16 = f11 - f15;
        float f17 = f13 + f10;
        float f18 = f15 + f11;
        return RoundedPolygonKt.RoundedPolygon(new float[]{f17, f18, f14, f18, f14, f16, f17, f16}, rounding, list, f10, f11);
    }

    public static /* synthetic */ RoundedPolygon rectangle$default(RoundedPolygon.Companion companion, float f, float f8, CornerRounding cornerRounding, List list, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 2.0f;
        }
        if ((i10 & 4) != 0) {
            cornerRounding = CornerRounding.Unrounded;
        }
        if ((i10 & 8) != 0) {
            list = null;
        }
        if ((i10 & 16) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 32) != 0) {
            f11 = 0.0f;
        }
        return rectangle(companion, f, f8, cornerRounding, list, f10, f11);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10) {
        s.g(companion, "<this>");
        return star$default(companion, i10, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 254, null);
    }

    public static /* synthetic */ RoundedPolygon star$default(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding cornerRounding, CornerRounding cornerRounding2, List list, float f10, float f11, int i11, Object obj) {
        return star(companion, i10, (i11 & 2) != 0 ? 1.0f : f, (i11 & 4) != 0 ? 0.5f : f8, (i11 & 8) != 0 ? CornerRounding.Unrounded : cornerRounding, (i11 & 16) != 0 ? null : cornerRounding2, (i11 & 32) == 0 ? list : null, (i11 & 64) != 0 ? 0.0f : f10, (i11 & 128) != 0 ? 0.0f : f11);
    }

    private static final float[] starVerticesFromNumVerts(int i10, float f, float f8, float f10, float f11) {
        float[] fArr = new float[i10 * 4];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f12 = i10;
            long jM7156radialToCartesianL6JJ3z0$default = Utils.m7156radialToCartesianL6JJ3z0$default(f, (Utils.getFloatPi() / f12) * 2 * i12, 0L, 4, null);
            fArr[i11] = PointKt.m7136getXDnnuFBc(jM7156radialToCartesianL6JJ3z0$default) + f10;
            fArr[i11 + 1] = PointKt.m7137getYDnnuFBc(jM7156radialToCartesianL6JJ3z0$default) + f11;
            long jM7156radialToCartesianL6JJ3z0$default2 = Utils.m7156radialToCartesianL6JJ3z0$default(f8, (Utils.getFloatPi() / f12) * ((i12 * 2) + 1), 0L, 4, null);
            int i13 = i11 + 3;
            fArr[i11 + 2] = PointKt.m7136getXDnnuFBc(jM7156radialToCartesianL6JJ3z0$default2) + f10;
            i11 += 4;
            fArr[i13] = PointKt.m7137getYDnnuFBc(jM7156radialToCartesianL6JJ3z0$default2) + f11;
        }
        return fArr;
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, @IntRange(from = 3) int i10) {
        s.g(companion, "<this>");
        return circle$default(companion, i10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f) {
        s.g(companion, "<this>");
        return pill$default(companion, f, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f) {
        s.g(companion, "<this>");
        return pillStar$default(companion, f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2046, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f) {
        s.g(companion, "<this>");
        return star$default(companion, i10, f, 0.0f, null, null, null, 0.0f, 0.0f, 252, null);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f) {
        s.g(companion, "<this>");
        return circle$default(companion, i10, f, 0.0f, 0.0f, 12, null);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f8) {
        s.g(companion, "<this>");
        return pill$default(companion, f, f8, 0.0f, 0.0f, 0.0f, 28, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8) {
        s.g(companion, "<this>");
        return pillStar$default(companion, f, f8, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2044, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8) {
        s.g(companion, "<this>");
        return star$default(companion, i10, f, f8, null, null, null, 0.0f, 0.0f, 248, null);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f, float f8) {
        s.g(companion, "<this>");
        return circle$default(companion, i10, f, f8, 0.0f, 8, null);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f8, float f10) {
        s.g(companion, "<this>");
        return pill$default(companion, f, f8, f10, 0.0f, 0.0f, 24, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10) {
        s.g(companion, "<this>");
        return pillStar$default(companion, f, f8, i10, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2040, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding rounding) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return star$default(companion, i10, f, f8, rounding, null, null, 0.0f, 0.0f, PsExtractor.VIDEO_STREAM_MASK, null);
    }

    public static final RoundedPolygon circle(RoundedPolygon.Companion companion, @IntRange(from = 3) int i10, float f, float f8, float f10) {
        s.g(companion, "<this>");
        if (i10 >= 3) {
            return RoundedPolygonKt.RoundedPolygon$default(i10, f / ((float) Math.cos(Utils.getFloatPi() / i10)), f8, f10, new CornerRounding(f, 0.0f, 2, null), null, 32, null);
        }
        throw new IllegalArgumentException("Circle must have at least three vertices");
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f8, float f10, float f11) {
        s.g(companion, "<this>");
        return pill$default(companion, f, f8, f10, f11, 0.0f, 16, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10) {
        s.g(companion, "<this>");
        return pillStar$default(companion, f, f8, i10, f10, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2032, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding rounding, CornerRounding cornerRounding) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return star$default(companion, i10, f, f8, rounding, cornerRounding, null, 0.0f, 0.0f, 224, null);
    }

    public static final RoundedPolygon pill(RoundedPolygon.Companion companion, float f, float f8, float f10, float f11, float f12) {
        s.g(companion, "<this>");
        if (f > 0.0f && f8 > 0.0f) {
            float f13 = 2;
            float f14 = f / f13;
            float f15 = f8 / f13;
            float f16 = f14 + f11;
            float f17 = f15 + f12;
            float f18 = (-f14) + f11;
            float f19 = (-f15) + f12;
            return RoundedPolygonKt.RoundedPolygon$default(new float[]{f16, f17, f18, f17, f18, f19, f16, f19}, new CornerRounding(Math.min(f14, f15), f10), null, f11, f12, 4, null);
        }
        throw new IllegalArgumentException("Pill shapes must have positive width and height");
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2016, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return star$default(companion, i10, f, f8, rounding, cornerRounding, list, 0.0f, 0.0f, PsExtractor.AUDIO_STREAM, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, cornerRounding, null, 0.0f, 0.0f, 0.0f, 0.0f, 1984, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, float f10) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return star$default(companion, i10, f, f8, rounding, cornerRounding, list, f10, 0.0f, 128, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, cornerRounding, list, 0.0f, 0.0f, 0.0f, 0.0f, 1920, null);
    }

    public static final RoundedPolygon star(RoundedPolygon.Companion companion, int i10, float f, float f8, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, float f10, float f11) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        if (f <= 0.0f || f8 <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f8 < f) {
            if (list == null && cornerRounding != null) {
                f fVarH = h.h(0, i10);
                list = new ArrayList<>();
                e it = fVarH.iterator();
                while (it.l) {
                    it.nextInt();
                    i0.r(d0.i(rounding, cornerRounding), list);
                }
            }
            return RoundedPolygonKt.RoundedPolygon(starVerticesFromNumVerts(i10, f, f8, f10, f11), rounding, list, f10, f11);
        }
        throw new IllegalArgumentException("innerRadius must be less than radius");
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f11) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, cornerRounding, list, f11, 0.0f, 0.0f, 0.0f, 1792, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f12) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, cornerRounding, list, f11, f12, 0.0f, 0.0f, 1536, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f12, float f13) {
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        return pillStar$default(companion, f, f8, i10, f10, rounding, cornerRounding, list, f11, f12, f13, 0.0f, 1024, null);
    }

    public static final RoundedPolygon pillStar(RoundedPolygon.Companion companion, float f, float f8, int i10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, CornerRounding rounding, CornerRounding cornerRounding, List<CornerRounding> list, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f12, float f13, float f14) {
        List<CornerRounding> arrayList;
        s.g(companion, "<this>");
        s.g(rounding, "rounding");
        if (f <= 0.0f || f8 <= 0.0f) {
            throw new IllegalArgumentException("Pill shapes must have positive width and height");
        }
        if (f10 > 0.0f && f10 <= 1.0f) {
            if (list != null || cornerRounding == null) {
                arrayList = list;
            } else {
                f fVarH = h.h(0, i10);
                arrayList = new ArrayList<>();
                e it = fVarH.iterator();
                while (it.l) {
                    it.nextInt();
                    i0.r(d0.i(rounding, cornerRounding), arrayList);
                }
            }
            return RoundedPolygonKt.RoundedPolygon(pillStarVerticesFromNumVerts(i10, f, f8, f10, f11, f12, f13, f14), rounding, arrayList, f13, f14);
        }
        throw new IllegalArgumentException("innerRadius must be between 0 and 1");
    }
}
