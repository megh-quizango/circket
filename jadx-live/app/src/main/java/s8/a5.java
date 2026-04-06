package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a5 extends a {
    public final g8.j k;

    public a5(g8.l<Object> lVar, g8.j jVar) {
        super(lVar);
        this.k = jVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        z4 z4Var = new z4(rVar, 0);
        rVar.onSubscribe(z4Var);
        ((g8.p) this.f3248j).subscribe(z4Var);
        ((g8.h) this.k).b((r8.a) z4Var.f3580s);
    }
}
