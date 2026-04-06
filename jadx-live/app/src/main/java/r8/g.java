package r8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends AtomicReference implements g8.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f3100j;

    public g(h hVar) {
        this.f3100j = hVar;
    }

    @Override // g8.c, g8.i
    public final void onComplete() {
        h hVar = this.f3100j;
        AtomicReference atomicReference = hVar.n;
        while (!atomicReference.compareAndSet(this, null)) {
            if (atomicReference.get() != this) {
                return;
            }
        }
        if (hVar.o) {
            x8.c cVar = hVar.m;
            cVar.getClass();
            Throwable thB = x8.h.b(cVar);
            if (thB == null) {
                hVar.f3102j.onComplete();
            } else {
                hVar.f3102j.onError(thB);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        com.bumptech.glide.d.d0(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        return;
     */
    @Override // g8.c, g8.i, g8.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(java.lang.Throwable r4) {
        /*
            r3 = this;
            r8.h r0 = r3.f3100j
            java.util.concurrent.atomic.AtomicReference r1 = r0.n
        L4:
            r2 = 0
            boolean r2 = r1.compareAndSet(r3, r2)
            if (r2 == 0) goto L43
            x8.c r1 = r0.m
            r1.getClass()
            boolean r1 = x8.h.a(r1, r4)
            if (r1 == 0) goto L49
            boolean r4 = r0.l
            if (r4 == 0) goto L2d
            boolean r4 = r0.o
            if (r4 == 0) goto L42
            x8.c r4 = r0.m
            r4.getClass()
            java.lang.Throwable r4 = x8.h.b(r4)
            g8.c r0 = r0.f3102j
            r0.onError(r4)
            return
        L2d:
            r0.dispose()
            x8.c r4 = r0.m
            r4.getClass()
            java.lang.Throwable r4 = x8.h.b(r4)
            x8.g r1 = x8.h.f3991a
            if (r4 == r1) goto L42
            g8.c r0 = r0.f3102j
            r0.onError(r4)
        L42:
            return
        L43:
            java.lang.Object r2 = r1.get()
            if (r2 == r3) goto L4
        L49:
            com.bumptech.glide.d.d0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.g.onError(java.lang.Throwable):void");
    }

    @Override // g8.c, g8.i, g8.x
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }
}
