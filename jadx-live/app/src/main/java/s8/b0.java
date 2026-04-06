package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends z8.c {
    public final /* synthetic */ int k;
    public boolean l;
    public final Object m;

    public /* synthetic */ b0(Object obj, int i10) {
        this.k = i10;
        this.m = obj;
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.k) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    ((c0) this.m).q0();
                    break;
                }
                break;
            case 1:
                if (!this.l) {
                    this.l = true;
                    t9 t9Var = (t9) this.m;
                    l8.c.a(t9Var.m);
                    t9Var.f3482r = true;
                    t9Var.a();
                    break;
                }
                break;
            default:
                if (!this.l) {
                    this.l = true;
                    z9 z9Var = (z9) this.m;
                    z9Var.f3588r.dispose();
                    z9Var.f3589s = true;
                    z9Var.b();
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.k) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    ((c0) this.m).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 1:
                if (!this.l) {
                    this.l = true;
                    t9 t9Var = (t9) this.m;
                    l8.c.a(t9Var.m);
                    x8.c cVar = t9Var.p;
                    cVar.getClass();
                    if (!x8.h.a(cVar, th)) {
                        com.bumptech.glide.d.d0(th);
                    } else {
                        t9Var.f3482r = true;
                        t9Var.a();
                    }
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                if (!this.l) {
                    this.l = true;
                    z9 z9Var = (z9) this.m;
                    z9Var.f3588r.dispose();
                    x8.c cVar2 = z9Var.o;
                    cVar2.getClass();
                    if (!x8.h.a(cVar2, th)) {
                        com.bumptech.glide.d.d0(th);
                    } else {
                        z9Var.f3589s = true;
                        z9Var.b();
                    }
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.k) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    dispose();
                    ((c0) this.m).q0();
                    break;
                }
                break;
            case 1:
                if (!this.l) {
                    ((t9) this.m).b();
                    break;
                }
                break;
            default:
                if (!this.l) {
                    this.l = true;
                    dispose();
                    z9 z9Var = (z9) this.m;
                    AtomicReference atomicReference = z9Var.l;
                    while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
                    }
                    z9Var.n.offer(z9.f3585v);
                    z9Var.b();
                    break;
                }
                break;
        }
    }
}
