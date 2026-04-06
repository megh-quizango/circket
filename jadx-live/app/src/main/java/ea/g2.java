package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 extends ja.u implements Runnable {
    public final long n;

    public g2(long j10, i9.e<Object> eVar) {
        super(eVar.getContext(), eVar);
        this.n = j10;
    }

    @Override // ea.n1
    public final String P() {
        return super.P() + "(timeMillis=" + this.n + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0.v(this.l);
        v(new f2("Timed out waiting for " + this.n + " ms", this));
    }
}
