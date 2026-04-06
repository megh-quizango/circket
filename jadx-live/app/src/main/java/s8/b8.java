package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b8 extends a {
    public final g8.p k;

    public b8(g8.p pVar, g8.p pVar2) {
        super(pVar);
        this.k = pVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        z8.e eVar = new z8.e(rVar);
        l8.a aVar = new l8.a(2);
        eVar.onSubscribe(aVar);
        a8 a8Var = new a8(eVar, aVar);
        this.k.subscribe(new z7(aVar, a8Var, eVar));
        ((g8.p) this.f3248j).subscribe(a8Var);
    }
}
