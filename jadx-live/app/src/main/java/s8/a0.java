package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends a {
    public final Callable k;
    public final g8.p l;
    public final k8.n m;

    public a0(g8.p pVar, g8.p pVar2, k8.n nVar, Callable<Collection<Object>> callable) {
        super(pVar);
        this.l = pVar2;
        this.m = nVar;
        this.k = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        y yVar = new y(rVar, this.l, this.m, this.k);
        rVar.onSubscribe(yVar);
        ((g8.p) this.f3248j).subscribe(yVar);
    }
}
