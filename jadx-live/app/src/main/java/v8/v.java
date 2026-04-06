package v8;

import g8.v;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import s8.d5;
import u3.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends v.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PriorityBlockingQueue f3909j = new PriorityBlockingQueue();
    public final AtomicInteger k = new AtomicInteger();
    public final AtomicInteger l = new AtomicInteger();
    public volatile boolean m;

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j10) + g8.v.a(TimeUnit.MILLISECONDS);
        return d(new t(runnable, this, millis), millis);
    }

    @Override // g8.v.a
    public final void b(d5 d5Var) {
        d(d5Var, g8.v.a(TimeUnit.MILLISECONDS));
    }

    public final i8.b d(Runnable runnable, long j10) {
        l8.d dVar = l8.d.f2561j;
        if (!this.m) {
            u uVar = new u(runnable, Long.valueOf(j10), this.l.incrementAndGet());
            this.f3909j.add(uVar);
            if (this.k.getAndIncrement() != 0) {
                return new i8.c(new z(5, this, uVar));
            }
            int iAddAndGet = 1;
            while (!this.m) {
                u uVar2 = (u) this.f3909j.poll();
                if (uVar2 == null) {
                    iAddAndGet = this.k.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                    }
                } else if (!uVar2.m) {
                    uVar2.f3908j.run();
                }
            }
            this.f3909j.clear();
            return dVar;
        }
        return dVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.m = true;
    }
}
