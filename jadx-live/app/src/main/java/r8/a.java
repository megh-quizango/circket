package r8;

import g8.x;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import s8.x4;
import s8.z4;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReference implements g8.c, g8.i, x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3085j;
    public final AtomicInteger k;

    public /* synthetic */ a(AtomicInteger atomicInteger, int i10) {
        this.f3085j = i10;
        this.k = atomicInteger;
    }

    @Override // g8.c, g8.i
    public void onComplete() {
        switch (this.f3085j) {
            case 0:
                b bVar = (b) this.k;
                bVar.f3088r = false;
                bVar.a();
                break;
            case 1:
                d dVar = (d) this.k;
                dVar.f3096t = 0;
                dVar.a();
                break;
            case 2:
            default:
                z4 z4Var = (z4) this.k;
                z4Var.f3579r = 2;
                if (z4Var.getAndIncrement() == 0) {
                    z4Var.a();
                }
                break;
            case 3:
                x4 x4Var = (x4) this.k;
                x4Var.o = true;
                if (x4Var.n) {
                    p9.a.B(x4Var.f3547j, x4Var, x4Var.m);
                }
                break;
        }
    }

    @Override // g8.c, g8.i, g8.x
    public final void onError(Throwable th) {
        switch (this.f3085j) {
            case 0:
                b bVar = (b) this.k;
                x8.c cVar = bVar.m;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else if (bVar.l != x8.f.f3990j) {
                    bVar.f3088r = false;
                    bVar.a();
                } else {
                    bVar.f3090t = true;
                    bVar.f3087q.dispose();
                    x8.c cVar2 = bVar.m;
                    cVar2.getClass();
                    Throwable thB = x8.h.b(cVar2);
                    if (thB != x8.h.f3991a) {
                        bVar.f3086j.onError(thB);
                    }
                    if (bVar.getAndIncrement() == 0) {
                        bVar.p.clear();
                    }
                }
                break;
            case 1:
                d dVar = (d) this.k;
                x8.c cVar3 = dVar.m;
                cVar3.getClass();
                if (!x8.h.a(cVar3, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (dVar.o != x8.f.l) {
                        dVar.p.dispose();
                    }
                    dVar.f3096t = 0;
                    dVar.a();
                }
                break;
            case 2:
                d dVar2 = (d) this.k;
                x8.c cVar4 = dVar2.m;
                cVar4.getClass();
                if (!x8.h.a(cVar4, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (dVar2.o != x8.f.l) {
                        dVar2.p.dispose();
                    }
                    dVar2.f3096t = 0;
                    dVar2.a();
                }
                break;
            case 3:
                x4 x4Var = (x4) this.k;
                l8.c.a(x4Var.k);
                p9.a.C(x4Var.f3547j, th, x4Var, x4Var.m);
                break;
            case 4:
                z4 z4Var = (z4) this.k;
                x8.c cVar5 = z4Var.m;
                cVar5.getClass();
                if (!x8.h.a(cVar5, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    l8.c.a(z4Var.l);
                    if (z4Var.getAndIncrement() == 0) {
                        z4Var.a();
                    }
                }
                break;
            default:
                z4 z4Var2 = (z4) this.k;
                x8.c cVar6 = z4Var2.m;
                cVar6.getClass();
                if (!x8.h.a(cVar6, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    l8.c.a(z4Var2.l);
                    if (z4Var2.getAndIncrement() == 0) {
                        z4Var2.a();
                    }
                }
                break;
        }
    }

    @Override // g8.c, g8.i, g8.x
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3085j) {
            case 0:
                l8.c.c(this, bVar);
                break;
            case 1:
                l8.c.c(this, bVar);
                break;
            case 2:
                l8.c.c(this, bVar);
                break;
            case 3:
                l8.c.e(this, bVar);
                break;
            case 4:
                l8.c.e(this, bVar);
                break;
            default:
                l8.c.e(this, bVar);
                break;
        }
    }

    @Override // g8.i, g8.x
    public void onSuccess(Object obj) {
        switch (this.f3085j) {
            case 1:
                d dVar = (d) this.k;
                dVar.f3095s = obj;
                dVar.f3096t = 2;
                dVar.a();
                break;
            case 2:
                d dVar2 = (d) this.k;
                dVar2.f3095s = obj;
                dVar2.f3096t = 2;
                dVar2.a();
                break;
            case 3:
            default:
                z4 z4Var = (z4) this.k;
                if (z4Var.compareAndSet(0, 1)) {
                    z4Var.k.onNext(obj);
                    z4Var.f3579r = 2;
                } else {
                    z4Var.o = obj;
                    z4Var.f3579r = 1;
                    if (z4Var.getAndIncrement() != 0) {
                    }
                }
                z4Var.a();
                break;
            case 4:
                z4 z4Var2 = (z4) this.k;
                if (z4Var2.compareAndSet(0, 1)) {
                    z4Var2.k.onNext(obj);
                    z4Var2.f3579r = 2;
                } else {
                    z4Var2.o = obj;
                    z4Var2.f3579r = 1;
                    if (z4Var2.getAndIncrement() != 0) {
                    }
                }
                z4Var2.a();
                break;
        }
    }
}
