package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p7 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.p f3434j;
    public final g8.p k;
    public final k8.d l;
    public final int m;

    public p7(g8.p pVar, g8.p pVar2, k8.d dVar, int i10) {
        this.f3434j = pVar;
        this.k = pVar2;
        this.l = dVar;
        this.m = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        n7 n7Var = new n7(rVar, this.m, this.f3434j, this.k, this.l);
        rVar.onSubscribe(n7Var);
        o7[] o7VarArr = (o7[]) n7Var.f3411s;
        n7Var.m.subscribe(o7VarArr[0]);
        n7Var.n.subscribe(o7VarArr[1]);
    }
}
