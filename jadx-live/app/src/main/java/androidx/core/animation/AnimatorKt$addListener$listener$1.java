package androidx.core.animation;

import android.animation.Animator;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    final /* synthetic */ c $onCancel;
    final /* synthetic */ c $onEnd;
    final /* synthetic */ c $onRepeat;
    final /* synthetic */ c $onStart;

    public AnimatorKt$addListener$listener$1(c cVar, c cVar2, c cVar3, c cVar4) {
        this.$onRepeat = cVar;
        this.$onEnd = cVar2;
        this.$onCancel = cVar3;
        this.$onStart = cVar4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.$onStart.invoke(animator);
    }
}
