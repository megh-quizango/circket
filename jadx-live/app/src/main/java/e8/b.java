package e8;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public abstract d8.b a(Object obj, Object obj2);

    public abstract Object b(Object obj);

    public abstract void c(Object obj, Object obj2, a aVar);

    public final void d(com.tbuonomo.viewpagerdotsindicator.a aVar, ViewGroup viewGroup) {
        Object objB = b(viewGroup);
        if (objB == null) {
            throw new IllegalStateException("Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator");
        }
        c(viewGroup, objB, new a(aVar));
        aVar.setPager(a(viewGroup, objB));
        aVar.d();
    }
}
