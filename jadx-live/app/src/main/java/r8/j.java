package r8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AtomicReference implements g8.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f3104j;
    public volatile Object k;

    public j(k kVar) {
        this.f3104j = kVar;
    }

    @Override // g8.i
    public final void onComplete() {
        k kVar = this.f3104j;
        AtomicReference atomicReference = kVar.n;
        while (!atomicReference.compareAndSet(this, null)) {
            if (atomicReference.get() != this) {
                return;
            }
        }
        kVar.b();
    }

    @Override // g8.i, g8.x
    public final void onError(Throwable th) {
        k kVar = this.f3104j;
        AtomicReference atomicReference = kVar.n;
        while (true) {
            if (atomicReference.compareAndSet(this, null)) {
                x8.c cVar = kVar.m;
                cVar.getClass();
                if (x8.h.a(cVar, th)) {
                    if (!kVar.l) {
                        kVar.o.dispose();
                        kVar.a();
                    }
                    kVar.b();
                    return;
                }
            } else if (atomicReference.get() != this) {
                break;
            }
        }
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.i, g8.x
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }

    @Override // g8.i, g8.x
    public final void onSuccess(Object obj) {
        this.k = obj;
        this.f3104j.b();
    }
}
