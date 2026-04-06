package androidx.compose.material.ripple;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RippleAnimationKt {
    private static final float BoundedRippleExtraRadius = Dp.m6839constructorimpl(10);
    private static final int FadeInDuration = 75;
    private static final int FadeOutDuration = 150;
    private static final int RadiusDuration = 225;

    /* JADX INFO: renamed from: getRippleEndRadius-cSwnlzA, reason: not valid java name */
    public static final float m1475getRippleEndRadiuscSwnlzA(Density density, boolean z10, long j10) {
        float fM3886getDistanceimpl = Offset.m3886getDistanceimpl(OffsetKt.Offset(Size.m3957getWidthimpl(j10), Size.m3954getHeightimpl(j10))) / 2.0f;
        return z10 ? density.mo374toPx0680j_4(BoundedRippleExtraRadius) + fM3886getDistanceimpl : fM3886getDistanceimpl;
    }

    /* JADX INFO: renamed from: getRippleStartRadius-uvyYCjk, reason: not valid java name */
    public static final float m1476getRippleStartRadiusuvyYCjk(long j10) {
        return Math.max(Size.m3957getWidthimpl(j10), Size.m3954getHeightimpl(j10)) * 0.3f;
    }
}
