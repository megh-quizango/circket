package l0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements g1.e {
    public static final b4.c F = new b4.c(14);
    public boolean A;
    public c0 B;
    public m C;
    public volatile boolean D;
    public boolean E;
    public final b0 l;
    public final Pools.Pool m;
    public final z o;
    public final o0.e p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o0.e f2535q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o0.e f2536r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a0 f2538t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2539u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2540v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i0 f2541w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j0.a f2542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e0 f2544z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f2534j = new x(new ArrayList(2));
    public final g1.h k = new g1.h();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicInteger f2537s = new AtomicInteger();
    public final b4.c n = F;

    public y(o0.e eVar, o0.e eVar2, o0.e eVar3, o0.e eVar4, u uVar, u uVar2, g1.d dVar) {
        this.p = eVar;
        this.f2535q = eVar2;
        this.f2536r = eVar4;
        this.o = uVar;
        this.l = uVar2;
        this.m = dVar;
    }

    public final synchronized void a(b1.h hVar, Executor executor) {
        try {
            this.k.a();
            this.f2534j.f2533j.add(new w(hVar, executor));
            if (this.f2543y) {
                e(1);
                executor.execute(new v(this, hVar, 1));
            } else if (this.A) {
                e(1);
                executor.execute(new v(this, hVar, 0));
            } else {
                f1.h.a(!this.D, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // g1.e
    public final g1.h b() {
        return this.k;
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.D = true;
        m mVar = this.C;
        mVar.M = true;
        j jVar = mVar.K;
        if (jVar != null) {
            jVar.cancel();
        }
        z zVar = this.o;
        a0 a0Var = this.f2538t;
        u uVar = (u) zVar;
        synchronized (uVar) {
            com.bumptech.glide.g gVar = uVar.f2530a;
            gVar.getClass();
            HashMap map = gVar.f1002a;
            if (equals(map.get(a0Var))) {
                map.remove(a0Var);
            }
        }
    }

    public final void d() {
        c0 c0Var;
        synchronized (this) {
            try {
                this.k.a();
                f1.h.a(f(), "Not yet complete!");
                int iDecrementAndGet = this.f2537s.decrementAndGet();
                f1.h.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c0Var = this.B;
                    g();
                } else {
                    c0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0Var != null) {
            c0Var.c();
        }
    }

    public final synchronized void e(int i10) {
        c0 c0Var;
        f1.h.a(f(), "Not yet complete!");
        if (this.f2537s.getAndAdd(i10) == 0 && (c0Var = this.B) != null) {
            c0Var.b();
        }
    }

    public final boolean f() {
        return this.A || this.f2543y || this.D;
    }

    public final synchronized void g() {
        boolean zA;
        if (this.f2538t == null) {
            throw new IllegalArgumentException();
        }
        this.f2534j.f2533j.clear();
        this.f2538t = null;
        this.B = null;
        this.f2541w = null;
        this.A = false;
        this.D = false;
        this.f2543y = false;
        this.E = false;
        m mVar = this.C;
        l lVar = mVar.p;
        synchronized (lVar) {
            lVar.f2511a = true;
            zA = lVar.a();
        }
        if (zA) {
            mVar.k();
        }
        this.C = null;
        this.f2544z = null;
        this.f2542x = null;
        this.m.release(this);
    }

    public final synchronized void h(b1.h hVar) {
        try {
            this.k.a();
            this.f2534j.f2533j.remove(new w(hVar, f1.h.b));
            if (this.f2534j.f2533j.isEmpty()) {
                c();
                if (this.f2543y || this.A) {
                    if (this.f2537s.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
