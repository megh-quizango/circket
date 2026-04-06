package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends g8.w implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3451a;
    public final long b;
    public final Object c;

    public r2(g8.p pVar, long j10, Object obj) {
        this.f3451a = pVar;
        this.b = j10;
        this.c = obj;
    }

    @Override // n8.a
    public final g8.l a() {
        return new n2(this.f3451a, this.b, this.c, true);
    }

    @Override // g8.w
    public final void c(g8.x xVar) {
        this.f3451a.subscribe(new q2(xVar, this.b, this.c));
    }
}
