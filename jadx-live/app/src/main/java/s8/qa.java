package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class qa extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3447j;
    public final AtomicReference k = new AtomicReference();

    public qa(g8.r rVar) {
        this.f3447j = rVar;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.k);
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        dispose();
        this.f3447j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        dispose();
        this.f3447j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3447j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this.k, bVar)) {
            this.f3447j.onSubscribe(this);
        }
    }
}
