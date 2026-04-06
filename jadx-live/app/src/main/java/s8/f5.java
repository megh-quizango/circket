package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f5 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3306j;
    public final k8.n k;
    public final boolean l;
    public final l8.g m = new l8.g();
    public boolean n;
    public boolean o;

    public f5(g8.r rVar, k8.n nVar, boolean z10) {
        this.f3306j = rVar;
        this.k = nVar;
        this.l = z10;
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.n = true;
        this.f3306j.onComplete();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        boolean z10 = this.n;
        g8.r rVar = this.f3306j;
        if (z10) {
            if (this.o) {
                com.bumptech.glide.d.d0(th);
                return;
            } else {
                rVar.onError(th);
                return;
            }
        }
        this.n = true;
        if (this.l && !(th instanceof Exception)) {
            rVar.onError(th);
            return;
        }
        try {
            g8.p pVar = (g8.p) this.k.apply(th);
            if (pVar != null) {
                pVar.subscribe(this);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Observable is null");
            nullPointerException.initCause(th);
            rVar.onError(nullPointerException);
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            rVar.onError(new j8.b(th, th2));
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.o) {
            return;
        }
        this.f3306j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.g gVar = this.m;
        gVar.getClass();
        l8.c.c(gVar, bVar);
    }
}
