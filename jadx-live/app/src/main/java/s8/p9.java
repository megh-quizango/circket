package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p9 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Callable f3436j;
    public final k8.n k;
    public final k8.f l;
    public final boolean m;

    public p9(Callable<Object> callable, k8.n nVar, k8.f fVar, boolean z10) {
        this.f3436j = callable;
        this.k = nVar;
        this.l = fVar;
        this.m = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        k8.f fVar = this.l;
        try {
            Object objCall = this.f3436j.call();
            try {
                Object objApply = this.k.apply(objCall);
                m8.i.b(objApply, "The sourceSupplier returned a null ObservableSource");
                ((g8.p) objApply).subscribe(new o9(rVar, objCall, fVar, this.m));
            } catch (Throwable th) {
                ea.f0.b0(th);
                try {
                    fVar.accept(objCall);
                    l8.d.c(th, rVar);
                } catch (Throwable th2) {
                    ea.f0.b0(th2);
                    l8.d.c(new j8.b(th, th2), rVar);
                }
            }
        } catch (Throwable th3) {
            ea.f0.b0(th3);
            l8.d.c(th3, rVar);
        }
    }
}
