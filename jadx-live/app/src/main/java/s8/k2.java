package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k2 extends a {
    public final k8.f k;
    public final k8.f l;
    public final k8.a m;
    public final k8.a n;

    public k2(g8.p pVar, k8.f fVar, k8.f fVar2, k8.a aVar, k8.a aVar2) {
        super(pVar);
        this.k = fVar;
        this.l = fVar2;
        this.m = aVar;
        this.n = aVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new j2(rVar, this.k, this.l, this.m, this.n));
    }
}
