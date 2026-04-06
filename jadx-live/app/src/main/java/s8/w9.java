package s8;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w9 extends o8.p implements i8.b {
    public final g8.p p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k8.n f3537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f3538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i8.a f3539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i8.b f3540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicReference f3541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f3542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AtomicLong f3543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f3544x;

    public w9(z8.e eVar, g8.p pVar, k8.n nVar, int i10) {
        super(eVar, new u8.b());
        this.f3541u = new AtomicReference();
        AtomicLong atomicLong = new AtomicLong();
        this.f3543w = atomicLong;
        this.f3544x = new AtomicBoolean();
        this.p = pVar;
        this.f3537q = nVar;
        this.f3538r = i10;
        this.f3539s = new i8.a();
        this.f3542v = new ArrayList();
        atomicLong.lazySet(1L);
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3544x.compareAndSet(false, true)) {
            l8.c.a(this.f3541u);
            if (this.f3543w.decrementAndGet() == 0) {
                this.f3540t.dispose();
            }
        }
    }

    @Override // o8.p
    public final void l0(g8.r rVar, Object obj) {
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.n) {
            return;
        }
        this.n = true;
        if (m0()) {
            q0();
        }
        if (this.f3543w.decrementAndGet() == 0) {
            this.f3539s.dispose();
        }
        this.k.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.n) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.o = th;
        this.n = true;
        if (m0()) {
            q0();
        }
        if (this.f3543w.decrementAndGet() == 0) {
            this.f3539s.dispose();
        }
        this.k.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (n0()) {
            ArrayList arrayList = this.f3542v;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj2 = arrayList.get(i10);
                i10++;
                ((c9.f) obj2).onNext(obj);
            }
            if (this.f2764j.addAndGet(-1) == 0) {
                return;
            }
        } else {
            this.l.offer(obj);
            if (!m0()) {
                return;
            }
        }
        q0();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        AtomicReference atomicReference;
        if (l8.c.f(this.f3540t, bVar)) {
            this.f3540t = bVar;
            this.k.onSubscribe(this);
            if (this.f3544x.get()) {
                return;
            }
            e0 e0Var = new e0(this, 1);
            do {
                atomicReference = this.f3541u;
                if (atomicReference.compareAndSet(null, e0Var)) {
                    this.p.subscribe(e0Var);
                    return;
                }
            } while (atomicReference.get() == null);
        }
    }

    public final void q0() {
        u8.b bVar = (u8.b) this.l;
        g8.r rVar = this.k;
        ArrayList arrayList = this.f3542v;
        int iAddAndGet = 1;
        while (true) {
            boolean z10 = this.n;
            Object objPoll = bVar.poll();
            int i10 = 0;
            boolean z11 = objPoll == null;
            if (z10 && z11) {
                this.f3539s.dispose();
                l8.c.a(this.f3541u);
                Throwable th = this.o;
                if (th != null) {
                    int size = arrayList.size();
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((c9.f) obj).onError(th);
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((c9.f) obj2).onComplete();
                    }
                }
                arrayList.clear();
                return;
            }
            if (z11) {
                iAddAndGet = this.f2764j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (objPoll instanceof x9) {
                x9 x9Var = (x9) objPoll;
                c9.f fVar = x9Var.f3554a;
                if (fVar != null) {
                    if (arrayList.remove(fVar)) {
                        x9Var.f3554a.onComplete();
                        if (this.f3543w.decrementAndGet() == 0) {
                            this.f3539s.dispose();
                            l8.c.a(this.f3541u);
                            return;
                        }
                    } else {
                        continue;
                    }
                } else if (!this.f3544x.get()) {
                    c9.f fVar2 = new c9.f(this.f3538r);
                    arrayList.add(fVar2);
                    rVar.onNext(fVar2);
                    try {
                        Object objApply = this.f3537q.apply(x9Var.b);
                        m8.i.b(objApply, "The ObservableSource supplied is null");
                        g8.p pVar = (g8.p) objApply;
                        v9 v9Var = new v9(this, fVar2);
                        if (this.f3539s.a(v9Var)) {
                            this.f3543w.getAndIncrement();
                            pVar.subscribe(v9Var);
                        }
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        this.f3544x.set(true);
                        rVar.onError(th2);
                    }
                }
            } else {
                int size3 = arrayList.size();
                while (i10 < size3) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    ((c9.f) obj3).onNext(objPoll);
                }
            }
        }
    }
}
