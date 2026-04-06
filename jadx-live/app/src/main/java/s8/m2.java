package s8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m2 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3391j;
    public final long k;
    public final Object l;
    public final boolean m;
    public i8.b n;
    public long o;
    public boolean p;

    public m2(g8.r rVar, long j10, Object obj, boolean z10) {
        this.f3391j = rVar;
        this.k = j10;
        this.l = obj;
        this.m = z10;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.p) {
            return;
        }
        this.p = true;
        g8.r rVar = this.f3391j;
        Object obj = this.l;
        if (obj == null && this.m) {
            rVar.onError(new NoSuchElementException());
            return;
        }
        if (obj != null) {
            rVar.onNext(obj);
        }
        rVar.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.p) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.p = true;
            this.f3391j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.p) {
            return;
        }
        long j10 = this.o;
        if (j10 != this.k) {
            this.o = j10 + 1;
            return;
        }
        this.p = true;
        this.n.dispose();
        g8.r rVar = this.f3391j;
        rVar.onNext(obj);
        rVar.onComplete();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3391j.onSubscribe(this);
        }
    }
}
