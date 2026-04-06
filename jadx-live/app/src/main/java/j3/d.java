package j3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import k2.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2410a;
    public final /* synthetic */ h b;

    public /* synthetic */ d(h hVar, int i10) {
        this.f2410a = i10;
        this.b = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2410a) {
            case 0:
                h hVar = this.b;
                k2.g revealInfo = hVar.getRevealInfo();
                revealInfo.c = Float.MAX_VALUE;
                hVar.setRevealInfo(revealInfo);
                break;
            default:
                this.b.b();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2410a) {
            case 1:
                this.b.a();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
