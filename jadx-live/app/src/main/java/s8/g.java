package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends z8.b {
    public volatile Object k;

    @Override // g8.r
    public final void onComplete() {
        this.k = x8.l.f3995j;
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.k = new x8.k(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.k = obj;
    }
}
