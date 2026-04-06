package r2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3056a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p c;
    public final /* synthetic */ q d;

    public l(q qVar, boolean z10, com.google.android.material.floatingactionbutton.a aVar) {
        this.d = qVar;
        this.b = z10;
        this.c = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f3056a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q qVar = this.d;
        qVar.f3062r = 0;
        qVar.m = null;
        if (this.f3056a) {
            return;
        }
        FloatingActionButton floatingActionButton = qVar.f3066v;
        boolean z10 = this.b;
        floatingActionButton.a(z10 ? 8 : 4, z10);
        p pVar = this.c;
        if (pVar != null) {
            com.google.android.material.floatingactionbutton.a aVar = (com.google.android.material.floatingactionbutton.a) pVar;
            aVar.f1284a.a(aVar.b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        q qVar = this.d;
        qVar.f3066v.a(0, this.b);
        qVar.f3062r = 1;
        qVar.m = animator;
        this.f3056a = false;
    }
}
