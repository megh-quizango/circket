package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y9 extends a {
    public final g8.p k;
    public final k8.n l;
    public final int m;

    public y9(g8.p pVar, g8.p pVar2, k8.n nVar, int i10) {
        super(pVar);
        this.k = pVar2;
        this.l = nVar;
        this.m = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new w9(new z8.e(rVar), this.k, this.l, this.m));
    }
}
