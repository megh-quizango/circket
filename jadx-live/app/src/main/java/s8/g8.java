package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g8 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f8 f3331t;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3332j;
    public final k8.n k;
    public final int l;
    public final boolean m;
    public volatile boolean o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i8.b f3333q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f3335s;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicReference f3334r = new AtomicReference();
    public final x8.c n = new x8.c();

    static {
        f8 f8Var = new f8(null, -1L, 1);
        f3331t = f8Var;
        l8.c.a(f8Var);
    }

    public g8(int i10, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3332j = rVar;
        this.k = nVar;
        this.l = i10;
        this.m = z10;
    }

    public final void a() {
        f8 f8Var;
        AtomicReference atomicReference = this.f3334r;
        f8 f8Var2 = (f8) atomicReference.get();
        f8 f8Var3 = f3331t;
        if (f8Var2 == f8Var3 || (f8Var = (f8) atomicReference.getAndSet(f8Var3)) == f8Var3 || f8Var == null) {
            return;
        }
        l8.c.a(f8Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.g8.b():void");
    }

    @Override // i8.b
    public final void dispose() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.f3333q.dispose();
        a();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o) {
            return;
        }
        this.o = true;
        b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (!this.o) {
            x8.c cVar = this.n;
            cVar.getClass();
            if (x8.h.a(cVar, th)) {
                if (!this.m) {
                    a();
                }
                this.o = true;
                b();
                return;
            }
        }
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        long j10 = this.f3335s + 1;
        this.f3335s = j10;
        f8 f8Var = (f8) this.f3334r.get();
        if (f8Var != null) {
            l8.c.a(f8Var);
        }
        try {
            Object objApply = this.k.apply(obj);
            m8.i.b(objApply, "The ObservableSource returned is null");
            g8.p pVar = (g8.p) objApply;
            f8 f8Var2 = new f8(this, j10, this.l);
            while (true) {
                f8 f8Var3 = (f8) this.f3334r.get();
                if (f8Var3 == f3331t) {
                    return;
                }
                AtomicReference atomicReference = this.f3334r;
                while (!atomicReference.compareAndSet(f8Var3, f8Var2)) {
                    if (atomicReference.get() != f8Var3) {
                        break;
                    }
                }
                pVar.subscribe(f8Var2);
                return;
            }
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.f3333q.dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3333q, bVar)) {
            this.f3333q = bVar;
            this.f3332j.onSubscribe(this);
        }
    }
}
