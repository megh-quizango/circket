package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i8 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3356j;
    public boolean k;
    public i8.b l;
    public long m;

    public i8(g8.r rVar, long j10) {
        this.f3356j = rVar;
        this.m = j10;
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.l.dispose();
        this.f3356j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.k) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.k = true;
        this.l.dispose();
        this.f3356j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.k) {
            return;
        }
        long j10 = this.m;
        long j11 = j10 - 1;
        this.m = j11;
        if (j10 > 0) {
            boolean z10 = j11 == 0;
            this.f3356j.onNext(obj);
            if (z10) {
                onComplete();
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            long j10 = this.m;
            g8.r rVar = this.f3356j;
            if (j10 != 0) {
                rVar.onSubscribe(this);
                return;
            }
            this.k = true;
            bVar.dispose();
            l8.d.a(rVar);
        }
    }
}
