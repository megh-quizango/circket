package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s9 extends a {
    public final long k;
    public final long l;
    public final int m;

    public s9(g8.p pVar, long j10, long j11, int i10) {
        super(pVar);
        this.k = j10;
        this.l = j11;
        this.m = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        long j10 = this.l;
        long j11 = this.k;
        if (j11 == j10) {
            pVar.subscribe(new q9(rVar, j11, this.m));
            return;
        }
        pVar.subscribe(new r9(rVar, this.k, this.l, this.m));
    }
}
