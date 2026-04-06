package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends a {
    public final g8.d k;

    public b1(g8.l<Object> lVar, g8.d dVar) {
        super(lVar);
        this.k = dVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new a1(rVar, this.k, 0));
    }
}
