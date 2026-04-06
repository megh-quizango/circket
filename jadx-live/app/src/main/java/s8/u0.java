package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3485j;
    public final g8.r k;
    public final AtomicInteger l;

    public /* synthetic */ u0(g8.r rVar, AtomicInteger atomicInteger, int i10) {
        this.f3485j = i10;
        this.k = rVar;
        this.l = atomicInteger;
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3485j) {
            case 0:
                v0 v0Var = (v0) this.l;
                v0Var.f3493r = false;
                v0Var.a();
                break;
            default:
                w0 w0Var = (w0) this.l;
                w0Var.p = false;
                w0Var.a();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3485j) {
            case 0:
                v0 v0Var = (v0) this.l;
                x8.c cVar = v0Var.m;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (!v0Var.o) {
                        v0Var.f3492q.dispose();
                    }
                    v0Var.f3493r = false;
                    v0Var.a();
                }
                break;
            default:
                ((w0) this.l).dispose();
                ((z8.e) this.k).onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3485j) {
            case 0:
                this.k.onNext(obj);
                break;
            default:
                ((z8.e) this.k).onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3485j) {
            case 0:
                l8.c.c(this, bVar);
                break;
            default:
                l8.c.c(this, bVar);
                break;
        }
    }
}
