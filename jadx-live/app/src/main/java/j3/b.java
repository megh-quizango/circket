package j3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import r2.p;
import r2.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2408a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public b(boolean z10, View view, View view2) {
        this.b = z10;
        this.c = view;
        this.d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2408a) {
            case 0:
                View view = (View) this.d;
                if (!this.b) {
                    ((View) this.c).setVisibility(4);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            default:
                q qVar = (q) this.d;
                qVar.f3062r = 0;
                qVar.m = null;
                p pVar = (p) this.c;
                if (pVar != null) {
                    ((com.google.android.material.floatingactionbutton.a) pVar).f1284a.b();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2408a) {
            case 0:
                View view = (View) this.d;
                if (this.b) {
                    ((View) this.c).setVisibility(0);
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
                break;
            default:
                q qVar = (q) this.d;
                qVar.f3066v.a(0, this.b);
                qVar.f3062r = 2;
                qVar.m = animator;
                break;
        }
    }

    public b(q qVar, boolean z10, com.google.android.material.floatingactionbutton.a aVar) {
        this.d = qVar;
        this.b = z10;
        this.c = aVar;
    }
}
