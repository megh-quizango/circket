package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e5 extends a {
    public final g8.v k;
    public final boolean l;
    public final int m;

    public e5(g8.p pVar, g8.v vVar, boolean z10, int i10) {
        super(pVar);
        this.k = vVar;
        this.l = z10;
        this.m = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        g8.v vVar = this.k;
        if (vVar instanceof v8.w) {
            pVar.subscribe(rVar);
        } else {
            pVar.subscribe(new d5(rVar, vVar.b(), this.l, this.m));
        }
    }
}
