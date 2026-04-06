package r8;

import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3108j;
    public final k8.n k;
    public final boolean l;

    public l(g8.l<Object> lVar, k8.n nVar, boolean z10) {
        this.f3108j = lVar;
        this.k = nVar;
        this.l = z10;
    }

    @Override // g8.l
    public final void subscribeActual(r rVar) {
        g8.l lVar = this.f3108j;
        k8.n nVar = this.k;
        if (p9.a.N(lVar, nVar, rVar)) {
            return;
        }
        lVar.subscribe(new k(rVar, nVar, this.l));
    }
}
