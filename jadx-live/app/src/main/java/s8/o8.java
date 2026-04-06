package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o8 extends a {
    public final long k;
    public final long l;
    public final TimeUnit m;
    public final g8.v n;
    public final int o;
    public final boolean p;

    public o8(g8.p pVar, long j10, long j11, TimeUnit timeUnit, g8.v vVar, int i10, boolean z10) {
        super(pVar);
        this.k = j10;
        this.l = j11;
        this.m = timeUnit;
        this.n = vVar;
        this.o = i10;
        this.p = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new n8(rVar, this.k, this.l, this.m, this.n, this.o, this.p));
    }
}
