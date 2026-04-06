package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3417a;
    public final k8.o b;

    public o(g8.p pVar, k8.o oVar) {
        this.f3417a = pVar;
        this.b = oVar;
    }

    @Override // n8.a
    public final g8.l a() {
        return new m(this.f3417a, this.b);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        this.f3417a.subscribe(new n(xVar, this.b, 0));
    }
}
