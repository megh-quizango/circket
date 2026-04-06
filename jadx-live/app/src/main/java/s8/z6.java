package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z6 extends a {
    public final k8.o k;
    public final long l;

    public z6(g8.l<Object> lVar, long j10, k8.o oVar) {
        super(lVar);
        this.k = oVar;
        this.l = j10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        l8.g gVar = new l8.g();
        rVar.onSubscribe(gVar);
        new y6(rVar, this.l, this.k, gVar, (g8.p) this.f3248j).a();
    }
}
