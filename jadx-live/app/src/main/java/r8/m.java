package r8;

import g8.x;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends AtomicReference implements x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f3109j;
    public volatile Object k;

    public m(n nVar) {
        this.f3109j = nVar;
    }

    @Override // g8.x
    public final void onError(Throwable th) {
        n nVar = this.f3109j;
        AtomicReference atomicReference = nVar.n;
        while (true) {
            if (atomicReference.compareAndSet(this, null)) {
                x8.c cVar = nVar.m;
                cVar.getClass();
                if (x8.h.a(cVar, th)) {
                    if (!nVar.l) {
                        nVar.o.dispose();
                        nVar.a();
                    }
                    nVar.b();
                    return;
                }
            } else if (atomicReference.get() != this) {
                break;
            }
        }
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.x
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }

    @Override // g8.x
    public final void onSuccess(Object obj) {
        this.k = obj;
        this.f3109j.b();
    }
}
