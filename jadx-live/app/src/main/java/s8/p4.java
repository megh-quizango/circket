package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p4 extends g8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g8.p f3431a;

    public p4(g8.p pVar) {
        this.f3431a = pVar;
    }

    @Override // g8.h
    public final void c(g8.i iVar) {
        this.f3431a.subscribe(new o4(iVar, 0));
    }
}
