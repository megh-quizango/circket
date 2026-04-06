package u3;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends p3.k0 implements ScheduledFuture, f0, Future {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0 f3775j;
    public final ScheduledFuture k;

    public i0(f0 f0Var, ScheduledFuture<?> scheduledFuture) {
        f0Var.getClass();
        this.f3775j = f0Var;
        this.k = scheduledFuture;
    }

    public final boolean a(boolean z10) {
        return this.f3775j.cancel(z10);
    }

    @Override // u3.f0
    public final void addListener(Runnable runnable, Executor executor) {
        this.f3775j.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean zA = a(z10);
        if (zA) {
            this.k.cancel(z10);
        }
        return zA;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.k.compareTo(delayed);
    }

    @Override // p3.k0
    public final Object delegate() {
        return this.f3775j;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f3775j.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.k.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3775j.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3775j.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f3775j.get(j10, timeUnit);
    }
}
