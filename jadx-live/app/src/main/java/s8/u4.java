package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u4 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3487j;
    public final k8.n k;
    public final k8.n l;
    public final Callable m;
    public i8.b n;

    public u4(g8.r rVar, k8.n nVar, k8.n nVar2, Callable callable) {
        this.f3487j = rVar;
        this.k = nVar;
        this.l = nVar2;
        this.m = callable;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        g8.r rVar = this.f3487j;
        try {
            Object objCall = this.m.call();
            m8.i.b(objCall, "The onComplete ObservableSource returned is null");
            rVar.onNext((g8.p) objCall);
            rVar.onComplete();
        } catch (Throwable th) {
            ea.f0.b0(th);
            rVar.onError(th);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        g8.r rVar = this.f3487j;
        try {
            Object objApply = this.l.apply(th);
            m8.i.b(objApply, "The onError ObservableSource returned is null");
            rVar.onNext((g8.p) objApply);
            rVar.onComplete();
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            rVar.onError(new j8.b(th, th2));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        g8.r rVar = this.f3487j;
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The onNext ObservableSource returned is null");
            rVar.onNext((g8.p) objApply);
        } catch (Throwable th) {
            ea.f0.b0(th);
            rVar.onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3487j.onSubscribe(this);
        }
    }
}
