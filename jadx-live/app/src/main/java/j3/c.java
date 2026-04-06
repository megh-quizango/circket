package j3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import k2.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2409a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f2409a = i10;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2409a) {
            case 0:
                ((h) this.b).setCircularRevealOverlayDrawable(null);
                break;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) this.b;
                drawerLayout.closeDrawer((View) this.c, false);
                drawerLayout.setScrimColor(-1728053248);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2409a) {
            case 0:
                ((h) this.b).setCircularRevealOverlayDrawable((Drawable) this.c);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
