package b2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import g3.l;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f836a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f836a = i10;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f836a) {
            case 6:
                ((r2.c) this.b).d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f836a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.b).f1114u = null;
                break;
            case 1:
                ((HideViewOnScrollBehavior) this.b).f1123u = null;
                break;
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.b;
                sideSheetBehavior.f(5);
                WeakReference weakReference = sideSheetBehavior.f1333y;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) sideSheetBehavior.f1333y.get()).requestLayout();
                    break;
                }
                break;
            case 3:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.b;
                bottomSheetBehavior.r(5);
                WeakReference weakReference2 = bottomSheetBehavior.f1148f0;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) bottomSheetBehavior.f1148f0.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                l lVar = (l) this.b;
                lVar.p();
                lVar.f2134r.start();
                break;
            case 5:
                ((ExpandableTransformationBehavior) this.b).k = null;
                break;
            case 6:
                ((r2.c) this.b).e();
                break;
            case 7:
                u2.g gVar = (u2.g) this.b;
                gVar.b.setTranslationY(0.0f);
                gVar.c(0.0f);
                break;
            default:
                View view = (View) this.b;
                if (view != null) {
                    view.setVisibility(0);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f836a) {
            case 6:
                ((r2.c) this.b).f(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
