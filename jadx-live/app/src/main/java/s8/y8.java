package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y8 extends a {
    public final g8.v k;
    public final TimeUnit l;

    public y8(g8.p pVar, TimeUnit timeUnit, g8.v vVar) {
        super(pVar);
        this.k = vVar;
        this.l = timeUnit;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new x8(rVar, this.l, this.k));
    }
}
