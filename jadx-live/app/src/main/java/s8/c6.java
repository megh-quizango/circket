package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c6 extends AtomicInteger implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3264j;
    public final l8.g k;
    public final g8.p l;

    public c6(g8.r rVar, l8.g gVar, g8.p pVar) {
        this.f3264j = rVar;
        this.k = gVar;
        this.l = pVar;
    }

    @Override // g8.r
    public final void onComplete() {
        try {
            throw null;
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.f3264j.onError(th);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3264j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3264j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.g gVar = this.k;
        gVar.getClass();
        l8.c.c(gVar, bVar);
    }
}
