package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends AtomicInteger implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3460j;
    public final k8.n k;
    public final r0[] l;
    public Object[] m;
    public final u8.d n;
    public final boolean o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3461q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final x8.c f3462r = new x8.c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3463s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3464t;

    public s0(int i10, int i11, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3460j = rVar;
        this.k = nVar;
        this.o = z10;
        this.m = new Object[i10];
        r0[] r0VarArr = new r0[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            r0VarArr[i12] = new r0(this, i12);
        }
        this.l = r0VarArr;
        this.n = new u8.d(i11);
    }

    public final void a() {
        for (r0 r0Var : this.l) {
            r0Var.getClass();
            l8.c.a(r0Var);
        }
    }

    public final void b(u8.d dVar) {
        synchronized (this) {
            this.m = null;
        }
        dVar.clear();
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        u8.d dVar = this.n;
        g8.r rVar = this.f3460j;
        boolean z10 = this.o;
        int iAddAndGet = 1;
        while (!this.p) {
            if (!z10 && this.f3462r.get() != null) {
                a();
                b(dVar);
                x8.c cVar = this.f3462r;
                cVar.getClass();
                rVar.onError(x8.h.b(cVar));
                return;
            }
            boolean z11 = this.f3461q;
            Object[] objArr = (Object[]) dVar.poll();
            boolean z12 = objArr == null;
            if (z11 && z12) {
                b(dVar);
                x8.c cVar2 = this.f3462r;
                cVar2.getClass();
                Throwable thB = x8.h.b(cVar2);
                if (thB == null) {
                    rVar.onComplete();
                    return;
                } else {
                    rVar.onError(thB);
                    return;
                }
            }
            if (z12) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.k.apply(objArr);
                    m8.i.b(objApply, "The combiner returned a null value");
                    rVar.onNext(objApply);
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    x8.c cVar3 = this.f3462r;
                    cVar3.getClass();
                    x8.h.a(cVar3, th);
                    a();
                    b(dVar);
                    x8.c cVar4 = this.f3462r;
                    cVar4.getClass();
                    rVar.onError(x8.h.b(cVar4));
                    return;
                }
            }
        }
        b(dVar);
    }

    @Override // i8.b
    public final void dispose() {
        if (this.p) {
            return;
        }
        this.p = true;
        a();
        if (getAndIncrement() == 0) {
            b(this.n);
        }
    }
}
