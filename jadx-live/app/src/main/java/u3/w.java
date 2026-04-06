package u3;

import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p3.c3;
import p3.s0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends t {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final e0 f3785w = new e0(w.class);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p3.n0 f3786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v f3787v;

    public w(s0 s0Var, h0.a aVar) {
        int size = s0Var.size();
        this.f3783q = null;
        this.f3784r = size;
        this.f3786u = s0Var;
        this.f3787v = new v(this, aVar);
        x xVar = x.f3788j;
        Objects.requireNonNull(this.f3786u);
        if (!this.f3786u.isEmpty()) {
            androidx.browser.trusted.c cVar = new androidx.browser.trusted.c(25, this, null);
            c3 it = this.f3786u.iterator();
            while (it.hasNext()) {
                f0 f0Var = (f0) it.next();
                if (f0Var.isDone()) {
                    n(null);
                } else {
                    f0Var.addListener(cVar, xVar);
                }
            }
            return;
        }
        v vVar = this.f3787v;
        if (vVar != null) {
            try {
                vVar.l.getClass();
                vVar.run();
            } catch (RejectedExecutionException e) {
                vVar.m.m(e);
            }
        }
    }

    @Override // u3.p
    public final void c() {
        p3.n0 n0Var = this.f3786u;
        this.f3786u = null;
        this.f3787v = null;
        boolean z10 = false;
        if ((this.f3779j instanceof a) && (n0Var != null)) {
            Object obj = this.f3779j;
            if ((obj instanceof a) && ((a) obj).f3766a) {
                z10 = true;
            }
            c3 it = n0Var.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(z10);
            }
        }
    }

    @Override // u3.p
    public final void i() {
        v vVar = this.f3787v;
        if (vVar != null) {
            vVar.c();
        }
    }

    @Override // u3.p
    public final String j() {
        p3.n0 n0Var = this.f3786u;
        if (n0Var == null) {
            return super.j();
        }
        return "futures=" + n0Var;
    }

    public final void n(p3.n0 n0Var) {
        int iP = t.f3781s.p(this);
        com.bumptech.glide.d.A(iP >= 0, "Less than 0 remaining futures");
        if (iP == 0) {
            if (n0Var != null) {
                c3 it = n0Var.iterator();
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        boolean z10 = false;
                        while (true) {
                            try {
                                future.get();
                                break;
                            } catch (InterruptedException unused) {
                                z10 = true;
                            } catch (Throwable th) {
                                if (z10) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z10) {
                            try {
                                Thread.currentThread().interrupt();
                            } catch (ExecutionException e) {
                                o(e.getCause());
                            } catch (Throwable th2) {
                                o(th2);
                            }
                        }
                    }
                }
            }
            this.f3783q = null;
            v vVar = this.f3787v;
            if (vVar != null) {
                try {
                    vVar.l.getClass();
                    vVar.run();
                } catch (RejectedExecutionException e10) {
                    vVar.m.m(e10);
                }
            }
            this.f3786u = null;
        }
    }

    public final void o(Throwable th) {
        th.getClass();
        boolean z10 = th instanceof Error;
        if (z10) {
            f3785w.a().log(Level.SEVERE, z10 ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }
}
