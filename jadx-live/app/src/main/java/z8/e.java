package z8;

import g8.r;
import x8.k;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f4103j;
    public final boolean k;
    public i8.b l;
    public boolean m;
    public x8.a n;
    public volatile boolean o;

    public e(r rVar) {
        this(rVar, false);
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.o) {
            return;
        }
        synchronized (this) {
            try {
                if (this.o) {
                    return;
                }
                if (!this.m) {
                    this.o = true;
                    this.m = true;
                    this.f4103j.onComplete();
                } else {
                    x8.a aVar = this.n;
                    if (aVar == null) {
                        aVar = new x8.a(4);
                        this.n = aVar;
                    }
                    aVar.a(l.f3995j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.o) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.o) {
                    if (this.m) {
                        this.o = true;
                        x8.a aVar = this.n;
                        if (aVar == null) {
                            aVar = new x8.a(4);
                            this.n = aVar;
                        }
                        k kVar = new k(th);
                        if (this.k) {
                            aVar.a(kVar);
                        } else {
                            aVar.b[0] = kVar;
                        }
                        return;
                    }
                    this.o = true;
                    this.m = true;
                    z10 = false;
                }
                if (z10) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    this.f4103j.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.o) {
            return;
        }
        if (obj == null) {
            this.l.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.o) {
                    return;
                }
                if (this.m) {
                    x8.a aVar = this.n;
                    if (aVar == null) {
                        aVar = new x8.a(4);
                        this.n = aVar;
                    }
                    aVar.a(obj);
                    return;
                }
                this.m = true;
                this.f4103j.onNext(obj);
                while (true) {
                    synchronized (this) {
                        try {
                            x8.a aVar2 = this.n;
                            if (aVar2 == null) {
                                this.m = false;
                                return;
                            }
                            this.n = null;
                            r rVar = this.f4103j;
                            int i10 = aVar2.f3986a;
                            for (Object[] objArr = aVar2.b; objArr != null; objArr = objArr[i10]) {
                                for (int i11 = 0; i11 < i10; i11++) {
                                    Object[] objArr2 = objArr[i11];
                                    if (objArr2 == null) {
                                        break;
                                    } else {
                                        if (l.a(rVar, objArr2)) {
                                            return;
                                        }
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            this.f4103j.onSubscribe(this);
        }
    }

    public e(r rVar, boolean z10) {
        this.f4103j = rVar;
        this.k = z10;
    }
}
