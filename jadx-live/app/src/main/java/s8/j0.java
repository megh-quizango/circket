package s8;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Collection f3358j;
    public final /* synthetic */ k0 k;

    public j0(k0 k0Var, Collection collection) {
        this.k = k0Var;
        this.f3358j = collection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.k) {
            this.k.f3372u.remove(this.f3358j);
        }
        k0 k0Var = this.k;
        k0Var.p0(this.f3358j, k0Var.f3371t);
    }
}
