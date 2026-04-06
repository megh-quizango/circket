package s8;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends a {
    public final int k;
    public final int l;
    public final Callable m;

    public w(g8.p pVar, int i10, int i11, Callable<Collection<Object>> callable) {
        super(pVar);
        this.k = i10;
        this.l = i11;
        this.m = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        g8.p pVar = (g8.p) this.f3248j;
        Callable callable = this.m;
        int i10 = this.l;
        int i11 = this.k;
        if (i10 != i11) {
            pVar.subscribe(new v(rVar, i11, i10, callable));
            return;
        }
        u uVar = new u(rVar, i11, callable);
        if (uVar.a()) {
            pVar.subscribe(uVar);
        }
    }
}
