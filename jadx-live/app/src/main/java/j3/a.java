package j3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f2407j;
    public final /* synthetic */ int k;
    public final /* synthetic */ q2.a l;
    public final /* synthetic */ ExpandableBehavior m;

    public a(ExpandableBehavior expandableBehavior, View view, int i10, q2.a aVar) {
        this.m = expandableBehavior;
        this.f2407j = view;
        this.k = i10;
        this.l = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f2407j;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.m;
        if (expandableBehavior.f1466j == this.k) {
            Object obj = this.l;
            expandableBehavior.e((View) obj, view, ((FloatingActionButton) obj).f1281x.b, false);
        }
        return false;
    }
}
