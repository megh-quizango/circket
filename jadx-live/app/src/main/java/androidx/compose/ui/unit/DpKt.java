package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;
import s9.a;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DpKt {
    @Stable
    /* JADX INFO: renamed from: DpOffset-YgX7TsA, reason: not valid java name */
    public static final long m6860DpOffsetYgX7TsA(float f, float f8) {
        return DpOffset.m6895constructorimpl((((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m6861DpSizeYgX7TsA(float f, float f8) {
        return DpSize.m6928constructorimpl((((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: coerceAtLeast-YgX7TsA, reason: not valid java name */
    public static final float m6862coerceAtLeastYgX7TsA(float f, float f8) {
        if (f < f8) {
            f = f8;
        }
        return Dp.m6839constructorimpl(f);
    }

    @Stable
    /* JADX INFO: renamed from: coerceAtMost-YgX7TsA, reason: not valid java name */
    public static final float m6863coerceAtMostYgX7TsA(float f, float f8) {
        if (f > f8) {
            f = f8;
        }
        return Dp.m6839constructorimpl(f);
    }

    @Stable
    /* JADX INFO: renamed from: coerceIn-2z7ARbQ, reason: not valid java name */
    public static final float m6864coerceIn2z7ARbQ(float f, float f8, float f10) {
        return Dp.m6839constructorimpl(h.b(f, f8, f10));
    }

    /* JADX INFO: renamed from: getCenter-EaSLcWc, reason: not valid java name */
    public static final long m6865getCenterEaSLcWc(long j10) {
        float fM6839constructorimpl = Dp.m6839constructorimpl(DpSize.m6937getWidthD9Ej5fM(j10) / 2.0f);
        return DpOffset.m6895constructorimpl((((long) Float.floatToRawIntBits(Dp.m6839constructorimpl(DpSize.m6935getHeightD9Ej5fM(j10) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fM6839constructorimpl) << 32));
    }

    @Stable
    /* JADX INFO: renamed from: getCenter-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m6866getCenterEaSLcWc$annotations(long j10) {
    }

    public static final float getDp(int i10) {
        return Dp.m6839constructorimpl(i10);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(double d) {
    }

    public static final float getHeight(DpRect dpRect) {
        return Dp.m6839constructorimpl(dpRect.m6921getBottomD9Ej5fM() - dpRect.m6924getTopD9Ej5fM());
    }

    @Stable
    public static /* synthetic */ void getHeight$annotations(DpRect dpRect) {
    }

    public static final long getSize(DpRect dpRect) {
        return m6861DpSizeYgX7TsA(Dp.m6839constructorimpl(dpRect.m6923getRightD9Ej5fM() - dpRect.m6922getLeftD9Ej5fM()), Dp.m6839constructorimpl(dpRect.m6921getBottomD9Ej5fM() - dpRect.m6924getTopD9Ej5fM()));
    }

    @Stable
    public static /* synthetic */ void getSize$annotations(DpRect dpRect) {
    }

    public static final float getWidth(DpRect dpRect) {
        return Dp.m6839constructorimpl(dpRect.m6923getRightD9Ej5fM() - dpRect.m6922getLeftD9Ej5fM());
    }

    @Stable
    public static /* synthetic */ void getWidth$annotations(DpRect dpRect) {
    }

    /* JADX INFO: renamed from: isFinite-0680j_4, reason: not valid java name */
    public static final boolean m6867isFinite0680j_4(float f) {
        return (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040;
    }

    @Stable
    /* JADX INFO: renamed from: isFinite-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m6868isFinite0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isSpecified-0680j_4, reason: not valid java name */
    public static final boolean m6869isSpecified0680j_4(float f) {
        return !Float.isNaN(f);
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m6870isSpecified0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isSpecified-EaSLcWc, reason: not valid java name */
    public static final boolean m6871isSpecifiedEaSLcWc(long j10) {
        return j10 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats;
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m6872isSpecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m6873isSpecifiedjoFl9I(long j10) {
        return j10 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats;
    }

    @Stable
    /* JADX INFO: renamed from: isSpecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m6874isSpecifiedjoFl9I$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-0680j_4, reason: not valid java name */
    public static final boolean m6875isUnspecified0680j_4(float f) {
        return Float.isNaN(f);
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m6876isUnspecified0680j_4$annotations(float f) {
    }

    /* JADX INFO: renamed from: isUnspecified-EaSLcWc, reason: not valid java name */
    public static final boolean m6877isUnspecifiedEaSLcWc(long j10) {
        return j10 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats;
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m6878isUnspecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m6879isUnspecifiedjoFl9I(long j10) {
        return j10 == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats;
    }

    @Stable
    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m6880isUnspecifiedjoFl9I$annotations(long j10) {
    }

    @Stable
    /* JADX INFO: renamed from: lerp-IDex15A, reason: not valid java name */
    public static final long m6881lerpIDex15A(long j10, long j11, float f) {
        float fM6882lerpMdfbLM = m6882lerpMdfbLM(DpSize.m6937getWidthD9Ej5fM(j10), DpSize.m6937getWidthD9Ej5fM(j11), f);
        float fM6882lerpMdfbLM2 = m6882lerpMdfbLM(DpSize.m6935getHeightD9Ej5fM(j10), DpSize.m6935getHeightD9Ej5fM(j11), f);
        return DpSize.m6928constructorimpl((((long) Float.floatToRawIntBits(fM6882lerpMdfbLM)) << 32) | (((long) Float.floatToRawIntBits(fM6882lerpMdfbLM2)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-Md-fbLM, reason: not valid java name */
    public static final float m6882lerpMdfbLM(float f, float f8, float f10) {
        return Dp.m6839constructorimpl(MathHelpersKt.lerp(f, f8, f10));
    }

    @Stable
    /* JADX INFO: renamed from: lerp-xhh869w, reason: not valid java name */
    public static final long m6883lerpxhh869w(long j10, long j11, float f) {
        float fLerp = MathHelpersKt.lerp(DpOffset.m6900getXD9Ej5fM(j10), DpOffset.m6900getXD9Ej5fM(j11), f);
        float fLerp2 = MathHelpersKt.lerp(DpOffset.m6902getYD9Ej5fM(j10), DpOffset.m6902getYD9Ej5fM(j11), f);
        return DpOffset.m6895constructorimpl((((long) Float.floatToRawIntBits(fLerp)) << 32) | (((long) Float.floatToRawIntBits(fLerp2)) & 4294967295L));
    }

    @Stable
    /* JADX INFO: renamed from: max-YgX7TsA, reason: not valid java name */
    public static final float m6884maxYgX7TsA(float f, float f8) {
        return Dp.m6839constructorimpl(Math.max(f, f8));
    }

    @Stable
    /* JADX INFO: renamed from: min-YgX7TsA, reason: not valid java name */
    public static final float m6885minYgX7TsA(float f, float f8) {
        return Dp.m6839constructorimpl(Math.min(f, f8));
    }

    /* JADX INFO: renamed from: takeOrElse-D5KLDUw, reason: not valid java name */
    public static final float m6886takeOrElseD5KLDUw(float f, a aVar) {
        return !Float.isNaN(f) ? f : ((Dp) aVar.invoke()).m6853unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-gVKV90s, reason: not valid java name */
    public static final long m6887takeOrElsegVKV90s(long j10, a aVar) {
        return j10 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? j10 : ((DpOffset) aVar.invoke()).m6908unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-itqla9I, reason: not valid java name */
    public static final long m6888takeOrElseitqla9I(long j10, a aVar) {
        return j10 != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? j10 : ((DpSize) aVar.invoke()).m6945unboximpl();
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m6890times3ABfNKs(float f, float f8) {
        return Dp.m6839constructorimpl(f * f8);
    }

    @Stable
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m6893times6HolHcs(int i10, long j10) {
        return DpSize.m6943timesGh9hcWk(j10, i10);
    }

    public static final float getDp(double d) {
        return Dp.m6839constructorimpl((float) d);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(float f) {
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m6889times3ABfNKs(double d, float f) {
        return Dp.m6839constructorimpl(((float) d) * f);
    }

    @Stable
    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m6892times6HolHcs(float f, long j10) {
        return DpSize.m6942timesGh9hcWk(j10, f);
    }

    public static final float getDp(float f) {
        return Dp.m6839constructorimpl(f);
    }

    @Stable
    public static /* synthetic */ void getDp$annotations(int i10) {
    }

    @Stable
    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m6891times3ABfNKs(int i10, float f) {
        return Dp.m6839constructorimpl(i10 * f);
    }
}
