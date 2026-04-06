package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o2 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.i f3419j;
    public final long k;
    public i8.b l;
    public long m;
    public boolean n;

    public o2(g8.i iVar, long j10) {
        this.f3419j = iVar;
        this.k = j10;
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.f3419j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.n) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.n = true;
            this.f3419j.onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.n) {
            return;
        }
        long j10 = this.m;
        if (j10 != this.k) {
            this.m = j10 + 1;
            return;
        }
        this.n = true;
        this.l.dispose();
        this.f3419j.onSuccess(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f3419j.onSubscribe(this);
        }
    }
}
