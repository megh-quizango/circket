package z2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.search.SearchBar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4082a;
    public final /* synthetic */ k b;

    public /* synthetic */ j(k kVar, int i10) {
        this.f4082a = i10;
        this.b = kVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4082a) {
            case 0:
                k kVar = this.b;
                if (!kVar.f4083a.h()) {
                    kVar.f4083a.j();
                }
                kVar.f4083a.setTransitionState(h.m);
                break;
            case 1:
                k kVar2 = this.b;
                kVar2.c.setVisibility(8);
                if (!kVar2.f4083a.h()) {
                    kVar2.f4083a.f();
                }
                kVar2.f4083a.setTransitionState(h.k);
                break;
            case 2:
                k kVar3 = this.b;
                if (!kVar3.f4083a.h()) {
                    kVar3.f4083a.j();
                }
                kVar3.f4083a.setTransitionState(h.m);
                break;
            default:
                k kVar4 = this.b;
                kVar4.c.setVisibility(8);
                if (!kVar4.f4083a.h()) {
                    kVar4.f4083a.f();
                }
                kVar4.f4083a.setTransitionState(h.k);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f4082a) {
            case 0:
                k kVar = this.b;
                kVar.c.setVisibility(0);
                SearchBar searchBar = kVar.p;
                searchBar.f1302r.getClass();
                View centerView = searchBar.getCenterView();
                if (centerView != null) {
                    centerView.setAlpha(0.0f);
                }
                break;
            case 1:
                this.b.f4083a.setTransitionState(h.f4080j);
                break;
            case 2:
                k kVar2 = this.b;
                kVar2.c.setVisibility(0);
                kVar2.f4083a.setTransitionState(h.l);
                break;
            default:
                this.b.f4083a.setTransitionState(h.f4080j);
                break;
        }
    }
}
