package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x2 extends a {
    public final k8.n k;
    public final boolean l;
    public final int m;
    public final int n;

    public x2(g8.p pVar, k8.n nVar, boolean z10, int i10, int i11) {
        super(pVar);
        this.k = nVar;
        this.l = z10;
        this.m = i10;
        this.n = i11;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        if (p9.a.Q(pVar, rVar, this.k)) {
            return;
        }
        pVar.subscribe(new w2(this.m, this.n, rVar, this.k, this.l));
    }
}
