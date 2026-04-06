package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x6 extends a {
    public final k8.d k;

    public x6(g8.l<Object> lVar, k8.d dVar) {
        super(lVar);
        this.k = dVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        l8.g gVar = new l8.g();
        rVar.onSubscribe(gVar);
        new w6(rVar, this.k, gVar, (g8.p) this.f3248j).a();
    }
}
