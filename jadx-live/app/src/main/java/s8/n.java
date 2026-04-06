package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3397j;
    public final g8.x k;
    public final k8.o l;
    public i8.b m;
    public boolean n;

    public /* synthetic */ n(g8.x xVar, k8.o oVar, int i10) {
        this.f3397j = i10;
        this.k = xVar;
        this.l = oVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3397j) {
            case 0:
                this.m.dispose();
                break;
            default:
                this.m.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3397j) {
            case 0:
                if (!this.n) {
                    this.n = true;
                    this.k.onSuccess(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    this.k.onSuccess(Boolean.FALSE);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3397j) {
            case 0:
                if (!this.n) {
                    this.n = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3397j) {
            case 0:
                if (!this.n) {
                    try {
                        if (!this.l.test(obj)) {
                            this.n = true;
                            this.m.dispose();
                            this.k.onSuccess(Boolean.FALSE);
                        }
                    } catch (Throwable th) {
                        ea.f0.b0(th);
                        this.m.dispose();
                        onError(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!this.n) {
                    try {
                        if (this.l.test(obj)) {
                            this.n = true;
                            this.m.dispose();
                            this.k.onSuccess(Boolean.TRUE);
                        }
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        this.m.dispose();
                        onError(th2);
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3397j) {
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
