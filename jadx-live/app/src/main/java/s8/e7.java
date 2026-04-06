package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e7 extends a {
    public final long k;
    public final TimeUnit l;
    public final g8.v m;
    public final boolean n;

    public e7(g8.p pVar, long j10, TimeUnit timeUnit, g8.v vVar, boolean z10) {
        super(pVar);
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
        this.n = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        z8.e eVar = new z8.e(rVar);
        if (this.n) {
            pVar.subscribe(new b7(eVar, this.k, this.l, this.m));
        } else {
            pVar.subscribe(new c7(eVar, this.k, this.l, this.m));
        }
    }
}
