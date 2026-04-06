package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.StartOffset;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicMarqueeKt {
    /* JADX INFO: renamed from: MarqueeSpacing-0680j_4, reason: not valid java name */
    public static final MarqueeSpacing m236MarqueeSpacing0680j_4(float f) {
        return new a(f, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MarqueeSpacing_0680j_4$lambda$1(float f, Density density, int i10, int i11) {
        return density.mo368roundToPx0680j_4(f);
    }

    @Stable
    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw, reason: not valid java name */
    public static final Modifier m238basicMarquee1Mj1MLw(Modifier modifier, int i10, int i11, int i12, int i13, MarqueeSpacing marqueeSpacing, float f) {
        return modifier.then(new MarqueeModifierElement(i10, i11, i12, i13, marqueeSpacing, f, null));
    }

    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw$default, reason: not valid java name */
    public static /* synthetic */ Modifier m239basicMarquee1Mj1MLw$default(Modifier modifier, int i10, int i11, int i12, int i13, MarqueeSpacing marqueeSpacing, float f, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = MarqueeDefaults.INSTANCE.getIterations();
        }
        if ((i14 & 2) != 0) {
            i11 = MarqueeAnimationMode.Companion.m314getImmediatelyZbEOnfQ();
        }
        if ((i14 & 4) != 0) {
            i12 = MarqueeDefaults.INSTANCE.getRepeatDelayMillis();
        }
        if ((i14 & 8) != 0) {
            i13 = MarqueeAnimationMode.m310equalsimpl0(i11, MarqueeAnimationMode.Companion.m314getImmediatelyZbEOnfQ()) ? i12 : 0;
        }
        if ((i14 & 16) != 0) {
            marqueeSpacing = MarqueeDefaults.INSTANCE.getSpacing();
        }
        if ((i14 & 32) != 0) {
            f = MarqueeDefaults.INSTANCE.m316getVelocityD9Ej5fM();
        }
        return m238basicMarquee1Mj1MLw(modifier, i10, i11, i12, i13, marqueeSpacing, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createMarqueeAnimationSpec-Z4HSEVQ, reason: not valid java name */
    public static final AnimationSpec<Float> m240createMarqueeAnimationSpecZ4HSEVQ(int i10, float f, int i11, int i12, float f8, Density density) {
        TweenSpec<Float> tweenSpecVelocityBasedTween = velocityBasedTween(Math.abs(density.mo374toPx0680j_4(f8)), f, i12);
        long jM168constructorimpl$default = StartOffset.m168constructorimpl$default((-i12) + i11, 0, 2, null);
        return i10 == Integer.MAX_VALUE ? AnimationSpecKt.m132infiniteRepeatable9IiC70o$default(tweenSpecVelocityBasedTween, null, jM168constructorimpl$default, 2, null) : AnimationSpecKt.m134repeatable91I0pcU$default(i10, tweenSpecVelocityBasedTween, null, jM168constructorimpl$default, 4, null);
    }

    private static final TweenSpec<Float> velocityBasedTween(float f, float f8, int i10) {
        return AnimationSpecKt.tween((int) Math.ceil(f8 / (f / 1000.0f)), i10, EasingKt.getLinearEasing());
    }
}
