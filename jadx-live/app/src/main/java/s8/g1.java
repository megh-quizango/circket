package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3328a;

    public g1(g8.p pVar) {
        this.f3328a = pVar;
    }

    @Override // n8.a
    public final g8.l a() {
        return new f1(this.f3328a);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        this.f3328a.subscribe(new e1(xVar, 2));
    }
}
