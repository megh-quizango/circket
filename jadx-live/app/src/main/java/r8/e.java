package r8;

import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.l f3098j;
    public final k8.n k;
    public final x8.f l;
    public final int m;

    public e(g8.l<Object> lVar, k8.n nVar, x8.f fVar, int i10) {
        this.f3098j = lVar;
        this.k = nVar;
        this.l = fVar;
        this.m = i10;
    }

    @Override // g8.l
    public final void subscribeActual(r rVar) {
        g8.l lVar = this.f3098j;
        k8.n nVar = this.k;
        if (p9.a.N(lVar, nVar, rVar)) {
            return;
        }
        lVar.subscribe(new d(this.m, 0, rVar, nVar, this.l));
    }
}
