package v8;

import g8.v;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends v.a implements Runnable {
    public final g k;
    public final i l;
    public final AtomicBoolean m = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i8.a f3899j = new i8.a();

    public h(g gVar) {
        i iVar;
        i iVar2;
        this.k = gVar;
        if (gVar.l.k) {
            iVar2 = j.h;
        } else {
            while (true) {
                if (gVar.k.isEmpty()) {
                    iVar = new i(gVar.o);
                    gVar.l.a(iVar);
                    break;
                } else {
                    iVar = (i) gVar.k.poll();
                    if (iVar != null) {
                        break;
                    }
                }
            }
            iVar2 = iVar;
        }
        this.l = iVar2;
    }

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f3899j.k ? l8.d.f2561j : this.l.d(runnable, j10, timeUnit, this.f3899j);
    }

    @Override // i8.b
    public final void dispose() {
        if (this.m.compareAndSet(false, true)) {
            this.f3899j.dispose();
            if (j.f3900i) {
                this.l.d(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            g gVar = this.k;
            gVar.getClass();
            long jNanoTime = System.nanoTime() + gVar.f3898j;
            i iVar = this.l;
            iVar.l = jNanoTime;
            gVar.k.offer(iVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.k;
        gVar.getClass();
        long jNanoTime = System.nanoTime() + gVar.f3898j;
        i iVar = this.l;
        iVar.l = jNanoTime;
        gVar.k.offer(iVar);
    }
}
