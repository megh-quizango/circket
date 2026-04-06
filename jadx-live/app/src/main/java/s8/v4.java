package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v4 extends a {
    public final k8.n k;
    public final k8.n l;
    public final Callable m;

    public v4(g8.p pVar, k8.n nVar, k8.n nVar2, Callable<? extends g8.p> callable) {
        super(pVar);
        this.k = nVar;
        this.l = nVar2;
        this.m = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new u4(rVar, this.k, this.l, this.m));
    }
}
