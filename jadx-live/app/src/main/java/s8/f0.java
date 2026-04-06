package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends a {
    public final g8.p k;
    public final Callable l;

    public f0(g8.p pVar, g8.p pVar2, Callable<Collection<Object>> callable) {
        super(pVar);
        this.k = pVar2;
        this.l = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new c0(new z8.e(rVar), this.l, this.k));
    }
}
