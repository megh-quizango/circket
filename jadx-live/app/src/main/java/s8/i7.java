package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i7 extends a {
    public final g8.p k;
    public final boolean l;

    public i7(g8.p pVar, g8.p pVar2, boolean z10) {
        super(pVar);
        this.k = pVar2;
        this.l = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        z8.e eVar = new z8.e(rVar);
        boolean z10 = this.l;
        g8.p pVar2 = this.k;
        if (z10) {
            pVar.subscribe(new f7(eVar, pVar2));
        } else {
            pVar.subscribe(new g7(eVar, pVar2));
        }
    }
}
