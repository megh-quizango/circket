package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q9 extends AtomicInteger implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3446j;
    public final long k;
    public final int l;
    public long m;
    public i8.b n;
    public c9.f o;
    public volatile boolean p;

    public q9(g8.r rVar, long j10, int i10) {
        this.f3446j = rVar;
        this.k = j10;
        this.l = i10;
    }

    @Override // i8.b
    public final void dispose() {
        this.p = true;
    }

    @Override // g8.r
    public final void onComplete() {
        c9.f fVar = this.o;
        if (fVar != null) {
            this.o = null;
            fVar.onComplete();
        }
        this.f3446j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        c9.f fVar = this.o;
        if (fVar != null) {
            this.o = null;
            fVar.onError(th);
        }
        this.f3446j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        c9.f fVar = this.o;
        if (fVar == null && !this.p) {
            c9.f fVar2 = new c9.f(this.l, this);
            this.o = fVar2;
            this.f3446j.onNext(fVar2);
            fVar = fVar2;
        }
        if (fVar != null) {
            fVar.onNext(obj);
            long j10 = this.m + 1;
            this.m = j10;
            if (j10 >= this.k) {
                this.m = 0L;
                this.o = null;
                fVar.onComplete();
                if (this.p) {
                    this.n.dispose();
                }
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3446j.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.p) {
            this.n.dispose();
        }
    }
}
