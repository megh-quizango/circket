package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends a {
    public final long k;

    public b6(g8.l<Object> lVar, long j10) {
        super(lVar);
        this.k = j10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        l8.g gVar = new l8.g();
        rVar.onSubscribe(gVar);
        long j10 = this.k;
        new a6(rVar, j10 != Long.MAX_VALUE ? j10 - 1 : Long.MAX_VALUE, gVar, (g8.p) this.f3248j).a();
    }
}
