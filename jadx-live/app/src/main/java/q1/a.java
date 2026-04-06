package q1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ViewBinding {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2915j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        switch (this.f2915j) {
            case 1:
                return (ConstraintLayout) this.k;
            case 2:
                return (CardView) this.k;
            default:
                return (LinearLayout) this.k;
        }
    }

    public /* synthetic */ a(ViewGroup viewGroup, View view, View view2, View view3, int i10) {
        this.f2915j = i10;
        this.k = viewGroup;
        this.l = view;
        this.m = view2;
        this.n = view3;
    }
}
