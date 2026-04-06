package z1;

import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CoordinatorLayout f4068j;
    public final View k;
    public final /* synthetic */ f l;

    public e(f fVar, CoordinatorLayout coordinatorLayout, View view) {
        this.l = fVar;
        this.f4068j = coordinatorLayout;
        this.k = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        OverScroller overScroller;
        View view = this.k;
        if (view == null || (overScroller = (fVar = this.l).m) == null) {
            return;
        }
        boolean zComputeScrollOffset = overScroller.computeScrollOffset();
        CoordinatorLayout coordinatorLayout = this.f4068j;
        if (!zComputeScrollOffset) {
            fVar.k(coordinatorLayout, view);
        } else {
            fVar.m(coordinatorLayout, view, fVar.m.getCurrY());
            view.postOnAnimation(this);
        }
    }
}
