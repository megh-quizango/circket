package o8;

import g8.r;
import java.util.concurrent.atomic.AtomicReference;
import s8.y0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends AtomicReference implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f2762j;
    public final int k;
    public n8.f l;
    public volatile boolean m;
    public int n;

    public m(n nVar, int i10) {
        this.f2762j = nVar;
        this.k = i10;
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
    }

    @Override // g8.r
    public final void onComplete() {
        y0 y0Var = (y0) this.f2762j;
        y0Var.getClass();
        this.m = true;
        y0Var.b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        y0 y0Var = (y0) this.f2762j;
        x8.c cVar = y0Var.o;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        if (y0Var.n == x8.f.f3990j) {
            y0Var.f3563r.dispose();
        }
        this.m = true;
        y0Var.b();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        int i10 = this.n;
        n nVar = this.f2762j;
        if (i10 != 0) {
            ((y0) nVar).b();
            return;
        }
        y0 y0Var = (y0) nVar;
        y0Var.getClass();
        this.l.offer(obj);
        y0Var.b();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.e(this, bVar)) {
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(3);
                if (iB == 1) {
                    this.n = iB;
                    this.l = bVar2;
                    this.m = true;
                    y0 y0Var = (y0) this.f2762j;
                    y0Var.getClass();
                    this.m = true;
                    y0Var.b();
                    return;
                }
                if (iB == 2) {
                    this.n = iB;
                    this.l = bVar2;
                    return;
                }
            }
            int i10 = -this.k;
            this.l = i10 < 0 ? new u8.d(-i10) : new u8.c(i10);
        }
    }
}
