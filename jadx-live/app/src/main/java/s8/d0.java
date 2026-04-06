package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends a {
    public final Callable k;
    public final Callable l;

    public d0(g8.p pVar, Callable<? extends g8.p> callable, Callable<Collection<Object>> callable2) {
        super(pVar);
        this.k = callable;
        this.l = callable2;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new c0(new z8.e(rVar), this.l, this.k));
    }
}
