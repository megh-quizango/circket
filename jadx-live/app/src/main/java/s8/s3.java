package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s3 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Callable f3467j;
    public final k8.c k;
    public final k8.f l;

    public s3(Callable<Object> callable, k8.c cVar, k8.f fVar) {
        this.f3467j = callable;
        this.k = cVar;
        this.l = fVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.f3467j.call();
            k8.c cVar = this.k;
            r3 r3Var = new r3(rVar, cVar, this.l, objCall);
            rVar.onSubscribe(r3Var);
            Object objApply = r3Var.l;
            if (r3Var.m) {
                r3Var.l = null;
                r3Var.a(objApply);
                return;
            }
            while (!r3Var.m) {
                try {
                    objApply = cVar.apply(objApply, r3Var);
                    if (r3Var.n) {
                        r3Var.m = true;
                        r3Var.l = null;
                        r3Var.a(objApply);
                        return;
                    }
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    r3Var.l = null;
                    r3Var.m = true;
                    if (r3Var.n) {
                        com.bumptech.glide.d.d0(th);
                    } else {
                        r3Var.n = true;
                        r3Var.f3452j.onError(th);
                    }
                    r3Var.a(objApply);
                    return;
                }
            }
            r3Var.l = null;
            r3Var.a(objApply);
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            l8.d.c(th2, rVar);
        }
    }
}
