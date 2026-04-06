package androidx.core.transition;

import android.transition.Transition;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    final /* synthetic */ c $onCancel;
    final /* synthetic */ c $onEnd;
    final /* synthetic */ c $onPause;
    final /* synthetic */ c $onResume;
    final /* synthetic */ c $onStart;

    public TransitionKt$addListener$listener$1(c cVar, c cVar2, c cVar3, c cVar4, c cVar5) {
        this.$onEnd = cVar;
        this.$onResume = cVar2;
        this.$onPause = cVar3;
        this.$onCancel = cVar4;
        this.$onStart = cVar5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        this.$onStart.invoke(transition);
    }
}
