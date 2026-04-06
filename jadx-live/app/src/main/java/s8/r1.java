package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Throwable f3450j;
    public final /* synthetic */ s1 k;

    public r1(s1 s1Var, Throwable th) {
        this.k = s1Var;
        this.f3450j = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1Var = this.k;
        try {
            s1Var.f3465j.onError(this.f3450j);
        } finally {
            s1Var.m.dispose();
        }
    }
}
