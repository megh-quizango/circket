package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k6 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3378j;
    public final k8.n k;
    public final Object l;

    public /* synthetic */ k6(Object obj, k8.n nVar, int i10) {
        this.f3378j = i10;
        this.l = obj;
        this.k = nVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        switch (this.f3378j) {
            case 0:
                try {
                    Object objCall = ((Callable) this.l).call();
                    m8.i.b(objCall, "The connectableFactory returned a null ConnectableObservable");
                    y8.a aVar = (y8.a) objCall;
                    Object objApply = this.k.apply(aVar);
                    m8.i.b(objApply, "The selector returned a null ObservableSource");
                    g8.p pVar = (g8.p) objApply;
                    qa qaVar = new qa(rVar);
                    pVar.subscribe(qaVar);
                    aVar.d(new o3.x(qaVar, 8));
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    l8.d.c(th, rVar);
                }
                break;
            default:
                try {
                    Object objApply2 = this.k.apply(this.l);
                    m8.i.b(objApply2, "The mapper returned a null ObservableSource");
                    g8.p pVar2 = (g8.p) objApply2;
                    if (!(pVar2 instanceof Callable)) {
                        pVar2.subscribe(rVar);
                    } else {
                        try {
                            Object objCall2 = ((Callable) pVar2).call();
                            if (objCall2 != null) {
                                j7 j7Var = new j7(rVar, objCall2);
                                rVar.onSubscribe(j7Var);
                                j7Var.run();
                            } else {
                                l8.d.a(rVar);
                            }
                        } catch (Throwable th2) {
                            ea.f0.b0(th2);
                            l8.d.c(th2, rVar);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    l8.d.c(th3, rVar);
                    return;
                }
                break;
        }
    }
}
