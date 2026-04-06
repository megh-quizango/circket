package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends g8.b implements n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3262a;
    public final k8.n b;
    public final boolean c;

    public c3(g8.p pVar, k8.n nVar, boolean z10) {
        this.f3262a = pVar;
        this.b = nVar;
        this.c = z10;
    }

    @Override // n8.a
    public final g8.l a() {
        return new a3(this.f3262a, this.b, this.c);
    }

    @Override // g8.b
    public final void c(g8.c cVar) {
        this.f3262a.subscribe(new b3(cVar, this.b, this.c));
    }
}
