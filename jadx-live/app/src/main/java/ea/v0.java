package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v0 extends y {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1970j;
    public boolean k;
    public e9.q l;

    public final void g(boolean z10) {
        long j10 = this.f1970j - (z10 ? 4294967296L : 1L);
        this.f1970j = j10;
        if (j10 <= 0 && this.k) {
            shutdown();
        }
    }

    public final void h(n0 n0Var) {
        e9.q qVar = this.l;
        if (qVar == null) {
            qVar = new e9.q();
            this.l = qVar;
        }
        qVar.addLast(n0Var);
    }

    public final void k(boolean z10) {
        this.f1970j = (z10 ? 4294967296L : 1L) + this.f1970j;
        if (z10) {
            return;
        }
        this.k = true;
    }

    public long l() {
        return !m() ? Long.MAX_VALUE : 0L;
    }

    @Override // ea.y
    public final y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return str != null ? new ja.r(this, str) : this;
    }

    public final boolean m() {
        e9.q qVar = this.l;
        if (qVar == null) {
            return false;
        }
        n0 n0Var = (n0) (qVar.isEmpty() ? null : qVar.removeFirst());
        if (n0Var == null) {
            return false;
        }
        n0Var.run();
        return true;
    }

    public void shutdown() {
    }
}
