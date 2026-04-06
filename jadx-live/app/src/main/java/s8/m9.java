package s8;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m9 extends AtomicBoolean implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3395j;
    public final g8.v k;
    public i8.b l;

    public m9(g8.r rVar, g8.v vVar) {
        this.f3395j = rVar;
        this.k = vVar;
    }

    @Override // i8.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.k.c(new com.bumptech.glide.n(this, 5));
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (get()) {
            return;
        }
        this.f3395j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (get()) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.f3395j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (get()) {
            return;
        }
        this.f3395j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f3395j.onSubscribe(this);
        }
    }
}
