package u3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends i implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Runnable f3776q;

    public j0(Runnable runnable) {
        runnable.getClass();
        this.f3776q = runnable;
    }

    @Override // u3.p
    public final String j() {
        return "task=[" + this.f3776q + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3776q.run();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
