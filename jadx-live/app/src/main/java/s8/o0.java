package s8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3418j;
    public Object k;
    public Object l;
    public i8.b m;
    public boolean n;
    public final Object o;

    public /* synthetic */ o0(Object obj, Object obj2, k8.b bVar, int i10) {
        this.f3418j = i10;
        this.o = obj;
        this.k = bVar;
        this.l = obj2;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3418j) {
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
        switch (this.f3418j) {
            case 0:
                g8.r rVar = (g8.r) this.o;
                if (!this.n) {
                    this.n = true;
                    rVar.onNext(this.l);
                    rVar.onComplete();
                    break;
                }
                break;
            case 1:
                if (!this.n) {
                    this.n = true;
                    ((g8.x) this.o).onSuccess(this.l);
                    break;
                }
                break;
            case 2:
                g8.i iVar = (g8.i) this.o;
                if (!this.n) {
                    this.n = true;
                    Object obj = this.l;
                    this.l = null;
                    if (obj == null) {
                        iVar.onComplete();
                    } else {
                        iVar.onSuccess(obj);
                    }
                    break;
                }
                break;
            case 3:
                g8.x xVar = (g8.x) this.o;
                if (!this.n) {
                    this.n = true;
                    Object obj2 = this.k;
                    this.k = null;
                    if (obj2 == null) {
                        obj2 = this.l;
                    }
                    if (obj2 == null) {
                        xVar.onError(new NoSuchElementException());
                    } else {
                        xVar.onSuccess(obj2);
                    }
                    break;
                }
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    ((g8.r) this.o).onComplete();
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3418j) {
            case 0:
                if (!this.n) {
                    this.n = true;
                    ((g8.r) this.o).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 1:
                if (!this.n) {
                    this.n = true;
                    ((g8.x) this.o).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 2:
                if (!this.n) {
                    this.n = true;
                    this.l = null;
                    ((g8.i) this.o).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            case 3:
                if (!this.n) {
                    this.n = true;
                    ((g8.x) this.o).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    ((g8.r) this.o).onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3418j) {
            case 0:
                if (!this.n) {
                    try {
                        ((k8.b) this.k).accept(this.l, obj);
                    } catch (Throwable th) {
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
                        ((k8.b) this.k).accept(this.l, obj);
                    } catch (Throwable th2) {
                        this.m.dispose();
                        onError(th2);
                        return;
                    }
                    break;
                }
                break;
            case 2:
                if (!this.n) {
                    Object obj2 = this.l;
                    if (obj2 == null) {
                        this.l = obj;
                    } else {
                        try {
                            Object objApply = ((k8.c) this.k).apply(obj2, obj);
                            m8.i.b(objApply, "The reducer returned a null value");
                            this.l = objApply;
                        } catch (Throwable th3) {
                            ea.f0.b0(th3);
                            this.m.dispose();
                            onError(th3);
                            return;
                        }
                    }
                }
                break;
            case 3:
                if (!this.n) {
                    if (this.k == null) {
                        this.k = obj;
                    } else {
                        this.n = true;
                        this.m.dispose();
                        ((g8.x) this.o).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
            default:
                g8.r rVar = (g8.r) this.o;
                Iterator it = (Iterator) this.k;
                if (!this.n) {
                    try {
                        Object next = it.next();
                        m8.i.b(next, "The iterator returned a null value");
                        try {
                            Object objApply2 = ((k8.c) this.l).apply(obj, next);
                            m8.i.b(objApply2, "The zipper function returned a null value");
                            rVar.onNext(objApply2);
                            try {
                                if (!it.hasNext()) {
                                    this.n = true;
                                    this.m.dispose();
                                    rVar.onComplete();
                                }
                            } catch (Throwable th4) {
                                ea.f0.b0(th4);
                                this.n = true;
                                this.m.dispose();
                                rVar.onError(th4);
                                return;
                            }
                        } catch (Throwable th5) {
                            ea.f0.b0(th5);
                            this.n = true;
                            this.m.dispose();
                            rVar.onError(th5);
                            return;
                        }
                    } catch (Throwable th6) {
                        ea.f0.b0(th6);
                        this.n = true;
                        this.m.dispose();
                        rVar.onError(th6);
                    }
                    break;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3418j) {
            case 0:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.r) this.o).onSubscribe(this);
                }
                break;
            case 1:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.x) this.o).onSubscribe(this);
                }
                break;
            case 2:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.i) this.o).onSubscribe(this);
                }
                break;
            case 3:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.x) this.o).onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.r) this.o).onSubscribe(this);
                }
                break;
        }
    }

    public o0(g8.x xVar, Object obj) {
        this.f3418j = 3;
        this.o = xVar;
        this.l = obj;
    }

    public o0(g8.i iVar, k8.c cVar) {
        this.f3418j = 2;
        this.o = iVar;
        this.k = cVar;
    }

    public o0(g8.r rVar, Iterator it, k8.c cVar) {
        this.f3418j = 4;
        this.o = rVar;
        this.k = it;
        this.l = cVar;
    }
}
