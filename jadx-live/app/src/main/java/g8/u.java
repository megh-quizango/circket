package g8;

import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f2181j;
    public final l8.g k;
    public final long l;
    public long m;
    public long n;
    public long o;
    public final /* synthetic */ v.a p;

    public u(v.a aVar, long j10, Runnable runnable, long j11, l8.g gVar, long j12) {
        this.p = aVar;
        this.f2181j = runnable;
        this.k = gVar;
        this.l = j12;
        this.n = j11;
        this.o = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10;
        this.f2181j.run();
        l8.g gVar = this.k;
        if (l8.c.b((i8.b) gVar.get())) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        v.a aVar = this.p;
        aVar.getClass();
        long jA = v.a(timeUnit);
        long j11 = v.b;
        long j12 = jA + j11;
        long j13 = this.n;
        long j14 = this.l;
        if (j12 < j13 || jA >= j13 + j14 + j11) {
            j10 = jA + j14;
            long j15 = this.m + 1;
            this.m = j15;
            this.o = j10 - (j14 * j15);
        } else {
            long j16 = this.o;
            long j17 = this.m + 1;
            this.m = j17;
            j10 = (j17 * j14) + j16;
        }
        this.n = jA;
        l8.c.c(gVar, aVar.a(this, j10 - jA, timeUnit));
    }
}
