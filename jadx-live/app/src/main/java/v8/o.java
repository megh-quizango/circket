package v8;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends a implements Callable {
    public o(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = a.l;
        this.k = Thread.currentThread();
        try {
            this.f3894j.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.k = null;
        }
    }
}
