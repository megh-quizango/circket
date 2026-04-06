package y0;

import android.view.View;
import android.view.ViewTreeObserver;
import u3.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f4007j;
    public final /* synthetic */ f k;

    public e(f fVar, View view) {
        this.k = fVar;
        this.f4007j = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        f1.q.f().post(new z(6, this, this));
    }
}
