package ea;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends z0 implements k0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f1928j;

    public a1(Executor executor) {
        this.f1928j = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f1928j;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        try {
            this.f1928j.execute(runnable);
        } catch (RejectedExecutionException e) {
            f0.k(jVar, f0.a("The task was rejected", e));
            la.d dVar = p0.f1961a;
            la.c.f2573j.dispatch(jVar, runnable);
        }
    }

    @Override // ea.k0
    public final void e(long j10, k kVar) {
        Executor executor = this.f1928j;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            z1 z1Var = new z1(this, kVar);
            i9.j jVar = kVar.n;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(z1Var, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                f0.k(jVar, f0.a("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            kVar.w(new f(scheduledFutureSchedule));
        } else {
            g0.f1942q.e(j10, kVar);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a1) && ((a1) obj).f1928j == this.f1928j;
    }

    @Override // ea.k0
    public final r0 f(long j10, g2 g2Var, i9.j jVar) {
        Executor executor = this.f1928j;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(g2Var, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                f0.k(jVar, f0.a("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new q0(scheduledFutureSchedule) : g0.f1942q.f(j10, g2Var, jVar);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f1928j);
    }

    @Override // ea.y
    public final String toString() {
        return this.f1928j.toString();
    }
}
