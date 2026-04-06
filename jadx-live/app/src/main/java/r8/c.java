package r8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends g8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.l f3091a;
    public final k8.n b;
    public final x8.f c;
    public final int d;

    public c(g8.l<Object> lVar, k8.n nVar, x8.f fVar, int i10) {
        this.f3091a = lVar;
        this.b = nVar;
        this.c = fVar;
        this.d = i10;
    }

    @Override // g8.b
    public final void c(g8.c cVar) {
        g8.l lVar = this.f3091a;
        k8.n nVar = this.b;
        if (p9.a.M(lVar, nVar, cVar)) {
            return;
        }
        lVar.subscribe(new b(cVar, nVar, this.c, this.d));
    }
}
