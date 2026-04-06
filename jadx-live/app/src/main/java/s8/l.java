package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3382j;
    public final g8.r k;
    public final k8.o l;
    public i8.b m;
    public boolean n;

    public /* synthetic */ l(g8.r rVar, k8.o oVar, int i10) {
        this.f3382j = i10;
        this.k = rVar;
        this.l = oVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3382j) {
            case 0:
                this.m.dispose();
                break;
            case 1:
                this.m.dispose();
                break;
            case 2:
                this.m.dispose();
                break;
            case 3:
                this.m.dispose();
                break;
            default:
                this.m.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3382j) {
            case 0:
                if (!this.n) {
                    this.n = true;
                    Boolean bool = Boolean.TRUE;
                    g8.r rVar = this.k;
                    rVar.onNext(bool);
                    rVar.onComplete();
                    break;
                }
                break;
            case 1:
                if (!this.n) {
                    this.n = true;
                    Boolean bool2 = Boolean.FALSE;
                    g8.r rVar2 = this.k;
                    rVar2.onNext(bool2);
                    rVar2.onComplete();
                }
                break;
            case 2:
                this.k.onComplete();
                break;
            case 3:
                if (!this.n) {
                    this.n = true;
                    this.k.onComplete();
                }
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    this.k.onComplete();
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3382j) {
            case 0:
                if (!this.n) {
                    this.n = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 1:
                if (!this.n) {
                    this.n = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 2:
                this.k.onError(th);
                break;
            case 3:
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
        switch (this.f3382j) {
            case 0:
                if (!this.n) {
                    try {
                        if (!this.l.test(obj)) {
                            this.n = true;
                            this.m.dispose();
                            Boolean bool = Boolean.FALSE;
                            g8.r rVar = this.k;
                            rVar.onNext(bool);
                            rVar.onComplete();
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
            case 1:
                if (!this.n) {
                    try {
                        if (this.l.test(obj)) {
                            this.n = true;
                            this.m.dispose();
                            Boolean bool2 = Boolean.TRUE;
                            g8.r rVar2 = this.k;
                            rVar2.onNext(bool2);
                            rVar2.onComplete();
                        }
                    } catch (Throwable th2) {
                        ea.f0.b0(th2);
                        this.m.dispose();
                        onError(th2);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                boolean z10 = this.n;
                g8.r rVar3 = this.k;
                if (z10) {
                    rVar3.onNext(obj);
                } else {
                    try {
                        if (!this.l.test(obj)) {
                            this.n = true;
                            rVar3.onNext(obj);
                        }
                    } catch (Throwable th3) {
                        ea.f0.b0(th3);
                        this.m.dispose();
                        rVar3.onError(th3);
                        return;
                    }
                }
                break;
            case 3:
                if (!this.n) {
                    g8.r rVar4 = this.k;
                    rVar4.onNext(obj);
                    try {
                        if (this.l.test(obj)) {
                            this.n = true;
                            this.m.dispose();
                            rVar4.onComplete();
                        }
                    } catch (Throwable th4) {
                        ea.f0.b0(th4);
                        this.m.dispose();
                        onError(th4);
                        return;
                    }
                }
                break;
            default:
                if (!this.n) {
                    try {
                        boolean zTest = this.l.test(obj);
                        g8.r rVar5 = this.k;
                        if (!zTest) {
                            this.n = true;
                            this.m.dispose();
                            rVar5.onComplete();
                        } else {
                            rVar5.onNext(obj);
                        }
                    } catch (Throwable th5) {
                        ea.f0.b0(th5);
                        this.m.dispose();
                        onError(th5);
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3382j) {
            case 0:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            case 1:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            case 2:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            case 3:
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
