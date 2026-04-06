package androidx.compose.ui.geometry;

import androidx.compose.ui.util.MathHelpersKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RoundRectKt {
    public static final RoundRect RoundRect(Rect rect, float f, float f8) {
        return RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f, f8);
    }

    /* JADX INFO: renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final RoundRect m3940RoundRectZAM2FJo(Rect rect, long j10, long j11, long j12, long j13) {
        return new RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), j10, j11, j12, j13, null);
    }

    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m3942RoundRectgG7oq9Y(float f, float f8, float f10, float f11, long j10) {
        return RoundRect(f, f8, f10, f11, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    /* JADX INFO: renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final RoundRect m3943RoundRectsniSvfs(Rect rect, long j10) {
        return RoundRect(rect, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static final Rect getBoundingRect(RoundRect roundRect) {
        return new Rect(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
    }

    public static final long getCenter(RoundRect roundRect) {
        float width = (roundRect.getWidth() / 2.0f) + roundRect.getLeft();
        float height = (roundRect.getHeight() / 2.0f) + roundRect.getTop();
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(width)) << 32) | (((long) Float.floatToRawIntBits(height)) & 4294967295L));
    }

    public static final float getMaxDimension(RoundRect roundRect) {
        return Math.max(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final float getMinDimension(RoundRect roundRect) {
        return Math.min(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final Rect getSafeInnerRect(RoundRect roundRect) {
        float fMax = Math.max(Float.intBitsToFloat((int) (roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() >> 32)));
        float fMax2 = Math.max(Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() & 4294967295L)), Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() & 4294967295L)));
        return new Rect((fMax * 0.29289323f) + roundRect.getLeft(), (fMax2 * 0.29289323f) + roundRect.getTop(), roundRect.getRight() - (Math.max(Float.intBitsToFloat((int) (roundRect.m3939getTopRightCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() >> 32))) * 0.29289323f), roundRect.getBottom() - (Math.max(Float.intBitsToFloat((int) (roundRect.m3937getBottomRightCornerRadiuskKHJgLs() & 4294967295L)), Float.intBitsToFloat((int) (roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() & 4294967295L))) * 0.29289323f));
    }

    public static final boolean isCircle(RoundRect roundRect) {
        return roundRect.getWidth() == roundRect.getHeight() && isEllipse(roundRect);
    }

    public static final boolean isEllipse(RoundRect roundRect) {
        return roundRect.m3938getTopLeftCornerRadiuskKHJgLs() == roundRect.m3939getTopRightCornerRadiuskKHJgLs() && roundRect.m3939getTopRightCornerRadiuskKHJgLs() == roundRect.m3937getBottomRightCornerRadiuskKHJgLs() && roundRect.m3937getBottomRightCornerRadiuskKHJgLs() == roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() && ((double) roundRect.getWidth()) <= ((double) Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() >> 32))) * 2.0d && ((double) roundRect.getHeight()) <= ((double) Float.intBitsToFloat((int) (roundRect.m3938getTopLeftCornerRadiuskKHJgLs() & 4294967295L))) * 2.0d;
    }

    public static final boolean isEmpty(RoundRect roundRect) {
        return roundRect.getLeft() >= roundRect.getRight() || roundRect.getTop() >= roundRect.getBottom();
    }

    public static final boolean isFinite(RoundRect roundRect) {
        return (Float.floatToRawIntBits(roundRect.getLeft()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getTop()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getRight()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getBottom()) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final boolean isRect(RoundRect roundRect) {
        long jM3938getTopLeftCornerRadiuskKHJgLs = roundRect.m3938getTopLeftCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM3938getTopLeftCornerRadiuskKHJgLs) & (jM3938getTopLeftCornerRadiuskKHJgLs - InlineClassHelperKt.Uint64Low32) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM3939getTopRightCornerRadiuskKHJgLs = roundRect.m3939getTopRightCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM3939getTopRightCornerRadiuskKHJgLs) & (jM3939getTopRightCornerRadiuskKHJgLs - InlineClassHelperKt.Uint64Low32) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM3936getBottomLeftCornerRadiuskKHJgLs = roundRect.m3936getBottomLeftCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM3936getBottomLeftCornerRadiuskKHJgLs) & (jM3936getBottomLeftCornerRadiuskKHJgLs - InlineClassHelperKt.Uint64Low32) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM3937getBottomRightCornerRadiuskKHJgLs = roundRect.m3937getBottomRightCornerRadiuskKHJgLs() & 9223372034707292159L;
        return (((~jM3937getBottomRightCornerRadiuskKHJgLs) & (jM3937getBottomRightCornerRadiuskKHJgLs - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) != 0;
    }

    public static final boolean isSimple(RoundRect roundRect) {
        long jM3938getTopLeftCornerRadiuskKHJgLs = roundRect.m3938getTopLeftCornerRadiuskKHJgLs();
        return (jM3938getTopLeftCornerRadiuskKHJgLs >>> 32) == (jM3938getTopLeftCornerRadiuskKHJgLs & 4294967295L) && roundRect.m3938getTopLeftCornerRadiuskKHJgLs() == roundRect.m3939getTopRightCornerRadiuskKHJgLs() && roundRect.m3938getTopLeftCornerRadiuskKHJgLs() == roundRect.m3937getBottomRightCornerRadiuskKHJgLs() && roundRect.m3938getTopLeftCornerRadiuskKHJgLs() == roundRect.m3936getBottomLeftCornerRadiuskKHJgLs();
    }

    public static final RoundRect lerp(RoundRect roundRect, RoundRect roundRect2, float f) {
        return new RoundRect(MathHelpersKt.lerp(roundRect.getLeft(), roundRect2.getLeft(), f), MathHelpersKt.lerp(roundRect.getTop(), roundRect2.getTop(), f), MathHelpersKt.lerp(roundRect.getRight(), roundRect2.getRight(), f), MathHelpersKt.lerp(roundRect.getBottom(), roundRect2.getBottom(), f), CornerRadiusKt.m3861lerp3Ry4LBc(roundRect.m3938getTopLeftCornerRadiuskKHJgLs(), roundRect2.m3938getTopLeftCornerRadiuskKHJgLs(), f), CornerRadiusKt.m3861lerp3Ry4LBc(roundRect.m3939getTopRightCornerRadiuskKHJgLs(), roundRect2.m3939getTopRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m3861lerp3Ry4LBc(roundRect.m3937getBottomRightCornerRadiuskKHJgLs(), roundRect2.m3937getBottomRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m3861lerp3Ry4LBc(roundRect.m3936getBottomLeftCornerRadiuskKHJgLs(), roundRect2.m3936getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }

    /* JADX INFO: renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final RoundRect m3944translateUv8p0NA(RoundRect roundRect, long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (4294967295L & j10);
        return new RoundRect(roundRect.getLeft() + Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) + roundRect.getTop(), roundRect.getRight() + Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) + roundRect.getBottom(), roundRect.m3938getTopLeftCornerRadiuskKHJgLs(), roundRect.m3939getTopRightCornerRadiuskKHJgLs(), roundRect.m3937getBottomRightCornerRadiuskKHJgLs(), roundRect.m3936getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    public static final RoundRect RoundRect(float f, float f8, float f10, float f11, float f12, float f13) {
        long jM3842constructorimpl = CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L));
        return new RoundRect(f, f8, f10, f11, jM3842constructorimpl, jM3842constructorimpl, jM3842constructorimpl, jM3842constructorimpl, null);
    }
}
