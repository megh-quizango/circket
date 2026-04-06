package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends a {
    public final k8.n k;
    public final boolean l;

    public g5(g8.p pVar, k8.n nVar, boolean z10) {
        super(pVar);
        this.k = nVar;
        this.l = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        f5 f5Var = new f5(rVar, this.k, this.l);
        rVar.onSubscribe(f5Var.m);
        ((g8.p) this.f3248j).subscribe(f5Var);
    }
}
