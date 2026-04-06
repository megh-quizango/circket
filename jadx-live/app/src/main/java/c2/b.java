package c2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f955a;
    public final /* synthetic */ BottomAppBar b;

    public /* synthetic */ b(BottomAppBar bottomAppBar, int i10) {
        this.f955a = i10;
        this.b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i10 = this.f955a;
        BottomAppBar bottomAppBar = this.b;
        switch (i10) {
            case 1:
                int i11 = BottomAppBar.G;
                bottomAppBar.l = null;
                break;
            case 2:
                int i12 = BottomAppBar.G;
                bottomAppBar.f1136y = false;
                bottomAppBar.m = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i10 = this.f955a;
        BottomAppBar bottomAppBar = this.b;
        switch (i10) {
            case 0:
                if (!bottomAppBar.f1136y) {
                    bottomAppBar.j(bottomAppBar.n, bottomAppBar.f1137z);
                }
                break;
            case 1:
                int i11 = BottomAppBar.G;
                break;
            case 2:
                int i12 = BottomAppBar.G;
                break;
            default:
                bottomAppBar.E.onAnimationStart(animator);
                View viewF = bottomAppBar.f();
                FloatingActionButton floatingActionButton = viewF instanceof FloatingActionButton ? (FloatingActionButton) viewF : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
        }
    }
}
