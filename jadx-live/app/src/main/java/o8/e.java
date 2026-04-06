package o8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {
    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.f2755j == null) {
            this.k = th;
        }
        countDown();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f2755j == null) {
            this.f2755j = obj;
            this.l.dispose();
            countDown();
        }
    }
}
