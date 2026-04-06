package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends a {
    public final k8.f k;
    public final k8.a l;

    public l2(g8.l<Object> lVar, k8.f fVar, k8.a aVar) {
        super(lVar);
        this.k = fVar;
        this.l = aVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new o8.j(rVar, this.k, this.l));
    }
}
