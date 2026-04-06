package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends a {
    public final k8.n k;

    public l1(g8.p pVar, k8.n nVar) {
        super(pVar);
        this.k = nVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new k1(new z8.e(rVar), this.k));
    }
}
