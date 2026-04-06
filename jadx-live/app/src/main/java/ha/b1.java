package ha;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ia.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2241a = -1;
    public ea.k b;

    @Override // ia.d
    public final boolean a(ia.b bVar) {
        y0 y0Var = (y0) bVar;
        if (this.f2241a >= 0) {
            return false;
        }
        long j10 = y0Var.f2294r;
        if (j10 < y0Var.f2295s) {
            y0Var.f2295s = j10;
        }
        this.f2241a = j10;
        return true;
    }

    @Override // ia.d
    public final i9.e[] b(ia.b bVar) {
        long j10 = this.f2241a;
        this.f2241a = -1L;
        this.b = null;
        return ((y0) bVar).v(j10);
    }
}
