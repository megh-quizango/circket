package v8;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends AtomicReference implements i8.b {
    public static final FutureTask l;
    public static final FutureTask m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f3894j;
    public Thread k;

    static {
        m8.c cVar = m8.i.b;
        l = new FutureTask(cVar, null);
        m = new FutureTask(cVar, null);
    }

    public a(Runnable runnable) {
        this.f3894j = runnable;
    }

    public final void a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == l) {
                return;
            }
            if (future2 == m) {
                future.cancel(this.k != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // i8.b
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == l || future == (futureTask = m) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.k != Thread.currentThread());
    }
}
