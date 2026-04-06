package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends g8.b implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3281a;

    public d4(g8.p pVar) {
        this.f3281a = pVar;
    }

    @Override // n8.a
    public final g8.l a() {
        return new c4(this.f3281a);
    }

    @Override // g8.b
    public final void c(g8.c cVar) {
        this.f3281a.subscribe(new z1(cVar, 4));
    }
}
