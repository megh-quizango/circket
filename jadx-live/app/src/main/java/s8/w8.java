package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w8 extends a {
    public final long k;
    public final TimeUnit l;
    public final g8.v m;
    public final boolean n;

    public w8(g8.l<Object> lVar, long j10, TimeUnit timeUnit, g8.v vVar, boolean z10) {
        super(lVar);
        this.k = j10;
        this.l = timeUnit;
        this.m = vVar;
        this.n = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new v8(rVar, this.k, this.l, this.m.b(), this.n));
    }
}
