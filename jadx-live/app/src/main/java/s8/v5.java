package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v5 extends g8.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3502a;
    public final Object b;
    public final k8.c c;

    public v5(g8.p pVar, Object obj, k8.c cVar) {
        this.f3502a = pVar;
        this.b = obj;
        this.c = cVar;
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        this.f3502a.subscribe(new q4(xVar, this.c, this.b));
    }
}
