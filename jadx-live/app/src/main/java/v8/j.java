package v8;

import g8.v;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends g8.v {
    public static final m d;
    public static final m e;
    public static final i h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f3900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f3901j;
    public final AtomicReference c;
    public static final TimeUnit g = TimeUnit.SECONDS;
    public static final long f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static {
        i iVar = new i(new m("RxCachedThreadSchedulerShutdown"));
        h = iVar;
        iVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        m mVar = new m("RxCachedThreadScheduler", iMax);
        d = mVar;
        e = new m("RxCachedWorkerPoolEvictor", iMax);
        f3900i = Boolean.getBoolean("rx2.io-scheduled-release");
        g gVar = new g(0L, null, mVar);
        f3901j = gVar;
        gVar.l.dispose();
        ScheduledFuture scheduledFuture = gVar.n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = gVar.m;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public j() {
        this(d);
    }

    @Override // g8.v
    public final v.a b() {
        return new h((g) this.c.get());
    }

    public j(ThreadFactory threadFactory) {
        g gVar = f3901j;
        AtomicReference atomicReference = new AtomicReference(gVar);
        this.c = atomicReference;
        g gVar2 = new g(f, g, threadFactory);
        while (!atomicReference.compareAndSet(gVar, gVar2)) {
            if (atomicReference.get() != gVar) {
                gVar2.l.dispose();
                ScheduledFuture scheduledFuture = gVar2.n;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = gVar2.m;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }
}
