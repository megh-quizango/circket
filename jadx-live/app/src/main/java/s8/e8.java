package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e8 extends a {
    public final g8.p k;

    public e8(g8.p pVar, g8.p pVar2) {
        super(pVar);
        this.k = pVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        v1 v1Var = new v1(rVar, this.k);
        rVar.onSubscribe(v1Var.l);
        ((g8.p) this.f3248j).subscribe(v1Var);
    }
}
