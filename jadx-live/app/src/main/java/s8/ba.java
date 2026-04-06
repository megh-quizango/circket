package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ba implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3255j;
    public final ca k;

    public ba(long j10, ca caVar) {
        this.f3255j = j10;
        this.k = caVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca caVar = this.k;
        if (caVar.m) {
            caVar.A = true;
        } else {
            caVar.l.offer(this);
        }
        if (caVar.m0()) {
            caVar.q0();
        }
    }
}
