package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y4 extends a {
    public final g8.d k;

    public y4(g8.l<Object> lVar, g8.d dVar) {
        super(lVar);
        this.k = dVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        x4 x4Var = new x4(rVar);
        rVar.onSubscribe(x4Var);
        ((g8.p) this.f3248j).subscribe(x4Var);
        ((g8.b) this.k).b(x4Var.l);
    }
}
