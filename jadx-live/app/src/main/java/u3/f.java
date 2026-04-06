package u3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l0 f3773j;
    public final f0 k;

    public f(l0 l0Var, f0 f0Var) {
        this.f3773j = l0Var;
        this.k = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3773j.f3779j != this) {
            return;
        }
        if (p.o.h(this.f3773j, this, p.h(this.k))) {
            p.e(this.f3773j, false);
        }
    }
}
