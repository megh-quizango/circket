package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 extends a {
    public final k8.f k;

    public g2(g8.p pVar, k8.f fVar) {
        super(pVar);
        this.k = fVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new f2(rVar, this.k, 0));
    }
}
