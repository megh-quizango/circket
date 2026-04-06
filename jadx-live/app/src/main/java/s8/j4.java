package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j4 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.v f3361j;
    public final long k;
    public final long l;
    public final TimeUnit m;

    public j4(long j10, long j11, TimeUnit timeUnit, g8.v vVar) {
        this.k = j10;
        this.l = j11;
        this.m = timeUnit;
        this.f3361j = vVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        i4 i4Var = new i4(rVar);
        rVar.onSubscribe(i4Var);
        g8.v vVar = this.f3361j;
        if (!(vVar instanceof v8.w)) {
            l8.c.e(i4Var, vVar.e(i4Var, this.k, this.l, this.m));
        } else {
            v8.v vVar2 = new v8.v();
            l8.c.e(i4Var, vVar2);
            vVar2.c(i4Var, this.k, this.l, this.m);
        }
    }
}
