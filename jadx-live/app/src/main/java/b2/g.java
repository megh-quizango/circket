package b2;

import android.view.View;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f840j;
    public final boolean k;
    public final /* synthetic */ SwipeDismissBehavior l;

    public g(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z10) {
        this.l = swipeDismissBehavior;
        this.f840j = view;
        this.k = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SwipeDismissBehavior swipeDismissBehavior = this.l;
        ViewDragHelper viewDragHelper = swipeDismissBehavior.f1125j;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            this.f840j.postOnAnimation(this);
        } else if (this.k) {
            swipeDismissBehavior.getClass();
        }
    }
}
