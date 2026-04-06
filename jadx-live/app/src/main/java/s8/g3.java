package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g3 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3329j;
    public final g8.r k;
    public final k8.n l;
    public i8.b m;

    public /* synthetic */ g3(g8.r rVar, k8.n nVar, int i10) {
        this.f3329j = i10;
        this.k = rVar;
        this.l = nVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3329j) {
            case 0:
                this.m.dispose();
                this.m = l8.c.f2560j;
                break;
            default:
                this.m.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3329j) {
            case 0:
                i8.b bVar = this.m;
                l8.c cVar = l8.c.f2560j;
                if (bVar != cVar) {
                    this.m = cVar;
                    this.k.onComplete();
                    break;
                }
                break;
            default:
                this.k.onComplete();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3329j) {
            case 0:
                i8.b bVar = this.m;
                l8.c cVar = l8.c.f2560j;
                if (bVar != cVar) {
                    this.m = cVar;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                g8.r rVar = this.k;
                try {
                    Object objApply = this.l.apply(th);
                    if (objApply != null) {
                        rVar.onNext(objApply);
                        rVar.onComplete();
                    } else {
                        NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                        nullPointerException.initCause(th);
                        rVar.onError(nullPointerException);
                    }
                } catch (Throwable th2) {
                    ea.f0.b0(th2);
                    rVar.onError(new j8.b(th, th2));
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3329j) {
            case 0:
                if (this.m != l8.c.f2560j) {
                    try {
                        for (Object obj2 : (Iterable) this.l.apply(obj)) {
                            try {
                                try {
                                    m8.i.b(obj2, "The iterator returned a null value");
                                    this.k.onNext(obj2);
                                } catch (Throwable th) {
                                    ea.f0.b0(th);
                                    this.m.dispose();
                                    onError(th);
                                    return;
                                }
                            } catch (Throwable th2) {
                                ea.f0.b0(th2);
                                this.m.dispose();
                                onError(th2);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        ea.f0.b0(th3);
                        this.m.dispose();
                        onError(th3);
                        return;
                    }
                    break;
                }
                break;
            default:
                this.k.onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3329j) {
            case 0:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.k.onSubscribe(this);
                }
                break;
        }
    }
}
