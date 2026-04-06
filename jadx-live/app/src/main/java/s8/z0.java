package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends a {
    public final k8.n k;
    public final x8.f l;
    public final int m;
    public final int n;

    public z0(g8.p pVar, k8.n nVar, x8.f fVar, int i10, int i11) {
        super(pVar);
        this.k = nVar;
        this.l = fVar;
        this.m = i10;
        this.n = i11;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new y0(this.m, this.n, rVar, this.k, this.l));
    }
}
