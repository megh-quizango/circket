package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends a {
    public a2(g8.p pVar) {
        super(pVar);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        z1 z1Var = new z1();
        z1Var.k = rVar;
        pVar.subscribe(z1Var);
    }
}
