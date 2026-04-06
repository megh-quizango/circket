package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z2 extends o8.b implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3575j;
    public final k8.n l;
    public final boolean m;
    public i8.b o;
    public volatile boolean p;
    public final x8.c k = new x8.c();
    public final i8.a n = new i8.a();

    public z2(g8.r rVar, k8.n nVar, boolean z10) {
        this.f3575j = rVar;
        this.l = nVar;
        this.m = z10;
        lazySet(1);
    }

    @Override // n8.c
    public final int b(int i10) {
        return 2;
    }

    @Override // n8.f
    public final void clear() {
    }

    @Override // i8.b
    public final void dispose() {
        this.p = true;
        this.o.dispose();
        this.n.dispose();
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return true;
    }

    @Override // g8.r
    public final void onComplete() {
        if (decrementAndGet() == 0) {
            x8.c cVar = this.k;
            cVar.getClass();
            Throwable thB = x8.h.b(cVar);
            g8.r rVar = this.f3575j;
            if (thB != null) {
                rVar.onError(thB);
            } else {
                rVar.onComplete();
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        x8.c cVar = this.k;
        cVar.getClass();
        if (!x8.h.a(cVar, th)) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        boolean z10 = this.m;
        g8.r rVar = this.f3575j;
        if (z10) {
            if (decrementAndGet() == 0) {
                cVar.getClass();
                rVar.onError(x8.h.b(cVar));
                return;
            }
            return;
        }
        dispose();
        if (getAndSet(0) > 0) {
            cVar.getClass();
            rVar.onError(x8.h.b(cVar));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        try {
            Object objApply = this.l.apply(obj);
            m8.i.b(objApply, "The mapper returned a null CompletableSource");
            g8.d dVar = (g8.d) objApply;
            getAndIncrement();
            y2 y2Var = new y2(this, 0);
            if (this.p || !this.n.a(y2Var)) {
                return;
            }
            ((g8.b) dVar).b(y2Var);
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.o.dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3575j.onSubscribe(this);
        }
    }

    @Override // n8.f
    public final Object poll() {
        return null;
    }
}
