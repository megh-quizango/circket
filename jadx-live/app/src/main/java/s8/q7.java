package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q7 extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3445a;
    public final g8.p b;
    public final k8.d c;
    public final int d;

    public q7(g8.p pVar, g8.p pVar2, k8.d dVar, int i10) {
        this.f3445a = pVar;
        this.b = pVar2;
        this.c = dVar;
        this.d = i10;
    }

    @Override // n8.a
    public final g8.l a() {
        return new p7(this.f3445a, this.b, this.c, this.d);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        n7 n7Var = new n7(xVar, this.d, this.f3445a, this.b, this.c);
        xVar.onSubscribe(n7Var);
        o7[] o7VarArr = (o7[]) n7Var.f3411s;
        n7Var.m.subscribe(o7VarArr[0]);
        n7Var.n.subscribe(o7VarArr[1]);
    }
}
