package u3;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends p implements RunnableFuture, h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile m0 f3777q;

    public n0(Callable callable) {
        this.f3777q = new m0(this, callable);
    }

    @Override // u3.p
    public final void c() {
        m0 m0Var;
        Object obj = this.f3779j;
        if ((obj instanceof a) && ((a) obj).f3766a && (m0Var = this.f3777q) != null) {
            m0Var.c();
        }
        this.f3777q = null;
    }

    @Override // u3.p, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3779j instanceof a;
    }

    @Override // u3.p
    public final String j() {
        m0 m0Var = this.f3777q;
        if (m0Var == null) {
            return super.j();
        }
        return "task=[" + m0Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        m0 m0Var = this.f3777q;
        if (m0Var != null) {
            m0Var.run();
        }
        this.f3777q = null;
    }
}
