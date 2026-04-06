package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g9 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3336j;
    public final long k;

    public g9(long j10, f9 f9Var) {
        this.k = j10;
        this.f3336j = f9Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s8.f9] */
    @Override // java.lang.Runnable
    public final void run() {
        this.f3336j.b(this.k);
    }
}
