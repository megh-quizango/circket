package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k7 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3379j = 0;
    public final g8.r k;
    public final k8.c l;
    public Object m;
    public i8.b n;
    public boolean o;

    public k7(g8.r rVar, k8.c cVar) {
        this.k = rVar;
        this.l = cVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3379j) {
            case 0:
                this.n.dispose();
                break;
            default:
                this.n.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3379j) {
            case 0:
                if (!this.o) {
                    this.o = true;
                    this.k.onComplete();
                    break;
                }
                break;
            default:
                if (!this.o) {
                    this.o = true;
                    this.k.onComplete();
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3379j) {
            case 0:
                if (!this.o) {
                    this.o = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                if (!this.o) {
                    this.o = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3379j) {
            case 0:
                if (!this.o) {
                    Object obj2 = this.m;
                    g8.r rVar = this.k;
                    if (obj2 == null) {
                        this.m = obj;
                        rVar.onNext(obj);
                    } else {
                        try {
                            Object objApply = this.l.apply(obj2, obj);
                            m8.i.b(objApply, "The value returned by the accumulator is null");
                            this.m = objApply;
                            rVar.onNext(objApply);
                        } catch (Throwable th) {
                            ea.f0.b0(th);
                            this.n.dispose();
                            onError(th);
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                if (!this.o) {
                    try {
                        Object objApply2 = this.l.apply(this.m, obj);
                        m8.i.b(objApply2, "The accumulator returned a null value");
                        this.m = objApply2;
                        this.k.onNext(objApply2);
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        this.n.dispose();
                        onError(th2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3379j) {
            case 0:
                if (l8.c.f(this.n, bVar)) {
                    this.n = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.n, bVar)) {
                    this.n = bVar;
                    g8.r rVar = this.k;
                    rVar.onSubscribe(this);
                    rVar.onNext(this.m);
                }
                break;
        }
    }

    public k7(g8.r rVar, k8.c cVar, Object obj) {
        this.k = rVar;
        this.l = cVar;
        this.m = obj;
    }
}
