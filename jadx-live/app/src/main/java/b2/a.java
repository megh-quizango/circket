package b2;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.behavior.HideViewOnScrollBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f834a;
    public final /* synthetic */ View b;
    public final /* synthetic */ CoordinatorLayout.Behavior c;

    public /* synthetic */ a(CoordinatorLayout.Behavior behavior, View view, int i10) {
        this.f834a = i10;
        this.c = behavior;
        this.b = view;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        int i10 = this.f834a;
        View view = this.b;
        CoordinatorLayout.Behavior behavior = this.c;
        switch (i10) {
            case 0:
                HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior = (HideBottomViewOnScrollBehavior) behavior;
                int i11 = HideBottomViewOnScrollBehavior.f1106v;
                if (z10 && hideBottomViewOnScrollBehavior.f1112s == 1) {
                    hideBottomViewOnScrollBehavior.e(view);
                    break;
                }
                break;
            default:
                HideViewOnScrollBehavior hideViewOnScrollBehavior = (HideViewOnScrollBehavior) behavior;
                if (hideViewOnScrollBehavior.m && z10 && hideViewOnScrollBehavior.f1122t == 1) {
                    hideViewOnScrollBehavior.f(view);
                    break;
                }
                break;
        }
    }
}
