package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m6 extends y8.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y8.a f3394j;
    public final g8.l k;

    public m6(y8.a aVar, g8.l lVar) {
        this.f3394j = aVar;
        this.k = lVar;
    }

    @Override // y8.a
    public final void d(k8.f fVar) {
        this.f3394j.d(fVar);
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        this.k.subscribe(rVar);
    }
}
