package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import i9.e;
import j9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class TargetApproachAnimation implements ApproachAnimation<Float, AnimationVector1D> {
    private final AnimationSpec<Float> animationSpec;

    public TargetApproachAnimation(AnimationSpec<Float> animationSpec) {
        this.animationSpec = animationSpec;
    }

    @Override // androidx.compose.foundation.gestures.snapping.ApproachAnimation
    public /* bridge */ /* synthetic */ Object approachAnimation(ScrollScope scrollScope, Float f, Float f8, c cVar, e eVar) {
        return approachAnimation(scrollScope, f.floatValue(), f8.floatValue(), cVar, (e<? super AnimationResult<Float, AnimationVector1D>>) eVar);
    }

    public Object approachAnimation(ScrollScope scrollScope, float f, float f8, c cVar, e<? super AnimationResult<Float, AnimationVector1D>> eVar) {
        Object objAnimateWithTarget = SnapFlingBehaviorKt.animateWithTarget(scrollScope, Math.signum(f8) * Math.abs(f), f, AnimationStateKt.AnimationState$default(0.0f, f8, 0L, 0L, false, 28, null), this.animationSpec, cVar, eVar);
        return objAnimateWithTarget == a.f2417j ? objAnimateWithTarget : (AnimationResult) objAnimateWithTarget;
    }
}
