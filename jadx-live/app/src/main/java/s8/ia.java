package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ia extends a {
    public final k8.c k;
    public final g8.p l;

    public ia(g8.p pVar, k8.c cVar, g8.p pVar2) {
        super(pVar);
        this.k = cVar;
        this.l = pVar2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        z8.e eVar = new z8.e(rVar);
        ha haVar = new ha(eVar, this.k);
        eVar.onSubscribe(haVar);
        this.l.subscribe(new u1(haVar, 2));
        ((g8.p) this.f3248j).subscribe(haVar);
    }
}
