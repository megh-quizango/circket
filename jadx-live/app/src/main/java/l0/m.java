package l0;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import com.bumptech.glide.e;
import java.util.ArrayList;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements i, Runnable, Comparable, g1.e {
    public static final j0.i Q = new j0.i("glide_thread_priority_override", null, j0.i.e);
    public long A;
    public Object B;
    public com.bumptech.glide.h C;
    public Supplier D;
    public Thread E;
    public j0.g F;
    public j0.g G;
    public Object H;
    public j0.a I;
    public com.bumptech.glide.load.data.e J;
    public volatile j K;
    public volatile boolean L;
    public volatile boolean M;
    public boolean N;
    public int O;
    public int P;
    public final f1.i m;
    public final Pools.Pool n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.bumptech.glide.f f2514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j0.g f2515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.bumptech.glide.i f2516s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a0 f2517t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2518u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2519v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p f2520w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j0.j f2521x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y f2522y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2523z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f2513j = new k();
    public final ArrayList k = new ArrayList();
    public final g1.h l = new g1.h();
    public final h o = new h();
    public final l p = new l();

    public m(f1.i iVar, g1.d dVar) {
        this.m = iVar;
        this.n = dVar;
    }

    @Override // l0.i
    public final void a(j0.g gVar, Exception exc, com.bumptech.glide.load.data.e eVar, j0.a aVar) {
        eVar.b();
        e0 e0Var = new e0("Fetching data failed", exc);
        Class clsA = eVar.a();
        e0Var.k = gVar;
        e0Var.l = aVar;
        e0Var.m = clsA;
        this.k.add(e0Var);
        if (Thread.currentThread() != this.E) {
            l(2);
        } else {
            n();
        }
    }

    @Override // g1.e
    public final g1.h b() {
        return this.l;
    }

    @Override // l0.i
    public final void c(j0.g gVar, Object obj, com.bumptech.glide.load.data.e eVar, j0.a aVar, j0.g gVar2) {
        this.F = gVar;
        this.H = obj;
        this.J = eVar;
        this.I = aVar;
        this.G = gVar2;
        this.N = gVar != this.f2513j.a().get(0);
        if (Thread.currentThread() != this.E) {
            l(3);
        } else {
            f();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m mVar = (m) obj;
        int iOrdinal = this.f2516s.ordinal() - mVar.f2516s.ordinal();
        return iOrdinal == 0 ? this.f2523z - mVar.f2523z : iOrdinal;
    }

    public final i0 d(com.bumptech.glide.load.data.e eVar, Object obj, j0.a aVar) {
        if (obj == null) {
            return null;
        }
        try {
            int i10 = f1.k.b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            i0 i0VarE = e(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + i0VarE, null);
            }
            return i0VarE;
        } finally {
            eVar.b();
        }
    }

    public final i0 e(Object obj, j0.a aVar) {
        Class<?> cls = obj.getClass();
        k kVar = this.f2513j;
        g0 g0VarC = kVar.c(cls);
        j0.j jVar = this.f2521x;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z10 = aVar == j0.a.m || kVar.f2508r;
            j0.i iVar = s0.s.f3162i;
            Boolean bool = (Boolean) jVar.c(iVar);
            if (bool == null || (bool.booleanValue() && !z10)) {
                jVar = new j0.j();
                f1.d dVar = this.f2521x.b;
                f1.d dVar2 = jVar.b;
                dVar2.putAll((SimpleArrayMap) dVar);
                dVar2.put(iVar, Boolean.valueOf(z10));
            }
        }
        j0.j jVar2 = jVar;
        com.bumptech.glide.load.data.g gVarG = this.f2514q.a().g(obj);
        try {
            return g0VarC.a(this.f2518u, this.f2519v, gVarG, new d0.c(8, this, false, aVar), jVar2);
        } finally {
            gVarG.b();
        }
    }

    public final void f() {
        i0 i0VarD;
        boolean zA;
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.A, "Retrieved data", "data: " + this.H + ", cache key: " + this.F + ", fetcher: " + this.J);
        }
        h0 h0Var = null;
        if (this.C.f1003a.containsKey(e.b.class) && (supplier = this.D) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.D.get()).intValue());
            } catch (IllegalArgumentException | SecurityException e) {
                this.D = null;
                if (Log.isLoggable("DecodeJob", 2)) {
                    Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
                }
            }
        }
        try {
            i0VarD = d(this.J, this.H, this.I);
        } catch (e0 e10) {
            j0.g gVar = this.G;
            j0.a aVar = this.I;
            e10.k = gVar;
            e10.l = aVar;
            e10.m = null;
            this.k.add(e10);
            i0VarD = null;
        }
        if (i0VarD == null) {
            n();
            return;
        }
        j0.a aVar2 = this.I;
        boolean z10 = this.N;
        if (i0VarD instanceof f0) {
            ((f0) i0VarD).initialize();
        }
        if (((h0) this.o.m) != null) {
            h0Var = (h0) h0.n.acquire();
            h0Var.m = false;
            h0Var.l = true;
            h0Var.k = i0VarD;
            i0VarD = h0Var;
        }
        if (this.C.f1003a.containsKey(e.b.class)) {
            m();
        }
        p();
        y yVar = this.f2522y;
        synchronized (yVar) {
            yVar.f2541w = i0VarD;
            yVar.f2542x = aVar2;
            yVar.E = z10;
        }
        synchronized (yVar) {
            try {
                yVar.k.a();
                if (yVar.D) {
                    yVar.f2541w.recycle();
                    yVar.g();
                } else {
                    if (yVar.f2534j.f2533j.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (yVar.f2543y) {
                        throw new IllegalStateException("Already have resource");
                    }
                    b4.c cVar = yVar.n;
                    i0 i0Var = yVar.f2541w;
                    boolean z11 = yVar.f2539u;
                    a0 a0Var = yVar.f2538t;
                    b0 b0Var = yVar.l;
                    cVar.getClass();
                    yVar.B = new c0(i0Var, z11, true, a0Var, b0Var);
                    yVar.f2543y = true;
                    x xVar = yVar.f2534j;
                    xVar.getClass();
                    ArrayList arrayList = new ArrayList(xVar.f2533j);
                    yVar.e(arrayList.size() + 1);
                    ((u) yVar.o).d(yVar, yVar.f2538t, yVar.B);
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        w wVar = (w) obj;
                        wVar.b.execute(new v(yVar, wVar.f2532a, 1));
                    }
                    yVar.d();
                }
            } finally {
            }
        }
        this.O = 5;
        try {
            h hVar = this.o;
            if (((h0) hVar.m) != null) {
                f1.i iVar = this.m;
                j0.j jVar = this.f2521x;
                hVar.getClass();
                try {
                    iVar.a().b((j0.g) hVar.k, new h((j0.m) hVar.l, (h0) hVar.m, jVar, 0));
                    ((h0) hVar.m).c();
                } catch (Throwable th) {
                    ((h0) hVar.m).c();
                    throw th;
                }
            }
            l lVar = this.p;
            synchronized (lVar) {
                lVar.b = true;
                zA = lVar.a();
            }
            if (zA) {
                k();
            }
        } finally {
            if (h0Var != null) {
                h0Var.c();
            }
        }
    }

    public final j g() {
        int iA = r.v.a(this.O);
        k kVar = this.f2513j;
        if (iA == 1) {
            return new j0(kVar, this);
        }
        if (iA == 2) {
            return new f(kVar.a(), kVar, this);
        }
        if (iA == 3) {
            return new l0(kVar, this);
        }
        if (iA == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(com.google.android.gms.ads.internal.client.a.y(this.O)));
    }

    public final int h(int i10) {
        int iA = r.v.a(i10);
        if (iA == 0) {
            if (this.f2520w.b()) {
                return 2;
            }
            return h(2);
        }
        if (iA == 1) {
            if (this.f2520w.a()) {
                return 3;
            }
            return h(3);
        }
        if (iA == 2) {
            return 4;
        }
        if (iA == 3 || iA == 5) {
            return 6;
        }
        throw new IllegalArgumentException("Unrecognized stage: ".concat(com.google.android.gms.ads.internal.client.a.y(i10)));
    }

    public final void i(long j10, String str, String str2) {
        StringBuilder sbT = a5.a.t(str, " in ");
        sbT.append(f1.k.a(j10));
        sbT.append(", load key: ");
        sbT.append(this.f2517t);
        sbT.append(str2 != null ? ", ".concat(str2) : "");
        sbT.append(", thread: ");
        sbT.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbT.toString());
    }

    public final void j() {
        boolean zA;
        if (this.C.f1003a.containsKey(e.b.class)) {
            m();
        }
        p();
        e0 e0Var = new e0("Failed to load resource", new ArrayList(this.k));
        y yVar = this.f2522y;
        synchronized (yVar) {
            yVar.f2544z = e0Var;
        }
        synchronized (yVar) {
            try {
                yVar.k.a();
                if (yVar.D) {
                    yVar.g();
                } else {
                    if (yVar.f2534j.f2533j.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (yVar.A) {
                        throw new IllegalStateException("Already failed once");
                    }
                    yVar.A = true;
                    a0 a0Var = yVar.f2538t;
                    x xVar = yVar.f2534j;
                    xVar.getClass();
                    ArrayList arrayList = new ArrayList(xVar.f2533j);
                    yVar.e(arrayList.size() + 1);
                    ((u) yVar.o).d(yVar, a0Var, null);
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        w wVar = (w) obj;
                        wVar.b.execute(new v(yVar, wVar.f2532a, 0));
                    }
                    yVar.d();
                }
            } finally {
            }
        }
        l lVar = this.p;
        synchronized (lVar) {
            lVar.c = true;
            zA = lVar.a();
        }
        if (zA) {
            k();
        }
    }

    public final void k() {
        l lVar = this.p;
        synchronized (lVar) {
            lVar.b = false;
            lVar.f2511a = false;
            lVar.c = false;
        }
        h hVar = this.o;
        hVar.k = null;
        hVar.l = null;
        hVar.m = null;
        k kVar = this.f2513j;
        kVar.c = null;
        kVar.d = null;
        kVar.n = null;
        kVar.g = null;
        kVar.k = null;
        kVar.f2505i = null;
        kVar.o = null;
        kVar.f2506j = null;
        kVar.p = null;
        kVar.f2504a.clear();
        kVar.l = false;
        kVar.b.clear();
        kVar.m = false;
        this.L = false;
        this.f2514q = null;
        this.f2515r = null;
        this.f2521x = null;
        this.f2516s = null;
        this.f2517t = null;
        this.f2522y = null;
        this.O = 0;
        this.K = null;
        this.E = null;
        this.F = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.A = 0L;
        this.M = false;
        this.B = null;
        this.k.clear();
        this.n.release(this);
    }

    public final void l(int i10) {
        this.P = i10;
        y yVar = this.f2522y;
        (yVar.f2540v ? yVar.f2536r : yVar.f2535q).execute(this);
    }

    public final void m() {
        if (!this.C.f1003a.containsKey(e.b.class)) {
            throw new IllegalStateException("OverrideGlideThreadPriority experiment is not enabled.");
        }
        Supplier supplier = this.D;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException e) {
            this.D = null;
            if (Log.isLoggable("DecodeJob", 2)) {
                Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
            }
        }
    }

    public final void n() {
        this.E = Thread.currentThread();
        int i10 = f1.k.b;
        this.A = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.M && this.K != null && !(zB = this.K.b())) {
            this.O = h(this.O);
            this.K = g();
            if (this.O == 4) {
                l(2);
                return;
            }
        }
        if ((this.O == 6 || this.M) && !zB) {
            j();
        }
    }

    public final void o() {
        int iA = r.v.a(this.P);
        if (iA == 0) {
            this.O = h(1);
            this.K = g();
            n();
        } else if (iA == 1) {
            n();
        } else if (iA == 2) {
            f();
        } else {
            int i10 = this.P;
            throw new IllegalStateException("Unrecognized run reason: ".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "DECODE_DATA" : "SWITCH_TO_SOURCE_SERVICE" : "INITIALIZE"));
        }
    }

    public final void p() {
        this.l.a();
        if (this.L) {
            throw new IllegalStateException("Already notified", this.k.isEmpty() ? null : (Throwable) androidx.compose.ui.graphics.vector.a.g(this.k, 1));
        }
        this.L = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.J;
        try {
            try {
                if (this.M) {
                    j();
                    if (eVar != null) {
                        eVar.b();
                        return;
                    }
                    return;
                }
                o();
                if (eVar != null) {
                    eVar.b();
                }
            } catch (Throwable th) {
                if (eVar != null) {
                    eVar.b();
                }
                throw th;
            }
        } catch (e e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.M + ", stage: " + com.google.android.gms.ads.internal.client.a.y(this.O), th2);
            }
            if (this.O != 5) {
                this.k.add(th2);
                j();
            }
            if (!this.M) {
                throw th2;
            }
            throw th2;
        }
    }
}
