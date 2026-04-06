package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u9 extends a {
    public final g8.p k;
    public final int l;

    public u9(g8.p pVar, g8.p pVar2, int i10) {
        super(pVar);
        this.k = pVar2;
        this.l = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        t9 t9Var = new t9(rVar, this.l);
        rVar.onSubscribe(t9Var);
        this.k.subscribe(t9Var.l);
        ((g8.p) this.f3248j).subscribe(t9Var);
    }
}
