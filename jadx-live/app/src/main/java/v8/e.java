package v8;

import g8.v;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends g8.v {
    public static final c d;
    public static final m e;
    public static final int f;
    public static final d g;
    public final AtomicReference c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f = iAvailableProcessors;
        d dVar = new d(new m("RxComputationShutdown"));
        g = dVar;
        dVar.dispose();
        m mVar = new m("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        e = mVar;
        c cVar = new c(0, mVar);
        d = cVar;
        for (d dVar2 : cVar.b) {
            dVar2.dispose();
        }
    }

    public e() {
        this(e);
    }

    @Override // g8.v
    public final v.a b() {
        return new b(((c) this.c.get()).a());
    }

    @Override // g8.v
    public final i8.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = ((c) this.c.get()).a().f3902j;
        m8.i.b(runnable, "run is null");
        o oVar = new o(runnable);
        try {
            oVar.a(j10 <= 0 ? scheduledExecutorService.submit(oVar) : scheduledExecutorService.schedule(oVar, j10, timeUnit));
            return oVar;
        } catch (RejectedExecutionException e10) {
            com.bumptech.glide.d.d0(e10);
            return l8.d.f2561j;
        }
    }

    @Override // g8.v
    public final i8.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        d dVarA = ((c) this.c.get()).a();
        ScheduledExecutorService scheduledExecutorService = dVarA.f3902j;
        if (j11 <= 0) {
            f fVar = new f(runnable, scheduledExecutorService);
            try {
                fVar.a(j10 <= 0 ? scheduledExecutorService.submit(fVar) : scheduledExecutorService.schedule(fVar, j10, timeUnit));
                return fVar;
            } catch (RejectedExecutionException e10) {
                com.bumptech.glide.d.d0(e10);
            }
        } else {
            n nVar = new n(runnable);
            try {
                nVar.a(dVarA.f3902j.scheduleAtFixedRate(nVar, j10, j11, timeUnit));
                return nVar;
            } catch (RejectedExecutionException e11) {
                com.bumptech.glide.d.d0(e11);
            }
        }
        return l8.d.f2561j;
    }

    public e(ThreadFactory threadFactory) {
        c cVar = d;
        AtomicReference atomicReference = new AtomicReference(cVar);
        this.c = atomicReference;
        c cVar2 = new c(f, threadFactory);
        while (!atomicReference.compareAndSet(cVar, cVar2)) {
            if (atomicReference.get() != cVar) {
                for (d dVar : cVar2.b) {
                    dVar.dispose();
                }
                return;
            }
        }
    }
}
