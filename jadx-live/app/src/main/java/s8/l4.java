package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l4 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.v f3385j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final TimeUnit o;

    public l4(long j10, long j11, long j12, long j13, TimeUnit timeUnit, g8.v vVar) {
        this.m = j12;
        this.n = j13;
        this.o = timeUnit;
        this.f3385j = vVar;
        this.k = j10;
        this.l = j11;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        k4 k4Var = new k4(rVar, this.k, this.l);
        rVar.onSubscribe(k4Var);
        g8.v vVar = this.f3385j;
        if (!(vVar instanceof v8.w)) {
            l8.c.e(k4Var, vVar.e(k4Var, this.m, this.n, this.o));
        } else {
            v8.v vVar2 = new v8.v();
            l8.c.e(k4Var, vVar2);
            vVar2.c(k4Var, this.m, this.n, this.o);
        }
    }
}
