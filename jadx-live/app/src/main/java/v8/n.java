package v8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends a implements Runnable {
    public n(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.k = Thread.currentThread();
        try {
            this.f3894j.run();
            this.k = null;
        } catch (Throwable th) {
            this.k = null;
            lazySet(a.l);
            com.bumptech.glide.d.d0(th);
        }
    }
}
