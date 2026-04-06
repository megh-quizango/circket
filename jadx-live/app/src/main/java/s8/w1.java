package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3515j;
    public final g8.p k;

    public w1(g8.p pVar, g8.p pVar2) {
        this.f3515j = pVar;
        this.k = pVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        l8.g gVar = new l8.g();
        rVar.onSubscribe(gVar);
        this.k.subscribe(new v1(this, gVar, rVar));
    }
}
