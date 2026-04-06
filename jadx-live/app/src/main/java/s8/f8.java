package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f8 extends AtomicReference implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8 f3310j;
    public final long k;
    public final int l;
    public volatile n8.f m;
    public volatile boolean n;

    public f8(g8 g8Var, long j10, int i10) {
        this.f3310j = g8Var;
        this.k = j10;
        this.l = i10;
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.k == this.f3310j.f3335s) {
            this.n = true;
            this.f3310j.b();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        g8 g8Var = this.f3310j;
        g8Var.getClass();
        if (this.k == g8Var.f3335s) {
            x8.c cVar = g8Var.n;
            cVar.getClass();
            if (x8.h.a(cVar, th)) {
                if (!g8Var.m) {
                    g8Var.f3333q.dispose();
                    g8Var.o = true;
                }
                this.n = true;
                g8Var.b();
                return;
            }
        }
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.k == this.f3310j.f3335s) {
            if (obj != null) {
                this.m.offer(obj);
            }
            this.f3310j.b();
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this, bVar)) {
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(7);
                if (iB == 1) {
                    this.m = bVar2;
                    this.n = true;
                    this.f3310j.b();
                    return;
                } else if (iB == 2) {
                    this.m = bVar2;
                    return;
                }
            }
            this.m = new u8.d(this.l);
        }
    }
}
