package u2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f3764a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k c;

    public j(k kVar, boolean z10, int i10) {
        this.c = kVar;
        this.f3764a = z10;
        this.b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        k kVar = this.c;
        kVar.b.setTranslationX(0.0f);
        kVar.d(this.b, 0.0f, this.f3764a);
    }
}
