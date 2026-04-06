package l0;

import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2491a;
    public final ExecutorService b;
    public final HashMap c;
    public final ReferenceQueue d;
    public u e;

    public d(boolean z10) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new b());
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.f2491a = z10;
        this.b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new com.bumptech.glide.n(this, 4));
    }

    public final synchronized void a(j0.g gVar, c0 c0Var) {
        c cVar = (c) this.c.put(gVar, new c(gVar, c0Var, this.d, this.f2491a));
        if (cVar != null) {
            cVar.c = null;
            cVar.clear();
        }
    }

    public final void b(c cVar) {
        i0 i0Var;
        synchronized (this) {
            this.c.remove(cVar.f2489a);
            if (cVar.b && (i0Var = cVar.c) != null) {
                this.e.e(cVar.f2489a, new c0(i0Var, true, false, cVar.f2489a, this.e));
            }
        }
    }
}
