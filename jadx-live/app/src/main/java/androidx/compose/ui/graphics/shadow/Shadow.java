package androidx.compose.ui.graphics.shadow;

import a5.a;
import androidx.annotation.FloatRange;
import androidx.compose.foundation.b;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Shadow {
    private final float alpha;
    private final int blendMode;
    private final Brush brush;
    private final long color;
    private final long offset;
    private final float radius;
    private final float spread;

    public /* synthetic */ Shadow(float f, long j10, float f8, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, int i10, k kVar) {
        this(f, j10, f8, j11, f10, i10);
    }

    public final Shadow copyWithoutOffset$ui_graphics_release() {
        return new Shadow(this.radius, this.spread, DpOffset.Companion.m6910getZeroRKDOV3M(), this.color, this.brush, this.alpha, this.blendMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) obj;
        return Dp.m6844equalsimpl0(this.radius, shadow.radius) && Dp.m6844equalsimpl0(this.spread, shadow.spread) && DpOffset.m6899equalsimpl0(this.offset, shadow.offset) && this.alpha == shadow.alpha && BlendMode.m4042equalsimpl0(this.blendMode, shadow.blendMode) && Color.m4133equalsimpl0(this.color, shadow.color) && s.b(this.brush, shadow.brush);
    }

    public final float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m4843getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m4844getColor0d7_KjU() {
        return this.color;
    }

    /* JADX INFO: renamed from: getOffset-RKDOV3M, reason: not valid java name */
    public final long m4845getOffsetRKDOV3M() {
        return this.offset;
    }

    /* JADX INFO: renamed from: getRadius-D9Ej5fM, reason: not valid java name */
    public final float m4846getRadiusD9Ej5fM() {
        return this.radius;
    }

    /* JADX INFO: renamed from: getSpread-D9Ej5fM, reason: not valid java name */
    public final float m4847getSpreadD9Ej5fM() {
        return this.spread;
    }

    public int hashCode() {
        int iE = b.e(this.color, (BlendMode.m4043hashCodeimpl(this.blendMode) + a.b(this.alpha, (DpOffset.m6904hashCodeimpl(this.offset) + b.b(this.spread, Dp.m6845hashCodeimpl(this.radius) * 31, 31)) * 31, 31)) * 31, 31);
        Brush brush = this.brush;
        return iE + (brush != null ? brush.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShadowParams(radius=");
        a.y(sb, ", spread=", this.radius);
        a.y(sb, ", offset=", this.spread);
        sb.append((Object) DpOffset.m6907toStringimpl(this.offset));
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", blendMode=");
        sb.append((Object) BlendMode.m4044toStringimpl(this.blendMode));
        sb.append(", color=");
        b.z(this.color, ", brush=", sb);
        sb.append(this.brush);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ Shadow(float f, Brush brush, float f8, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, int i10, k kVar) {
        this(f, brush, f8, j10, f10, i10);
    }

    private Shadow(float f, float f8, long j10, long j11, Brush brush, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, int i10) {
        this.radius = f;
        this.spread = f8;
        this.offset = j10;
        this.blendMode = i10;
        if (brush instanceof SolidColor) {
            this.color = ((SolidColor) brush).m4483getValue0d7_KjU();
            this.brush = null;
        } else {
            this.color = j11;
            this.brush = brush;
        }
        this.alpha = h.b(f10, 0.0f, 1.0f);
    }

    private Shadow(float f, Brush brush, float f8, long j10, float f10, int i10) {
        this(f, f8, j10, Color.Companion.m4158getBlack0d7_KjU(), brush, f10, i10);
    }

    public /* synthetic */ Shadow(float f, long j10, float f8, long j11, float f10, int i10, int i11, k kVar) {
        this(f, (i11 & 2) != 0 ? Color.Companion.m4158getBlack0d7_KjU() : j10, (i11 & 4) != 0 ? Dp.m6839constructorimpl(0) : f8, (i11 & 8) != 0 ? DpOffset.Companion.m6910getZeroRKDOV3M() : j11, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? DrawScope.Companion.m4702getDefaultBlendMode0nO6VwU() : i10, (k) null);
    }

    private Shadow(float f, long j10, float f8, long j11, float f10, int i10) {
        this(f, f8, j11, j10 == 16 ? Color.Companion.m4158getBlack0d7_KjU() : j10, (Brush) null, f10, i10);
    }

    public /* synthetic */ Shadow(float f, Brush brush, float f8, long j10, float f10, int i10, int i11, k kVar) {
        this(f, brush, (i11 & 4) != 0 ? Dp.m6839constructorimpl(0) : f8, (i11 & 8) != 0 ? DpOffset.Companion.m6910getZeroRKDOV3M() : j10, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? DrawScope.Companion.m4702getDefaultBlendMode0nO6VwU() : i10, (k) null);
    }
}
