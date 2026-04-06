package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a8 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3251j;
    public final l8.a k;
    public i8.b l;
    public volatile boolean m;
    public boolean n;

    public a8(z8.e eVar, l8.a aVar) {
        this.f3251j = eVar;
        this.k = aVar;
    }

    @Override // g8.r
    public final void onComplete() {
        this.k.dispose();
        this.f3251j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.k.dispose();
        this.f3251j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.n) {
            this.f3251j.onNext(obj);
        } else if (this.m) {
            this.n = true;
            this.f3251j.onNext(obj);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.k.a(0, bVar);
        }
    }
}
