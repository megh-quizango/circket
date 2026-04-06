package v8;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Callable, i8.b {
    public static final FutureTask o = new FutureTask(m8.i.b, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f3897j;
    public final ExecutorService m;
    public Thread n;
    public final AtomicReference l = new AtomicReference();
    public final AtomicReference k = new AtomicReference();

    public f(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f3897j = runnable;
        this.m = scheduledExecutorService;
    }

    public final void a(Future future) {
        while (true) {
            AtomicReference atomicReference = this.l;
            Future future2 = (Future) atomicReference.get();
            if (future2 == o) {
                future.cancel(this.n != Thread.currentThread());
                return;
            }
            while (!atomicReference.compareAndSet(future2, future)) {
                if (atomicReference.get() != future2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.n = Thread.currentThread();
        try {
            this.f3897j.run();
            Future futureSubmit = this.m.submit(this);
            AtomicReference atomicReference = this.k;
            loop0: while (true) {
                Future future = (Future) atomicReference.get();
                if (future != o) {
                    while (!atomicReference.compareAndSet(future, futureSubmit)) {
                        if (atomicReference.get() != future) {
                            break;
                        }
                    }
                    break loop0;
                }
                futureSubmit.cancel(this.n != Thread.currentThread());
            }
            this.n = null;
        } catch (Throwable th) {
            this.n = null;
            com.bumptech.glide.d.d0(th);
        }
        return null;
    }

    @Override // i8.b
    public final void dispose() {
        AtomicReference atomicReference = this.l;
        FutureTask futureTask = o;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.n != Thread.currentThread());
        }
        Future future2 = (Future) this.k.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.n != Thread.currentThread());
    }
}
