package v8;

import g8.v;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import s8.d5;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class l extends v.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ScheduledExecutorService f3902j;
    public volatile boolean k;

    public l(ThreadFactory threadFactory) {
        boolean z10 = q.f3905a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (q.f3905a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            q.d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f3902j = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.k ? l8.d.f2561j : d(runnable, j10, timeUnit, null);
    }

    @Override // g8.v.a
    public final void b(d5 d5Var) {
        a(d5Var, 0L, null);
    }

    public final p d(Runnable runnable, long j10, TimeUnit timeUnit, l8.b bVar) {
        p pVar = new p(runnable, bVar);
        if (bVar != null && !bVar.a(pVar)) {
            return pVar;
        }
        ScheduledExecutorService scheduledExecutorService = this.f3902j;
        try {
            pVar.a(j10 <= 0 ? scheduledExecutorService.submit((Callable) pVar) : scheduledExecutorService.schedule((Callable) pVar, j10, timeUnit));
            return pVar;
        } catch (RejectedExecutionException e) {
            if (bVar != null) {
                bVar.b(pVar);
            }
            com.bumptech.glide.d.d0(e);
            return pVar;
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.f3902j.shutdownNow();
    }
}
