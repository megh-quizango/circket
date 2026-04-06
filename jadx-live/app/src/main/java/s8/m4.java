package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m4 extends a {
    public final g8.p k;
    public final k8.n l;
    public final k8.n m;
    public final k8.c n;

    public m4(g8.p pVar, g8.p pVar2, k8.n nVar, k8.n nVar2, k8.c cVar) {
        super(pVar);
        this.k = pVar2;
        this.l = nVar;
        this.m = nVar2;
        this.n = cVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        w3 w3Var = new w3(rVar, this.l, this.m, this.n, 1);
        rVar.onSubscribe(w3Var);
        z3 z3Var = new z3(w3Var, true);
        i8.a aVar = w3Var.m;
        aVar.a(z3Var);
        z3 z3Var2 = new z3(w3Var, false);
        aVar.a(z3Var2);
        ((g8.p) this.f3248j).subscribe(z3Var);
        this.k.subscribe(z3Var2);
    }
}
