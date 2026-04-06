package ja;

import ea.f0;
import ea.g2;
import ea.h0;
import ea.k0;
import ea.r0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends ea.y implements k0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater p = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k0 f2429j;
    public final ea.y k;
    public final int l;
    public final String m;
    public final m n;
    public final Object o;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Runnable f2430j;

        public a(Runnable runnable) {
            this.f2430j = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f2430j.run();
                } catch (Throwable th) {
                    f0.F(i9.k.f2339j, th);
                }
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.p;
                h hVar = h.this;
                Runnable runnableG = hVar.g();
                ea.y yVar = hVar.k;
                if (runnableG == null) {
                    return;
                }
                this.f2430j = runnableG;
                i10++;
                if (i10 >= 16 && yVar.isDispatchNeeded(hVar)) {
                    yVar.dispatch(hVar, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(ea.y yVar, int i10, String str) {
        k0 k0Var = yVar instanceof k0 ? (k0) yVar : null;
        this.f2429j = k0Var == null ? h0.f1944a : k0Var;
        this.k = yVar;
        this.l = i10;
        this.m = str;
        this.n = new m(false);
        this.o = new Object();
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        Runnable runnableG;
        this.n.a(runnable);
        if (p.get(this) >= this.l || !h() || (runnableG = g()) == null) {
            return;
        }
        this.k.dispatch(this, new a(runnableG));
    }

    @Override // ea.y
    public final void dispatchYield(i9.j jVar, Runnable runnable) {
        Runnable runnableG;
        this.n.a(runnable);
        if (p.get(this) >= this.l || !h() || (runnableG = g()) == null) {
            return;
        }
        this.k.dispatchYield(this, new a(runnableG));
    }

    @Override // ea.k0
    public final void e(long j10, ea.k kVar) {
        this.f2429j.e(j10, kVar);
    }

    @Override // ea.k0
    public final r0 f(long j10, g2 g2Var, i9.j jVar) {
        return this.f2429j.f(j10, g2Var, jVar);
    }

    public final Runnable g() {
        while (true) {
            Runnable runnable = (Runnable) this.n.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.n.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean h() {
        synchronized (this.o) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p;
            if (atomicIntegerFieldUpdater.get(this) >= this.l) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // ea.y
    public final ea.y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return i10 >= this.l ? str != null ? new r(this, str) : this : super.limitedParallelism(i10, str);
    }

    @Override // ea.y
    public final String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.k);
        sb.append(".limitedParallelism(");
        return a5.a.m(sb, this.l, ')');
    }
}
