package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c9 extends a {
    public final g8.p k;
    public final k8.n l;
    public final g8.p m;

    public c9(g8.l<Object> lVar, g8.p pVar, k8.n nVar, g8.p pVar2) {
        super(lVar);
        this.k = pVar;
        this.l = nVar;
        this.m = pVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        g8.p pVar2 = this.k;
        k8.n nVar = this.l;
        g8.p pVar3 = this.m;
        if (pVar3 == null) {
            a9 a9Var = new a9(rVar, nVar);
            rVar.onSubscribe(a9Var);
            if (pVar2 != null) {
                z zVar = new z(0L, a9Var);
                l8.g gVar = a9Var.l;
                gVar.getClass();
                if (l8.c.c(gVar, zVar)) {
                    pVar2.subscribe(zVar);
                }
            }
            pVar.subscribe(a9Var);
            return;
        }
        z8 z8Var = new z8(pVar3, rVar, nVar);
        rVar.onSubscribe(z8Var);
        if (pVar2 != null) {
            z zVar2 = new z(0L, z8Var);
            l8.g gVar2 = z8Var.l;
            gVar2.getClass();
            if (l8.c.c(gVar2, zVar2)) {
                pVar2.subscribe(zVar2);
            }
        }
        pVar.subscribe(z8Var);
    }
}
