package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x5 extends AtomicReference implements Runnable, k8.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z5 f3548j;
    public l8.g k;
    public long l;
    public boolean m;
    public boolean n;

    public x5(z5 z5Var) {
        this.f3548j = z5Var;
    }

    @Override // k8.f
    public final void accept(Object obj) {
        i8.b bVar = (i8.b) obj;
        l8.c.c(this, bVar);
        synchronized (this.f3548j) {
            try {
                if (this.n) {
                    ((l8.f) this.f3548j.f3581j).a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3548j.e(this);
    }
}
