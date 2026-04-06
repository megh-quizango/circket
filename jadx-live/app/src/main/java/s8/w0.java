package s8;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3511j;
    public final k8.n k;
    public final u0 l;
    public final int m;
    public n8.f n;
    public i8.b o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3512q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3513r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3514s;

    public w0(z8.e eVar, k8.n nVar, int i10) {
        this.f3511j = eVar;
        this.k = nVar;
        this.m = i10;
        this.l = new u0(eVar, this, 1);
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        while (!this.f3512q) {
            if (!this.p) {
                boolean z10 = this.f3513r;
                try {
                    Object objPoll = this.n.poll();
                    boolean z11 = objPoll == null;
                    if (z10 && z11) {
                        this.f3512q = true;
                        this.f3511j.onComplete();
                        return;
                    }
                    if (!z11) {
                        try {
                            Object objApply = this.k.apply(objPoll);
                            m8.i.b(objApply, "The mapper returned a null ObservableSource");
                            g8.p pVar = (g8.p) objApply;
                            this.p = true;
                            pVar.subscribe(this.l);
                        } catch (Throwable th) {
                            ea.f0.b0(th);
                            dispose();
                            this.n.clear();
                            this.f3511j.onError(th);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    ea.f0.b0(th2);
                    dispose();
                    this.n.clear();
                    this.f3511j.onError(th2);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.n.clear();
    }

    @Override // i8.b
    public final void dispose() {
        this.f3512q = true;
        u0 u0Var = this.l;
        u0Var.getClass();
        l8.c.a(u0Var);
        this.o.dispose();
        if (getAndIncrement() == 0) {
            this.n.clear();
        }
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.f3513r) {
            return;
        }
        this.f3513r = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.f3513r) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.f3513r = true;
        dispose();
        this.f3511j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3513r) {
            return;
        }
        if (this.f3514s == 0) {
            this.n.offer(obj);
        }
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(3);
                if (iB == 1) {
                    this.f3514s = iB;
                    this.n = bVar2;
                    this.f3513r = true;
                    this.f3511j.onSubscribe(this);
                    a();
                    return;
                }
                if (iB == 2) {
                    this.f3514s = iB;
                    this.n = bVar2;
                    this.f3511j.onSubscribe(this);
                    return;
                }
            }
            this.n = new u8.d(this.m);
            this.f3511j.onSubscribe(this);
        }
    }
}
