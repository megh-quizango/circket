package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends AtomicReference implements g8.c, i8.b, g8.i, g8.x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3569j;
    public final /* synthetic */ AtomicInteger k;

    public /* synthetic */ y2(AtomicInteger atomicInteger, int i10) {
        this.f3569j = i10;
        this.k = atomicInteger;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3569j) {
            case 0:
                l8.c.a(this);
                break;
            case 1:
                l8.c.a(this);
                break;
            case 2:
                l8.c.a(this);
                break;
            default:
                l8.c.a(this);
                break;
        }
    }

    @Override // g8.c, g8.i
    public void onComplete() {
        switch (this.f3569j) {
            case 0:
                z2 z2Var = (z2) this.k;
                z2Var.n.c(this);
                z2Var.onComplete();
                break;
            case 1:
                b3 b3Var = (b3) this.k;
                b3Var.n.c(this);
                b3Var.onComplete();
                break;
            default:
                d3 d3Var = (d3) this.k;
                g8.r rVar = d3Var.k;
                AtomicInteger atomicInteger = d3Var.n;
                d3Var.m.c(this);
                if (d3Var.get() == 0) {
                    if (d3Var.compareAndSet(0, 1)) {
                        boolean z10 = atomicInteger.decrementAndGet() == 0;
                        u8.d dVar = (u8.d) d3Var.f3278q.get();
                        if (z10 && (dVar == null || dVar.isEmpty())) {
                            x8.c cVar = d3Var.o;
                            cVar.getClass();
                            Throwable thB = x8.h.b(cVar);
                            if (thB == null) {
                                rVar.onComplete();
                            } else {
                                rVar.onError(thB);
                            }
                            break;
                        } else if (d3Var.decrementAndGet() != 0) {
                            d3Var.a();
                            break;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (d3Var.getAndIncrement() == 0) {
                    d3Var.a();
                }
                break;
        }
    }

    @Override // g8.c, g8.i, g8.x
    public final void onError(Throwable th) {
        switch (this.f3569j) {
            case 0:
                z2 z2Var = (z2) this.k;
                z2Var.n.c(this);
                z2Var.onError(th);
                break;
            case 1:
                b3 b3Var = (b3) this.k;
                b3Var.n.c(this);
                b3Var.onError(th);
                break;
            case 2:
                d3 d3Var = (d3) this.k;
                i8.a aVar = d3Var.m;
                aVar.c(this);
                x8.c cVar = d3Var.o;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (!d3Var.l) {
                        d3Var.f3279r.dispose();
                        aVar.dispose();
                    }
                    d3Var.n.decrementAndGet();
                    if (d3Var.getAndIncrement() == 0) {
                        d3Var.a();
                    }
                }
                break;
            default:
                d3 d3Var2 = (d3) this.k;
                i8.a aVar2 = d3Var2.m;
                aVar2.c(this);
                x8.c cVar2 = d3Var2.o;
                cVar2.getClass();
                if (!x8.h.a(cVar2, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (!d3Var2.l) {
                        d3Var2.f3279r.dispose();
                        aVar2.dispose();
                    }
                    d3Var2.n.decrementAndGet();
                    if (d3Var2.getAndIncrement() == 0) {
                        d3Var2.a();
                    }
                }
                break;
        }
    }

    @Override // g8.c, g8.i, g8.x
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3569j) {
            case 0:
                l8.c.e(this, bVar);
                break;
            case 1:
                l8.c.e(this, bVar);
                break;
            case 2:
                l8.c.e(this, bVar);
                break;
            default:
                l8.c.e(this, bVar);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00eb  */
    @Override // g8.i, g8.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSuccess(java.lang.Object r5) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.y2.onSuccess(java.lang.Object):void");
    }
}
