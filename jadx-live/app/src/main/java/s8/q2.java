package s8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q2 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.x f3441j;
    public final long k;
    public final Object l;
    public i8.b m;
    public long n;
    public boolean o;

    public q2(g8.x xVar, long j10, Object obj) {
        this.f3441j = xVar;
        this.k = j10;
        this.l = obj;
    }

    @Override // i8.b
    public final void dispose() {
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o) {
            return;
        }
        this.o = true;
        g8.x xVar = this.f3441j;
        Object obj = this.l;
        if (obj != null) {
            xVar.onSuccess(obj);
        } else {
            xVar.onError(new NoSuchElementException());
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.o) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.o = true;
            this.f3441j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.o) {
            return;
        }
        long j10 = this.n;
        if (j10 != this.k) {
            this.n = j10 + 1;
            return;
        }
        this.o = true;
        this.m.dispose();
        this.f3441j.onSuccess(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.m, bVar)) {
            this.m = bVar;
            this.f3441j.onSubscribe(this);
        }
    }
}
