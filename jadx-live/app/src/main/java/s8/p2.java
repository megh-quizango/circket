package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends g8.h implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3429a;
    public final long b;

    public p2(g8.p pVar, long j10) {
        this.f3429a = pVar;
        this.b = j10;
    }

    @Override // n8.a
    public final g8.l a() {
        return new n2(this.f3429a, this.b, null, false);
    }

    @Override // g8.h
    public final void c(g8.i iVar) {
        this.f3429a.subscribe(new o2(iVar, this.b));
    }
}
