package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o3 implements g8.g, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3420j;
    public za.b k;

    public o3(g8.r rVar) {
        this.f3420j = rVar;
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        if (w8.b.b(this.k, bVar)) {
            this.k = bVar;
            this.f3420j.onSubscribe(this);
            bVar.request(Long.MAX_VALUE);
        }
    }

    @Override // i8.b
    public final void dispose() {
        this.k.cancel();
        this.k = w8.b.f3954j;
    }

    @Override // g8.g
    public final void onComplete() {
        this.f3420j.onComplete();
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        this.f3420j.onError(th);
    }

    @Override // g8.g
    public final void onNext(Object obj) {
        this.f3420j.onNext(obj);
    }
}
