package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h9 extends a {
    public final long k;
    public final TimeUnit l;
    public final g8.v m;
    public final g8.p n;

    public h9(g8.l<Object> lVar, long j10, TimeUnit timeUnit, g8.v vVar, g8.p pVar) {
        super(lVar);
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
        this.n = pVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        g8.p pVar2 = this.n;
        g8.v vVar = this.m;
        if (pVar2 == null) {
            e9 e9Var = new e9(rVar, this.k, this.l, vVar.b());
            rVar.onSubscribe(e9Var);
            i8.b bVarA = e9Var.m.a(new g9(0L, e9Var), e9Var.k, e9Var.l);
            l8.g gVar = e9Var.n;
            gVar.getClass();
            l8.c.c(gVar, bVarA);
            pVar.subscribe(e9Var);
            return;
        }
        d9 d9Var = new d9(rVar, this.k, this.l, vVar.b(), this.n);
        rVar.onSubscribe(d9Var);
        i8.b bVarA2 = d9Var.m.a(new g9(0L, d9Var), d9Var.k, d9Var.l);
        l8.g gVar2 = d9Var.n;
        gVar2.getClass();
        l8.c.c(gVar2, bVarA2);
        pVar.subscribe(d9Var);
    }
}
