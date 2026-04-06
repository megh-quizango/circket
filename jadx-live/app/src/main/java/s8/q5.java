package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q5 extends a {
    public final k8.n k;

    public q5(g8.p pVar, k8.n nVar) {
        super(pVar);
        this.k = nVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        c9.b bVar = new c9.b();
        try {
            Object objApply = this.k.apply(bVar);
            m8.i.b(objApply, "The selector returned a null ObservableSource");
            g8.p pVar = (g8.p) objApply;
            p5 p5Var = new p5(rVar, 0);
            pVar.subscribe(p5Var);
            ((g8.p) this.f3248j).subscribe(new p8.b(bVar, p5Var, 1));
        } catch (Throwable th) {
            ea.f0.b0(th);
            l8.d.c(th, rVar);
        }
    }
}
