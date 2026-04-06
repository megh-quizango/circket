package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PointKt {
    /* JADX INFO: renamed from: clockwise-ybeJwSQ, reason: not valid java name */
    public static final boolean m7127clockwiseybeJwSQ(long j10, long j11) {
        return (m7137getYDnnuFBc(j11) * m7136getXDnnuFBc(j10)) - (m7136getXDnnuFBc(j11) * m7137getYDnnuFBc(j10)) > 0.0f;
    }

    /* JADX INFO: renamed from: copy-5P9i7ZU, reason: not valid java name */
    public static final long m7128copy5P9i7ZU(long j10, float f, float f8) {
        return FloatFloatPair.m4constructorimpl(f, f8);
    }

    /* JADX INFO: renamed from: copy-5P9i7ZU$default, reason: not valid java name */
    public static /* synthetic */ long m7129copy5P9i7ZU$default(long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if ((i10 & 2) != 0) {
            f8 = Float.intBitsToFloat((int) (4294967295L & j10));
        }
        return m7128copy5P9i7ZU(j10, f, f8);
    }

    /* JADX INFO: renamed from: div-so9K2fw, reason: not valid java name */
    public static final long m7130divso9K2fw(long j10, float f) {
        return FloatFloatPair.m4constructorimpl(m7136getXDnnuFBc(j10) / f, m7137getYDnnuFBc(j10) / f);
    }

    /* JADX INFO: renamed from: dotProduct-5P9i7ZU, reason: not valid java name */
    public static final float m7131dotProduct5P9i7ZU(long j10, float f, float f8) {
        return (m7137getYDnnuFBc(j10) * f8) + (m7136getXDnnuFBc(j10) * f);
    }

    /* JADX INFO: renamed from: dotProduct-ybeJwSQ, reason: not valid java name */
    public static final float m7132dotProductybeJwSQ(long j10, long j11) {
        return (m7137getYDnnuFBc(j11) * m7137getYDnnuFBc(j10)) + (m7136getXDnnuFBc(j11) * m7136getXDnnuFBc(j10));
    }

    /* JADX INFO: renamed from: getDirection-DnnuFBc, reason: not valid java name */
    public static final long m7133getDirectionDnnuFBc(long j10) {
        float fM7134getDistanceDnnuFBc = m7134getDistanceDnnuFBc(j10);
        if (fM7134getDistanceDnnuFBc > 0.0f) {
            return m7130divso9K2fw(j10, fM7134getDistanceDnnuFBc);
        }
        throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
    }

    /* JADX INFO: renamed from: getDistance-DnnuFBc, reason: not valid java name */
    public static final float m7134getDistanceDnnuFBc(long j10) {
        return (float) Math.sqrt((m7137getYDnnuFBc(j10) * m7137getYDnnuFBc(j10)) + (m7136getXDnnuFBc(j10) * m7136getXDnnuFBc(j10)));
    }

    /* JADX INFO: renamed from: getDistanceSquared-DnnuFBc, reason: not valid java name */
    public static final float m7135getDistanceSquaredDnnuFBc(long j10) {
        return (m7137getYDnnuFBc(j10) * m7137getYDnnuFBc(j10)) + (m7136getXDnnuFBc(j10) * m7136getXDnnuFBc(j10));
    }

    /* JADX INFO: renamed from: getX-DnnuFBc, reason: not valid java name */
    public static final float m7136getXDnnuFBc(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getY-DnnuFBc, reason: not valid java name */
    public static final float m7137getYDnnuFBc(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: interpolate-dLqxh1s, reason: not valid java name */
    public static final long m7138interpolatedLqxh1s(long j10, long j11, float f) {
        return FloatFloatPair.m4constructorimpl(Utils.interpolate(m7136getXDnnuFBc(j10), m7136getXDnnuFBc(j11), f), Utils.interpolate(m7137getYDnnuFBc(j10), m7137getYDnnuFBc(j11), f));
    }

    /* JADX INFO: renamed from: minus-ybeJwSQ, reason: not valid java name */
    public static final long m7139minusybeJwSQ(long j10, long j11) {
        return FloatFloatPair.m4constructorimpl(m7136getXDnnuFBc(j10) - m7136getXDnnuFBc(j11), m7137getYDnnuFBc(j10) - m7137getYDnnuFBc(j11));
    }

    /* JADX INFO: renamed from: plus-ybeJwSQ, reason: not valid java name */
    public static final long m7140plusybeJwSQ(long j10, long j11) {
        return FloatFloatPair.m4constructorimpl(m7136getXDnnuFBc(j11) + m7136getXDnnuFBc(j10), m7137getYDnnuFBc(j11) + m7137getYDnnuFBc(j10));
    }

    /* JADX INFO: renamed from: rem-so9K2fw, reason: not valid java name */
    public static final long m7141remso9K2fw(long j10, float f) {
        return FloatFloatPair.m4constructorimpl(m7136getXDnnuFBc(j10) % f, m7137getYDnnuFBc(j10) % f);
    }

    /* JADX INFO: renamed from: times-so9K2fw, reason: not valid java name */
    public static final long m7142timesso9K2fw(long j10, float f) {
        return FloatFloatPair.m4constructorimpl(m7136getXDnnuFBc(j10) * f, m7137getYDnnuFBc(j10) * f);
    }

    /* JADX INFO: renamed from: transformed-so9K2fw, reason: not valid java name */
    public static final long m7143transformedso9K2fw(long j10, PointTransformer f) {
        s.g(f, "f");
        long jMo7145transformXgqJiTY = f.mo7145transformXgqJiTY(m7136getXDnnuFBc(j10), m7137getYDnnuFBc(j10));
        return FloatFloatPair.m4constructorimpl(Float.intBitsToFloat((int) (jMo7145transformXgqJiTY >> 32)), Float.intBitsToFloat((int) (jMo7145transformXgqJiTY & 4294967295L)));
    }

    /* JADX INFO: renamed from: unaryMinus-DnnuFBc, reason: not valid java name */
    public static final long m7144unaryMinusDnnuFBc(long j10) {
        return FloatFloatPair.m4constructorimpl(-m7136getXDnnuFBc(j10), -m7137getYDnnuFBc(j10));
    }
}
