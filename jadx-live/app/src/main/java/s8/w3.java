package s8;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends AtomicInteger implements i8.b, x3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3527j;
    public final g8.r k;
    public final u8.d l;
    public final i8.a m;
    public final LinkedHashMap n;
    public final LinkedHashMap o;
    public final AtomicReference p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k8.n f3528q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final k8.n f3529r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final k8.c f3530s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicInteger f3531t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3532u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3533v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f3534w;

    public w3(g8.r rVar, k8.n nVar, k8.n nVar2, k8.c cVar, int i10) {
        this.f3527j = i10;
        switch (i10) {
            case 1:
                this.k = rVar;
                this.m = new i8.a();
                this.l = new u8.d(g8.l.bufferSize());
                this.n = new LinkedHashMap();
                this.o = new LinkedHashMap();
                this.p = new AtomicReference();
                this.f3528q = nVar;
                this.f3529r = nVar2;
                this.f3530s = cVar;
                this.f3531t = new AtomicInteger(2);
                break;
            default:
                this.k = rVar;
                this.m = new i8.a();
                this.l = new u8.d(g8.l.bufferSize());
                this.n = new LinkedHashMap();
                this.o = new LinkedHashMap();
                this.p = new AtomicReference();
                this.f3528q = nVar;
                this.f3529r = nVar2;
                this.f3530s = cVar;
                this.f3531t = new AtomicInteger(2);
                break;
        }
    }

    @Override // s8.x3
    public final void a(boolean z10, y3 y3Var) {
        switch (this.f3527j) {
            case 0:
                synchronized (this) {
                    try {
                        this.l.a(z10 ? 3 : 4, y3Var);
                    } finally {
                    }
                    break;
                }
                f();
                return;
            default:
                synchronized (this) {
                    try {
                        this.l.a(z10 ? 3 : 4, y3Var);
                    } finally {
                    }
                    break;
                }
                f();
                return;
        }
    }

    @Override // s8.x3
    public final void b(Throwable th) {
        switch (this.f3527j) {
            case 0:
                if (!x8.h.a(this.p, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    this.f3531t.decrementAndGet();
                    f();
                }
                break;
            default:
                if (!x8.h.a(this.p, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    this.f3531t.decrementAndGet();
                    f();
                }
                break;
        }
    }

    @Override // s8.x3
    public final void c(Throwable th) {
        switch (this.f3527j) {
            case 0:
                if (!x8.h.a(this.p, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    f();
                }
                break;
            default:
                if (!x8.h.a(this.p, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    f();
                }
                break;
        }
    }

    @Override // s8.x3
    public final void d(z3 z3Var) {
        switch (this.f3527j) {
            case 0:
                this.m.c(z3Var);
                this.f3531t.decrementAndGet();
                f();
                break;
            default:
                this.m.c(z3Var);
                this.f3531t.decrementAndGet();
                f();
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3527j) {
            case 0:
                if (!this.f3534w) {
                    this.f3534w = true;
                    this.m.dispose();
                    if (getAndIncrement() == 0) {
                        this.l.clear();
                    }
                    break;
                }
                break;
            default:
                if (!this.f3534w) {
                    this.f3534w = true;
                    this.m.dispose();
                    if (getAndIncrement() == 0) {
                        this.l.clear();
                    }
                }
                break;
        }
    }

    @Override // s8.x3
    public final void e(Object obj, boolean z10) {
        switch (this.f3527j) {
            case 0:
                synchronized (this) {
                    try {
                        this.l.a(z10 ? 1 : 2, obj);
                    } finally {
                    }
                    break;
                }
                f();
                return;
            default:
                synchronized (this) {
                    try {
                        this.l.a(z10 ? 1 : 2, obj);
                    } finally {
                    }
                    break;
                }
                f();
                return;
        }
    }

    public final void f() {
        switch (this.f3527j) {
            case 0:
                if (getAndIncrement() == 0) {
                    u8.d dVar = this.l;
                    g8.r rVar = this.k;
                    int iAddAndGet = 1;
                    while (!this.f3534w) {
                        if (((Throwable) this.p.get()) != null) {
                            dVar.clear();
                            this.m.dispose();
                            g(rVar);
                            break;
                        } else {
                            boolean z10 = this.f3531t.get() == 0;
                            Integer num = (Integer) dVar.poll();
                            boolean z11 = num == null;
                            if (z10 && z11) {
                                Iterator it = this.n.values().iterator();
                                while (it.hasNext()) {
                                    ((c9.f) it.next()).onComplete();
                                }
                                this.n.clear();
                                this.o.clear();
                                this.m.dispose();
                                rVar.onComplete();
                                break;
                            } else if (z11) {
                                iAddAndGet = addAndGet(-iAddAndGet);
                                if (iAddAndGet == 0) {
                                    break;
                                }
                            } else {
                                Object objPoll = dVar.poll();
                                if (num == 1) {
                                    c9.f fVar = new c9.f(g8.l.bufferSize());
                                    int i10 = this.f3532u;
                                    this.f3532u = i10 + 1;
                                    this.n.put(Integer.valueOf(i10), fVar);
                                    try {
                                        Object objApply = this.f3528q.apply(objPoll);
                                        m8.i.b(objApply, "The leftEnd returned a null ObservableSource");
                                        g8.p pVar = (g8.p) objApply;
                                        y3 y3Var = new y3(this, true, i10);
                                        this.m.a(y3Var);
                                        pVar.subscribe(y3Var);
                                        if (((Throwable) this.p.get()) != null) {
                                            dVar.clear();
                                            this.m.dispose();
                                            g(rVar);
                                            break;
                                        } else {
                                            try {
                                                Object objApply2 = this.f3530s.apply(objPoll, fVar);
                                                m8.i.b(objApply2, "The resultSelector returned a null value");
                                                rVar.onNext(objApply2);
                                                Iterator it2 = this.o.values().iterator();
                                                while (it2.hasNext()) {
                                                    fVar.onNext(it2.next());
                                                }
                                            } catch (Throwable th) {
                                                h(th, rVar, dVar);
                                                return;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        h(th2, rVar, dVar);
                                        return;
                                    }
                                } else if (num == 2) {
                                    int i11 = this.f3533v;
                                    this.f3533v = i11 + 1;
                                    this.o.put(Integer.valueOf(i11), objPoll);
                                    try {
                                        Object objApply3 = this.f3529r.apply(objPoll);
                                        m8.i.b(objApply3, "The rightEnd returned a null ObservableSource");
                                        g8.p pVar2 = (g8.p) objApply3;
                                        y3 y3Var2 = new y3(this, false, i11);
                                        this.m.a(y3Var2);
                                        pVar2.subscribe(y3Var2);
                                        if (((Throwable) this.p.get()) != null) {
                                            dVar.clear();
                                            this.m.dispose();
                                            g(rVar);
                                        } else {
                                            Iterator it3 = this.n.values().iterator();
                                            while (it3.hasNext()) {
                                                ((c9.f) it3.next()).onNext(objPoll);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        h(th3, rVar, dVar);
                                        return;
                                    }
                                    break;
                                } else if (num == 3) {
                                    y3 y3Var3 = (y3) objPoll;
                                    c9.f fVar2 = (c9.f) this.n.remove(Integer.valueOf(y3Var3.l));
                                    this.m.b(y3Var3);
                                    if (fVar2 != null) {
                                        fVar2.onComplete();
                                    }
                                } else if (num == 4) {
                                    y3 y3Var4 = (y3) objPoll;
                                    this.o.remove(Integer.valueOf(y3Var4.l));
                                    this.m.b(y3Var4);
                                }
                            }
                        }
                    }
                    dVar.clear();
                    break;
                }
                break;
            default:
                if (getAndIncrement() == 0) {
                    u8.d dVar2 = this.l;
                    g8.r rVar2 = this.k;
                    int iAddAndGet2 = 1;
                    while (!this.f3534w) {
                        if (((Throwable) this.p.get()) != null) {
                            dVar2.clear();
                            this.m.dispose();
                            g(rVar2);
                            break;
                        } else {
                            boolean z12 = this.f3531t.get() == 0;
                            Integer num2 = (Integer) dVar2.poll();
                            boolean z13 = num2 == null;
                            if (z12 && z13) {
                                this.n.clear();
                                this.o.clear();
                                this.m.dispose();
                                rVar2.onComplete();
                                break;
                            } else if (z13) {
                                iAddAndGet2 = addAndGet(-iAddAndGet2);
                                if (iAddAndGet2 == 0) {
                                    break;
                                }
                            } else {
                                Object objPoll2 = dVar2.poll();
                                if (num2 == 1) {
                                    int i12 = this.f3532u;
                                    this.f3532u = i12 + 1;
                                    this.n.put(Integer.valueOf(i12), objPoll2);
                                    try {
                                        Object objApply4 = this.f3528q.apply(objPoll2);
                                        m8.i.b(objApply4, "The leftEnd returned a null ObservableSource");
                                        g8.p pVar3 = (g8.p) objApply4;
                                        y3 y3Var5 = new y3(this, true, i12);
                                        this.m.a(y3Var5);
                                        pVar3.subscribe(y3Var5);
                                        if (((Throwable) this.p.get()) != null) {
                                            dVar2.clear();
                                            this.m.dispose();
                                            g(rVar2);
                                            break;
                                        } else {
                                            Iterator it4 = this.o.values().iterator();
                                            while (it4.hasNext()) {
                                                try {
                                                    Object objApply5 = this.f3530s.apply(objPoll2, it4.next());
                                                    m8.i.b(objApply5, "The resultSelector returned a null value");
                                                    rVar2.onNext(objApply5);
                                                } catch (Throwable th4) {
                                                    h(th4, rVar2, dVar2);
                                                    return;
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        h(th5, rVar2, dVar2);
                                        return;
                                    }
                                } else if (num2 == 2) {
                                    int i13 = this.f3533v;
                                    this.f3533v = i13 + 1;
                                    this.o.put(Integer.valueOf(i13), objPoll2);
                                    try {
                                        Object objApply6 = this.f3529r.apply(objPoll2);
                                        m8.i.b(objApply6, "The rightEnd returned a null ObservableSource");
                                        g8.p pVar4 = (g8.p) objApply6;
                                        y3 y3Var6 = new y3(this, false, i13);
                                        this.m.a(y3Var6);
                                        pVar4.subscribe(y3Var6);
                                        if (((Throwable) this.p.get()) != null) {
                                            dVar2.clear();
                                            this.m.dispose();
                                            g(rVar2);
                                            break;
                                        } else {
                                            Iterator it5 = this.n.values().iterator();
                                            while (it5.hasNext()) {
                                                try {
                                                    Object objApply7 = this.f3530s.apply(it5.next(), objPoll2);
                                                    m8.i.b(objApply7, "The resultSelector returned a null value");
                                                    rVar2.onNext(objApply7);
                                                } catch (Throwable th6) {
                                                    h(th6, rVar2, dVar2);
                                                    return;
                                                }
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        h(th7, rVar2, dVar2);
                                    }
                                } else if (num2 == 3) {
                                    y3 y3Var7 = (y3) objPoll2;
                                    this.n.remove(Integer.valueOf(y3Var7.l));
                                    this.m.b(y3Var7);
                                } else {
                                    y3 y3Var8 = (y3) objPoll2;
                                    this.o.remove(Integer.valueOf(y3Var8.l));
                                    this.m.b(y3Var8);
                                }
                            }
                        }
                    }
                    dVar2.clear();
                    break;
                }
                break;
        }
    }

    public final void g(g8.r rVar) {
        switch (this.f3527j) {
            case 0:
                Throwable thB = x8.h.b(this.p);
                LinkedHashMap linkedHashMap = this.n;
                Iterator it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    ((c9.f) it.next()).onError(thB);
                }
                linkedHashMap.clear();
                this.o.clear();
                rVar.onError(thB);
                break;
            default:
                Throwable thB2 = x8.h.b(this.p);
                this.n.clear();
                this.o.clear();
                rVar.onError(thB2);
                break;
        }
    }

    public final void h(Throwable th, g8.r rVar, u8.d dVar) {
        switch (this.f3527j) {
            case 0:
                ea.f0.b0(th);
                x8.h.a(this.p, th);
                dVar.clear();
                this.m.dispose();
                g(rVar);
                break;
            default:
                ea.f0.b0(th);
                x8.h.a(this.p, th);
                dVar.clear();
                this.m.dispose();
                g(rVar);
                break;
        }
    }
}
