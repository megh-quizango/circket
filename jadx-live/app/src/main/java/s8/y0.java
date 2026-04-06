package s8;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends AtomicInteger implements g8.r, i8.b, o8.n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3561j;
    public final k8.n k;
    public final int l;
    public final int m;
    public final x8.f n;
    public final x8.c o = new x8.c();
    public final ArrayDeque p = new ArrayDeque();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n8.f f3562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i8.b f3563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f3566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public o8.m f3567v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3568w;

    public y0(int i10, int i11, g8.r rVar, k8.n nVar, x8.f fVar) {
        this.f3561j = rVar;
        this.k = nVar;
        this.l = i10;
        this.m = i11;
        this.n = fVar;
    }

    public final void a() {
        o8.m mVar = this.f3567v;
        if (mVar != null) {
            l8.c.a(mVar);
        }
        while (true) {
            o8.m mVar2 = (o8.m) this.p.poll();
            if (mVar2 == null) {
                return;
            } else {
                l8.c.a(mVar2);
            }
        }
    }

    public final void b() {
        Object objPoll;
        boolean z10;
        x8.f fVar = x8.f.f3990j;
        if (getAndIncrement() != 0) {
            return;
        }
        n8.f fVar2 = this.f3562q;
        ArrayDeque arrayDeque = this.p;
        g8.r rVar = this.f3561j;
        x8.f fVar3 = this.n;
        int iAddAndGet = 1;
        while (true) {
            int i10 = this.f3568w;
            while (i10 != this.l) {
                if (this.f3566u) {
                    fVar2.clear();
                    a();
                    return;
                }
                if (fVar3 == fVar && ((Throwable) this.o.get()) != null) {
                    fVar2.clear();
                    a();
                    x8.c cVar = this.o;
                    cVar.getClass();
                    rVar.onError(x8.h.b(cVar));
                    return;
                }
                try {
                    Object objPoll2 = fVar2.poll();
                    if (objPoll2 == null) {
                        break;
                    }
                    Object objApply = this.k.apply(objPoll2);
                    m8.i.b(objApply, "The mapper returned a null ObservableSource");
                    g8.p pVar = (g8.p) objApply;
                    o8.m mVar = new o8.m(this, this.m);
                    arrayDeque.offer(mVar);
                    pVar.subscribe(mVar);
                    i10++;
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    this.f3563r.dispose();
                    fVar2.clear();
                    a();
                    x8.c cVar2 = this.o;
                    cVar2.getClass();
                    x8.h.a(cVar2, th);
                    x8.c cVar3 = this.o;
                    cVar3.getClass();
                    rVar.onError(x8.h.b(cVar3));
                    return;
                }
            }
            this.f3568w = i10;
            if (this.f3566u) {
                fVar2.clear();
                a();
                return;
            }
            if (fVar3 == fVar && ((Throwable) this.o.get()) != null) {
                fVar2.clear();
                a();
                x8.c cVar4 = this.o;
                cVar4.getClass();
                rVar.onError(x8.h.b(cVar4));
                return;
            }
            o8.m mVar2 = this.f3567v;
            if (mVar2 == null) {
                if (fVar3 == x8.f.k && ((Throwable) this.o.get()) != null) {
                    fVar2.clear();
                    a();
                    x8.c cVar5 = this.o;
                    cVar5.getClass();
                    rVar.onError(x8.h.b(cVar5));
                    return;
                }
                boolean z11 = this.f3564s;
                o8.m mVar3 = (o8.m) arrayDeque.poll();
                boolean z12 = mVar3 == null;
                if (z11 && z12) {
                    if (((Throwable) this.o.get()) == null) {
                        rVar.onComplete();
                        return;
                    }
                    fVar2.clear();
                    a();
                    x8.c cVar6 = this.o;
                    cVar6.getClass();
                    rVar.onError(x8.h.b(cVar6));
                    return;
                }
                if (!z12) {
                    this.f3567v = mVar3;
                }
                mVar2 = mVar3;
            }
            if (mVar2 != null) {
                n8.f fVar4 = mVar2.l;
                while (!this.f3566u) {
                    boolean z13 = mVar2.m;
                    if (fVar3 == fVar && ((Throwable) this.o.get()) != null) {
                        fVar2.clear();
                        a();
                        x8.c cVar7 = this.o;
                        cVar7.getClass();
                        rVar.onError(x8.h.b(cVar7));
                        return;
                    }
                    try {
                        objPoll = fVar4.poll();
                        z10 = objPoll == null;
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        x8.c cVar8 = this.o;
                        cVar8.getClass();
                        x8.h.a(cVar8, th2);
                        this.f3567v = null;
                        this.f3568w--;
                    }
                    if (z13 && z10) {
                        this.f3567v = null;
                        this.f3568w--;
                    } else if (!z10) {
                        rVar.onNext(objPoll);
                    }
                }
                fVar2.clear();
                a();
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3566u) {
            return;
        }
        this.f3566u = true;
        this.f3563r.dispose();
        if (getAndIncrement() == 0) {
            do {
                this.f3562q.clear();
                a();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3564s = true;
        b();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.o;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.f3564s = true;
            b();
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3565t == 0) {
            this.f3562q.offer(obj);
        }
        b();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3563r, bVar)) {
            this.f3563r = bVar;
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(3);
                if (iB == 1) {
                    this.f3565t = iB;
                    this.f3562q = bVar2;
                    this.f3564s = true;
                    this.f3561j.onSubscribe(this);
                    b();
                    return;
                }
                if (iB == 2) {
                    this.f3565t = iB;
                    this.f3562q = bVar2;
                    this.f3561j.onSubscribe(this);
                    return;
                }
            }
            this.f3562q = new u8.d(this.m);
            this.f3561j.onSubscribe(this);
        }
    }
}
