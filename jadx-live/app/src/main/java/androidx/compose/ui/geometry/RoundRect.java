package androidx.compose.ui.geometry;

import a5.a;
import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class RoundRect {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final RoundRect Zero = RoundRectKt.m3942RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, CornerRadius.Companion.m3860getZerokKHJgLs());
    private RoundRect _scaledRadiiRect;
    private final float bottom;
    private final long bottomLeftCornerRadius;
    private final long bottomRightCornerRadius;
    private final float left;
    private final float right;
    private final float top;
    private final long topLeftCornerRadius;
    private final long topRightCornerRadius;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public static /* synthetic */ void getZero$annotations() {
        }

        public final RoundRect getZero() {
            return RoundRect.Zero;
        }

        private Companion() {
        }
    }

    public /* synthetic */ RoundRect(float f, float f8, float f10, float f11, long j10, long j11, long j12, long j13, k kVar) {
        this(f, f8, f10, f11, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: copy-MDFrsts$default, reason: not valid java name */
    public static /* synthetic */ RoundRect m3929copyMDFrsts$default(RoundRect roundRect, float f, float f8, float f10, float f11, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = roundRect.left;
        }
        if ((i10 & 2) != 0) {
            f8 = roundRect.top;
        }
        if ((i10 & 4) != 0) {
            f10 = roundRect.right;
        }
        if ((i10 & 8) != 0) {
            f11 = roundRect.bottom;
        }
        if ((i10 & 16) != 0) {
            j10 = roundRect.topLeftCornerRadius;
        }
        if ((i10 & 32) != 0) {
            j11 = roundRect.topRightCornerRadius;
        }
        if ((i10 & 64) != 0) {
            j12 = roundRect.bottomRightCornerRadius;
        }
        if ((i10 & 128) != 0) {
            j13 = roundRect.bottomLeftCornerRadius;
        }
        long j14 = j13;
        long j15 = j12;
        long j16 = j11;
        long j17 = j10;
        return roundRect.m3935copyMDFrsts(f, f8, f10, f11, j17, j16, j15, j14);
    }

    public static final RoundRect getZero() {
        return Companion.getZero();
    }

    private final float minRadius(float f, float f8, float f10, float f11) {
        float f12 = f8 + f10;
        return (f12 <= f11 || f12 == 0.0f) ? f : Math.min(f, f11 / f12);
    }

    private final RoundRect scaledRadiiRect() {
        RoundRect roundRect = this._scaledRadiiRect;
        if (roundRect != null) {
            return roundRect;
        }
        float fMinRadius = minRadius(minRadius(minRadius(minRadius(1.0f, Float.intBitsToFloat((int) (this.bottomLeftCornerRadius & 4294967295L)), Float.intBitsToFloat((int) (this.topLeftCornerRadius & 4294967295L)), getHeight()), Float.intBitsToFloat((int) (this.topLeftCornerRadius >> 32)), Float.intBitsToFloat((int) (this.topRightCornerRadius >> 32)), getWidth()), Float.intBitsToFloat((int) (this.topRightCornerRadius & 4294967295L)), Float.intBitsToFloat((int) (this.bottomRightCornerRadius & 4294967295L)), getHeight()), Float.intBitsToFloat((int) (this.bottomRightCornerRadius >> 32)), Float.intBitsToFloat((int) (this.bottomLeftCornerRadius >> 32)), getWidth());
        float f = this.left * fMinRadius;
        float f8 = this.top * fMinRadius;
        float f10 = this.right * fMinRadius;
        float f11 = this.bottom * fMinRadius;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.topLeftCornerRadius >> 32)) * fMinRadius;
        long jM3842constructorimpl = CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.topLeftCornerRadius & 4294967295L)) * fMinRadius)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.topRightCornerRadius >> 32)) * fMinRadius;
        long jM3842constructorimpl2 = CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.topRightCornerRadius & 4294967295L)) * fMinRadius)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.bottomRightCornerRadius >> 32)) * fMinRadius;
        RoundRect roundRect2 = new RoundRect(f, f8, f10, f11, jM3842constructorimpl, jM3842constructorimpl2, CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.bottomRightCornerRadius & 4294967295L)) * fMinRadius)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32)), CornerRadius.m3842constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.bottomLeftCornerRadius >> 32)) * fMinRadius)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.bottomLeftCornerRadius & 4294967295L)) * fMinRadius)) & 4294967295L)), null);
        this._scaledRadiiRect = roundRect2;
        return roundRect2;
    }

    public final float component1() {
        return this.left;
    }

    public final float component2() {
        return this.top;
    }

    public final float component3() {
        return this.right;
    }

    public final float component4() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component5-kKHJgLs, reason: not valid java name */
    public final long m3930component5kKHJgLs() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: component6-kKHJgLs, reason: not valid java name */
    public final long m3931component6kKHJgLs() {
        return this.topRightCornerRadius;
    }

    /* JADX INFO: renamed from: component7-kKHJgLs, reason: not valid java name */
    public final long m3932component7kKHJgLs() {
        return this.bottomRightCornerRadius;
    }

    /* JADX INFO: renamed from: component8-kKHJgLs, reason: not valid java name */
    public final long m3933component8kKHJgLs() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m3934containsk4lQ0M(long r11) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.geometry.RoundRect.m3934containsk4lQ0M(long):boolean");
    }

    /* JADX INFO: renamed from: copy-MDFrsts, reason: not valid java name */
    public final RoundRect m3935copyMDFrsts(float f, float f8, float f10, float f11, long j10, long j11, long j12, long j13) {
        return new RoundRect(f, f8, f10, f11, j10, j11, j12, j13, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Float.compare(this.left, roundRect.left) == 0 && Float.compare(this.top, roundRect.top) == 0 && Float.compare(this.right, roundRect.right) == 0 && Float.compare(this.bottom, roundRect.bottom) == 0 && CornerRadius.m3847equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m3847equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m3847equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m3847equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getBottomLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3936getBottomLeftCornerRadiuskKHJgLs() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getBottomRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3937getBottomRightCornerRadiuskKHJgLs() {
        return this.bottomRightCornerRadius;
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: getTopLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3938getTopLeftCornerRadiuskKHJgLs() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getTopRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3939getTopRightCornerRadiuskKHJgLs() {
        return this.topRightCornerRadius;
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public int hashCode() {
        return CornerRadius.m3850hashCodeimpl(this.bottomLeftCornerRadius) + ((CornerRadius.m3850hashCodeimpl(this.bottomRightCornerRadius) + ((CornerRadius.m3850hashCodeimpl(this.topRightCornerRadius) + ((CornerRadius.m3850hashCodeimpl(this.topLeftCornerRadius) + a.b(this.bottom, a.b(this.right, a.b(this.top, Float.hashCode(this.left) * 31, 31), 31), 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        long j10 = this.topLeftCornerRadius;
        long j11 = this.topRightCornerRadius;
        long j12 = this.bottomRightCornerRadius;
        long j13 = this.bottomLeftCornerRadius;
        String str = GeometryUtilsKt.toStringAsFixed(this.left, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.top, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.right, 1) + ", " + GeometryUtilsKt.toStringAsFixed(this.bottom, 1);
        if (!CornerRadius.m3847equalsimpl0(j10, j11) || !CornerRadius.m3847equalsimpl0(j11, j12) || !CornerRadius.m3847equalsimpl0(j12, j13)) {
            StringBuilder sbU = a.u("RoundRect(rect=", str, ", topLeft=");
            sbU.append((Object) CornerRadius.m3856toStringimpl(j10));
            sbU.append(", topRight=");
            sbU.append((Object) CornerRadius.m3856toStringimpl(j11));
            sbU.append(", bottomRight=");
            sbU.append((Object) CornerRadius.m3856toStringimpl(j12));
            sbU.append(", bottomLeft=");
            sbU.append((Object) CornerRadius.m3856toStringimpl(j13));
            sbU.append(')');
            return sbU.toString();
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            StringBuilder sbU2 = a.u("RoundRect(rect=", str, ", radius=");
            sbU2.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i10), 1));
            sbU2.append(')');
            return sbU2.toString();
        }
        StringBuilder sbU3 = a.u("RoundRect(rect=", str, ", x=");
        sbU3.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i10), 1));
        sbU3.append(", y=");
        sbU3.append(GeometryUtilsKt.toStringAsFixed(Float.intBitsToFloat(i11), 1));
        sbU3.append(')');
        return sbU3.toString();
    }

    private RoundRect(float f, float f8, float f10, float f11, long j10, long j11, long j12, long j13) {
        this.left = f;
        this.top = f8;
        this.right = f10;
        this.bottom = f11;
        this.topLeftCornerRadius = j10;
        this.topRightCornerRadius = j11;
        this.bottomRightCornerRadius = j12;
        this.bottomLeftCornerRadius = j13;
    }

    public /* synthetic */ RoundRect(float f, float f8, float f10, float f11, long j10, long j11, long j12, long j13, int i10, k kVar) {
        this(f, f8, f10, f11, (i10 & 16) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j10, (i10 & 32) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j11, (i10 & 64) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j12, (i10 & 128) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j13, null);
    }
}
