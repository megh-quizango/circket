package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3498j;
    public final w2 k;
    public volatile boolean l;
    public volatile n8.f m;
    public int n;

    public v2(w2 w2Var, long j10) {
        this.f3498j = j10;
        this.k = w2Var;
    }

    @Override // g8.r
    public final void onComplete() {
        this.l = true;
        this.k.c();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.k.f3518q;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        w2 w2Var = this.k;
        if (!w2Var.l) {
            w2Var.b();
        }
        this.l = true;
        this.k.c();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.n != 0) {
            this.k.c();
            return;
        }
        w2 w2Var = this.k;
        if (w2Var.get() == 0 && w2Var.compareAndSet(0, 1)) {
            w2Var.f3517j.onNext(obj);
            if (w2Var.decrementAndGet() == 0) {
                return;
            }
        } else {
            n8.f dVar = this.m;
            if (dVar == null) {
                dVar = new u8.d(w2Var.n);
                this.m = dVar;
            }
            dVar.offer(obj);
            if (w2Var.getAndIncrement() != 0) {
                return;
            }
        }
        w2Var.d();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this, bVar) && (bVar instanceof n8.b)) {
            n8.b bVar2 = (n8.b) bVar;
            int iB = bVar2.b(7);
            if (iB == 1) {
                this.n = iB;
                this.m = bVar2;
                this.l = true;
                this.k.c();
                return;
            }
            if (iB == 2) {
                this.n = iB;
                this.m = bVar2;
            }
        }
    }
}
