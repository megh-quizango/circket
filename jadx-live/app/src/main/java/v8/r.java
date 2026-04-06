package v8;

import g8.v;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends v.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ScheduledExecutorService f3906j;
    public final i8.a k = new i8.a();
    public volatile boolean l;

    public r(ScheduledExecutorService scheduledExecutorService) {
        this.f3906j = scheduledExecutorService;
    }

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        l8.d dVar = l8.d.f2561j;
        if (this.l) {
            return dVar;
        }
        p pVar = new p(runnable, this.k);
        this.k.a(pVar);
        try {
            pVar.a(j10 <= 0 ? this.f3906j.submit((Callable) pVar) : this.f3906j.schedule((Callable) pVar, j10, timeUnit));
            return pVar;
        } catch (RejectedExecutionException e) {
            dispose();
            com.bumptech.glide.d.d0(e);
            return dVar;
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.k.dispose();
    }
}
