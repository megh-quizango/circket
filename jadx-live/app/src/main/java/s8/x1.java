package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3546j = 1;
    public i8.b k;
    public boolean l;
    public final Object m;
    public Object n;

    public x1(g8.i iVar) {
        this.m = iVar;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3546j) {
            case 0:
                this.k.dispose();
                break;
            default:
                this.k.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3546j) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    ((g8.r) this.m).onComplete();
                    break;
                }
                break;
            default:
                g8.i iVar = (g8.i) this.m;
                if (!this.l) {
                    this.l = true;
                    Object obj = this.n;
                    this.n = null;
                    if (obj != null) {
                        iVar.onSuccess(obj);
                    } else {
                        iVar.onComplete();
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3546j) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    ((g8.r) this.m).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                if (!this.l) {
                    this.l = true;
                    ((g8.i) this.m).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3546j) {
            case 0:
                if (!this.l) {
                    try {
                        Object objApply = ((k8.n) this.n).apply(obj);
                        m8.i.b(objApply, "The selector returned a null Notification");
                        g8.k kVar = (g8.k) objApply;
                        Object obj2 = kVar.f2178a;
                        if (obj2 instanceof x8.k) {
                            this.k.dispose();
                            onError(kVar.a());
                        } else if (obj2 != null) {
                            g8.r rVar = (g8.r) this.m;
                            if (obj2 == null || (obj2 instanceof x8.k)) {
                                obj2 = null;
                            }
                            rVar.onNext(obj2);
                        } else {
                            this.k.dispose();
                            onComplete();
                        }
                    } catch (Throwable th) {
                        ea.f0.b0(th);
                        this.k.dispose();
                        onError(th);
                        return;
                    }
                } else if (obj instanceof g8.k) {
                    g8.k kVar2 = (g8.k) obj;
                    if (kVar2.f2178a instanceof x8.k) {
                        com.bumptech.glide.d.d0(kVar2.a());
                    }
                }
                break;
            default:
                if (!this.l) {
                    if (this.n == null) {
                        this.n = obj;
                    } else {
                        this.l = true;
                        this.k.dispose();
                        ((g8.i) this.m).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3546j) {
            case 0:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.r) this.m).onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.i) this.m).onSubscribe(this);
                }
                break;
        }
    }

    public x1(g8.r rVar, k8.n nVar) {
        this.m = rVar;
        this.n = nVar;
    }
}
