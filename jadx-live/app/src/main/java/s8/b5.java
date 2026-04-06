package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends a {
    public final g8.y k;

    public b5(g8.l<Object> lVar, g8.y yVar) {
        super(lVar);
        this.k = yVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        z4 z4Var = new z4(rVar, 1);
        rVar.onSubscribe(z4Var);
        ((g8.p) this.f3248j).subscribe(z4Var);
        ((g8.w) this.k).b((r8.a) z4Var.f3580s);
    }
}
