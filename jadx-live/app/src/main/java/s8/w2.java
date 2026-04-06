package s8;

import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w2 extends AtomicInteger implements i8.b, g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3517j;
    public final k8.n k;
    public final boolean l;
    public final int m;
    public final int n;
    public volatile n8.e o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final x8.c f3518q = new x8.c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReference f3520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i8.b f3521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f3523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayDeque f3525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3526y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final v2[] f3516z = new v2[0];
    public static final v2[] A = new v2[0];

    public w2(int i10, int i11, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3517j = rVar;
        this.k = nVar;
        this.l = z10;
        this.m = i10;
        this.n = i11;
        if (i10 != Integer.MAX_VALUE) {
            this.f3525x = new ArrayDeque(i10);
        }
        this.f3520s = new AtomicReference(f3516z);
    }

    public final boolean a() {
        if (!this.f3519r) {
            Throwable th = (Throwable) this.f3518q.get();
            if (this.l || th == null) {
                return false;
            }
            b();
            x8.c cVar = this.f3518q;
            cVar.getClass();
            Throwable thB = x8.h.b(cVar);
            if (thB != x8.h.f3991a) {
                this.f3517j.onError(thB);
            }
        }
        return true;
    }

    public final boolean b() {
        v2[] v2VarArr;
        this.f3521t.dispose();
        AtomicReference atomicReference = this.f3520s;
        v2[] v2VarArr2 = (v2[]) atomicReference.get();
        v2[] v2VarArr3 = A;
        if (v2VarArr2 == v2VarArr3 || (v2VarArr = (v2[]) atomicReference.getAndSet(v2VarArr3)) == v2VarArr3) {
            return false;
        }
        for (v2 v2Var : v2VarArr) {
            v2Var.getClass();
            l8.c.a(v2Var);
        }
        return true;
    }

    public final void c() {
        if (getAndIncrement() == 0) {
            d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107 A[PHI: r4
  0x0107: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:76:0x00e6, B:88:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.w2.d():void");
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3519r) {
            return;
        }
        this.f3519r = true;
        if (b()) {
            x8.c cVar = this.f3518q;
            cVar.getClass();
            Throwable thB = x8.h.b(cVar);
            if (thB == null || thB == x8.h.f3991a) {
                return;
            }
            com.bumptech.glide.d.d0(thB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(v2 v2Var) {
        v2[] v2VarArr;
        while (true) {
            AtomicReference atomicReference = this.f3520s;
            v2[] v2VarArr2 = (v2[]) atomicReference.get();
            int length = v2VarArr2.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (v2VarArr2[i10] == v2Var) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                v2VarArr = f3516z;
            } else {
                v2[] v2VarArr3 = new v2[length - 1];
                System.arraycopy(v2VarArr2, 0, v2VarArr3, 0, i10);
                System.arraycopy(v2VarArr2, i10 + 1, v2VarArr3, i10, (length - i10) - 1);
                v2VarArr = v2VarArr3;
            }
            while (!atomicReference.compareAndSet(v2VarArr2, v2VarArr)) {
                if (atomicReference.get() != v2VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(g8.p pVar) {
        boolean z10;
        do {
            z10 = false;
            if (!(pVar instanceof Callable)) {
                long j10 = this.f3522u;
                this.f3522u = 1 + j10;
                v2 v2Var = new v2(this, j10);
                AtomicReference atomicReference = this.f3520s;
                while (true) {
                    v2[] v2VarArr = (v2[]) atomicReference.get();
                    if (v2VarArr == A) {
                        l8.c.a(v2Var);
                        return;
                    }
                    int length = v2VarArr.length;
                    v2[] v2VarArr2 = new v2[length + 1];
                    System.arraycopy(v2VarArr, 0, v2VarArr2, 0, length);
                    v2VarArr2[length] = v2Var;
                    while (!atomicReference.compareAndSet(v2VarArr, v2VarArr2)) {
                        if (atomicReference.get() != v2VarArr) {
                            break;
                        }
                    }
                    pVar.subscribe(v2Var);
                    return;
                }
            }
            try {
                Object objCall = ((Callable) pVar).call();
                if (objCall != null) {
                    if (get() == 0 && compareAndSet(0, 1)) {
                        this.f3517j.onNext(objCall);
                        if (decrementAndGet() != 0) {
                            d();
                        }
                    } else {
                        n8.e dVar = this.o;
                        if (dVar == null) {
                            dVar = this.m == Integer.MAX_VALUE ? new u8.d(this.n) : new u8.c(this.m);
                            this.o = dVar;
                        }
                        if (dVar.offer(objCall)) {
                            if (getAndIncrement() != 0) {
                                return;
                            }
                            d();
                        } else {
                            onError(new IllegalStateException("Scalar queue full?!"));
                        }
                    }
                }
            } catch (Throwable th) {
                ea.f0.b0(th);
                x8.c cVar = this.f3518q;
                cVar.getClass();
                x8.h.a(cVar, th);
                c();
            }
            if (this.m == Integer.MAX_VALUE) {
                return;
            }
            synchronized (this) {
                try {
                    pVar = (g8.p) this.f3525x.poll();
                    if (pVar == null) {
                        this.f3526y--;
                        z10 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (!z10);
        c();
    }

    public final void g(int i10) {
        while (true) {
            int i11 = i10 - 1;
            if (i10 == 0) {
                return;
            }
            synchronized (this) {
                try {
                    g8.p pVar = (g8.p) this.f3525x.poll();
                    if (pVar == null) {
                        this.f3526y--;
                    } else {
                        f(pVar);
                    }
                } finally {
                }
            }
            i10 = i11;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.p) {
            return;
        }
        this.p = true;
        c();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.p) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        x8.c cVar = this.f3518q;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.p = true;
            c();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.p) {
            return;
        }
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The mapper returned a null ObservableSource");
            g8.p pVar = (g8.p) objApply;
            if (this.m != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i10 = this.f3526y;
                        if (i10 == this.m) {
                            this.f3525x.offer(pVar);
                            return;
                        }
                        this.f3526y = i10 + 1;
                    } finally {
                    }
                }
            }
            f(pVar);
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.f3521t.dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3521t, bVar)) {
            this.f3521t = bVar;
            this.f3517j.onSubscribe(this);
        }
    }
}
