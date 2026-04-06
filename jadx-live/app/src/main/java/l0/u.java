package l0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import g0.u0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class u implements z, b0 {
    public static final boolean h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.g f2530a;
    public final b4.c b;
    public final n0.l c;
    public final t d;
    public final u0 e;
    public final r f;
    public final d g;

    public u(n0.l lVar, n0.a aVar, o0.e eVar, o0.e eVar2, o0.e eVar3, o0.e eVar4, boolean z10) throws Throwable {
        this.c = lVar;
        f1.i iVar = new f1.i(aVar);
        d dVar = new d(z10);
        this.g = dVar;
        synchronized (this) {
            try {
                try {
                    synchronized (dVar) {
                        try {
                            dVar.e = this;
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    this.b = new b4.c(15);
                    this.f2530a = new com.bumptech.glide.g(1);
                    this.d = new t(eVar, eVar2, eVar3, eVar4, this, this);
                    this.f = new r(iVar);
                    u0 u0Var = new u0();
                    u0Var.k = new Handler(Looper.getMainLooper(), new d3.a(1));
                    this.e = u0Var;
                    ((n0.k) lVar).d = this;
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    public static void c(String str, long j10, a0 a0Var) {
        StringBuilder sbT = a5.a.t(str, " in ");
        sbT.append(f1.k.a(j10));
        sbT.append("ms, key: ");
        sbT.append(a0Var);
        Log.v("Engine", sbT.toString());
    }

    public static void f(i0 i0Var) {
        if (!(i0Var instanceof c0)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((c0) i0Var).c();
    }

    public final h a(com.bumptech.glide.f fVar, Object obj, j0.g gVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.i iVar, p pVar, f1.d dVar, boolean z10, boolean z11, j0.j jVar, boolean z12, boolean z13, b1.h hVar, f1.g gVar2) {
        long jElapsedRealtimeNanos;
        if (h) {
            int i12 = f1.k.b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        a0 a0Var = new a0(obj, gVar, i10, i11, dVar, cls, cls2, jVar);
        synchronized (this) {
            try {
                c0 c0VarB = b(a0Var, z12, jElapsedRealtimeNanos);
                if (c0VarB == null) {
                    return g(fVar, obj, gVar, i10, i11, cls, cls2, iVar, pVar, dVar, z10, z11, jVar, z12, z13, hVar, gVar2, a0Var, jElapsedRealtimeNanos);
                }
                hVar.h(c0VarB, j0.a.n, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public final c0 b(a0 a0Var, boolean z10, long j10) throws Throwable {
        Throwable th;
        c0 c0Var;
        Object obj;
        u uVar;
        a0 a0Var2;
        c0 c0Var2;
        if (z10) {
            d dVar = this.g;
            synchronized (dVar) {
                try {
                    c cVar = (c) dVar.c.get(a0Var);
                    if (cVar == null) {
                        c0Var = null;
                    } else {
                        c0Var = (c0) cVar.get();
                        if (c0Var == null) {
                            try {
                                dVar.b(cVar);
                            } catch (Throwable th2) {
                                th = th2;
                                while (true) {
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    th = th3;
                                }
                            }
                        }
                    }
                    if (c0Var != null) {
                        c0Var.b();
                    }
                    if (c0Var != null) {
                        if (h) {
                            c("Loaded resource from active resources", j10, a0Var);
                        }
                        return c0Var;
                    }
                    n0.k kVar = (n0.k) this.c;
                    synchronized (kVar) {
                        try {
                            f1.l lVar = (f1.l) kVar.f1992a.remove(a0Var);
                            if (lVar == null) {
                                obj = null;
                            } else {
                                kVar.c -= (long) lVar.b;
                                obj = lVar.f1991a;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        }
                    }
                    i0 i0Var = (i0) obj;
                    if (i0Var == null) {
                        uVar = this;
                        a0Var2 = a0Var;
                        c0Var2 = null;
                    } else if (i0Var instanceof c0) {
                        c0Var2 = (c0) i0Var;
                        uVar = this;
                        a0Var2 = a0Var;
                    } else {
                        uVar = this;
                        a0Var2 = a0Var;
                        c0Var2 = new c0(i0Var, true, true, a0Var2, uVar);
                    }
                    if (c0Var2 != null) {
                        c0Var2.b();
                        uVar.g.a(a0Var2, c0Var2);
                    }
                    if (c0Var2 != null) {
                        if (h) {
                            c("Loaded resource from cache", j10, a0Var2);
                        }
                        return c0Var2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        }
        return null;
    }

    public final synchronized void d(y yVar, j0.g gVar, c0 c0Var) {
        if (c0Var != null) {
            try {
                if (c0Var.f2490j) {
                    this.g.a(gVar, c0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.bumptech.glide.g gVar2 = this.f2530a;
        gVar2.getClass();
        yVar.getClass();
        HashMap map = gVar2.f1002a;
        if (yVar.equals(map.get(gVar))) {
            map.remove(gVar);
        }
    }

    public final void e(j0.g gVar, c0 c0Var) {
        d dVar = this.g;
        synchronized (dVar) {
            c cVar = (c) dVar.c.remove(gVar);
            if (cVar != null) {
                cVar.c = null;
                cVar.clear();
            }
        }
        if (c0Var.f2490j) {
        } else {
            this.e.a(c0Var, false);
        }
    }

    public final h g(com.bumptech.glide.f fVar, Object obj, j0.g gVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.i iVar, p pVar, Map map, boolean z10, boolean z11, j0.j jVar, boolean z12, boolean z13, b1.h hVar, Executor executor, a0 a0Var, long j10) {
        y yVar = (y) this.f2530a.f1002a.get(a0Var);
        if (yVar != null) {
            yVar.a(hVar, executor);
            if (h) {
                c("Added to existing load", j10, a0Var);
            }
            return new h(this, hVar, yVar);
        }
        y yVar2 = (y) this.d.g.acquire();
        synchronized (yVar2) {
            yVar2.f2538t = a0Var;
            yVar2.f2539u = z12;
            yVar2.f2540v = z13;
        }
        r rVar = this.f;
        m mVar = (m) rVar.b.acquire();
        int i12 = rVar.c;
        rVar.c = i12 + 1;
        k kVar = mVar.f2513j;
        f1.i iVar2 = mVar.m;
        kVar.c = fVar;
        kVar.d = obj;
        kVar.n = gVar;
        kVar.e = i10;
        kVar.f = i11;
        kVar.p = pVar;
        kVar.g = cls;
        kVar.h = iVar2;
        kVar.k = cls2;
        kVar.o = iVar;
        kVar.f2505i = jVar;
        kVar.f2506j = map;
        kVar.f2507q = z10;
        kVar.f2508r = z11;
        mVar.f2514q = fVar;
        mVar.f2515r = gVar;
        mVar.f2516s = iVar;
        mVar.f2517t = a0Var;
        mVar.f2518u = i10;
        mVar.f2519v = i11;
        mVar.f2520w = pVar;
        mVar.f2521x = jVar;
        mVar.f2522y = yVar2;
        mVar.f2523z = i12;
        mVar.P = 1;
        mVar.B = obj;
        mVar.C = fVar.h;
        mVar.D = (Supplier) jVar.c(m.Q);
        com.bumptech.glide.g gVar2 = this.f2530a;
        gVar2.getClass();
        gVar2.f1002a.put(a0Var, yVar2);
        yVar2.a(hVar, executor);
        synchronized (yVar2) {
            yVar2.C = mVar;
            int iH = mVar.h(1);
            ((iH == 2 || iH == 3) ? yVar2.p : yVar2.f2540v ? yVar2.f2536r : yVar2.f2535q).execute(mVar);
        }
        if (h) {
            c("Started new load", j10, a0Var);
        }
        return new h(this, hVar, yVar2);
    }
}
