package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n2 extends a {
    public final long k;
    public final Object l;
    public final boolean m;

    public n2(g8.p pVar, long j10, Object obj, boolean z10) {
        super(pVar);
        this.k = j10;
        this.l = obj;
        this.m = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new m2(rVar, this.k, this.l, this.m));
    }
}
