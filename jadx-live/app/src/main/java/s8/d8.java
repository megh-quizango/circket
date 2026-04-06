package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d8 extends a {
    public final g8.v k;

    public d8(g8.p pVar, g8.v vVar) {
        super(pVar);
        this.k = vVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        p5 p5Var = new p5(rVar, 1);
        rVar.onSubscribe(p5Var);
        l8.c.e(p5Var, this.k.c(new u3.z(3, this, p5Var)));
    }
}
