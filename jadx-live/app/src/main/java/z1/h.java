package z1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class h extends CoordinatorLayout.Behavior {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f4071j;
    public int k;

    public h() {
        this.k = 0;
    }

    public final int e() {
        i iVar = this.f4071j;
        if (iVar != null) {
            return iVar.d;
        }
        return 0;
    }

    public int f() {
        return e();
    }

    public void g(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.onLayoutChild(view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        g(coordinatorLayout, view, i10);
        if (this.f4071j == null) {
            this.f4071j = new i(view);
        }
        i iVar = this.f4071j;
        View view2 = iVar.f4072a;
        iVar.b = view2.getTop();
        iVar.c = view2.getLeft();
        this.f4071j.a();
        int i11 = this.k;
        if (i11 == 0) {
            return true;
        }
        this.f4071j.b(i11);
        this.k = 0;
        return true;
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = 0;
    }
}
