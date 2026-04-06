package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h8 extends a {
    public final k8.n k;
    public final int l;
    public final boolean m;

    public h8(g8.p pVar, k8.n nVar, int i10, boolean z10) {
        super(pVar);
        this.k = nVar;
        this.l = i10;
        this.m = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        k8.n nVar = this.k;
        if (p9.a.Q(pVar, rVar, nVar)) {
            return;
        }
        pVar.subscribe(new g8(this.l, rVar, nVar, this.m));
    }
}
