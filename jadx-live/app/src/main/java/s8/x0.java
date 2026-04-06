package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends a {
    public final k8.n k;
    public final int l;
    public final x8.f m;

    public x0(g8.p pVar, k8.n nVar, int i10, x8.f fVar) {
        super(pVar);
        this.k = nVar;
        this.m = fVar;
        this.l = Math.max(8, i10);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        k8.n nVar = this.k;
        if (p9.a.Q(pVar, rVar, nVar)) {
            return;
        }
        x8.f fVar = x8.f.f3990j;
        int i10 = this.l;
        x8.f fVar2 = this.m;
        if (fVar2 == fVar) {
            pVar.subscribe(new w0(new z8.e(rVar), nVar, i10));
        } else {
            pVar.subscribe(new v0(i10, rVar, nVar, fVar2 == x8.f.l));
        }
    }
}
