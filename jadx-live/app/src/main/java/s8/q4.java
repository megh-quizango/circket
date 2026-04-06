package s8;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q4 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3443j = 0;
    public final g8.x k;
    public Object l;
    public i8.b m;
    public Object n;

    public q4(g8.x xVar, Object obj) {
        this.k = xVar;
        this.l = obj;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3443j) {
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
        switch (this.f3443j) {
            case 0:
                this.m = l8.c.f2560j;
                Object obj = this.n;
                g8.x xVar = this.k;
                if (obj == null) {
                    Object obj2 = this.l;
                    if (obj2 == null) {
                        xVar.onError(new NoSuchElementException());
                    } else {
                        xVar.onSuccess(obj2);
                    }
                } else {
                    this.n = null;
                    xVar.onSuccess(obj);
                }
                break;
            default:
                Object obj3 = this.l;
                if (obj3 != null) {
                    this.l = null;
                    this.k.onSuccess(obj3);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3443j) {
            case 0:
                this.m = l8.c.f2560j;
                this.n = null;
                this.k.onError(th);
                break;
            default:
                if (this.l == null) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    this.l = null;
                    this.k.onError(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3443j) {
            case 0:
                this.n = obj;
                break;
            default:
                Object obj2 = this.l;
                if (obj2 != null) {
                    try {
                        Object objApply = ((k8.c) this.n).apply(obj2, obj);
                        m8.i.b(objApply, "The reducer returned a null value");
                        this.l = objApply;
                    } catch (Throwable th) {
                        ea.f0.b0(th);
                        this.m.dispose();
                        onError(th);
                    }
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3443j) {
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

    public q4(g8.x xVar, k8.c cVar, Object obj) {
        this.k = xVar;
        this.l = obj;
        this.n = cVar;
    }
}
