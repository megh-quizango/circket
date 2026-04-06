package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g6 extends a {
    public final k8.n k;

    public g6(g8.p pVar, k8.n nVar) {
        super(pVar);
        this.k = nVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        c9.c cVar = new c9.c(new c9.b());
        try {
            Object objApply = this.k.apply(cVar);
            m8.i.b(objApply, "The handler returned a null ObservableSource");
            g8.p pVar = (g8.p) objApply;
            f6 f6Var = new f6(rVar, cVar, (g8.p) this.f3248j, 0);
            rVar.onSubscribe(f6Var);
            pVar.subscribe((e6) f6Var.f3309r);
            f6Var.a();
        } catch (Throwable th) {
            ea.f0.b0(th);
            l8.d.c(th, rVar);
        }
    }
}
