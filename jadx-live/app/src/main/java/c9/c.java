package c9;

import g8.r;
import k8.o;
import x8.j;
import x8.k;
import x8.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d implements o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f968j;
    public boolean k;
    public x8.a l;
    public volatile boolean m;

    public c(b bVar) {
        this.f968j = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x002a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r6 = this;
        L0:
            monitor-enter(r6)
            x8.a r0 = r6.l     // Catch: java.lang.Throwable -> La
            r1 = 0
            if (r0 != 0) goto Lc
            r6.k = r1     // Catch: java.lang.Throwable -> La
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La
            return
        La:
            r0 = move-exception
            goto L2f
        Lc:
            r2 = 0
            r6.l = r2     // Catch: java.lang.Throwable -> La
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La
            java.lang.Object[] r2 = r0.b
            int r0 = r0.f3986a
        L14:
            if (r2 == 0) goto L0
            r3 = r1
        L17:
            if (r3 >= r0) goto L2a
            r4 = r2[r3]
            if (r4 != 0) goto L1e
            goto L2a
        L1e:
            c9.b r5 = r6.f968j
            boolean r4 = x8.l.a(r5, r4)
            if (r4 == 0) goto L27
            goto L0
        L27:
            int r3 = r3 + 1
            goto L17
        L2a:
            r2 = r2[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            goto L14
        L2f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c9.c.d():void");
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.m) {
            return;
        }
        synchronized (this) {
            try {
                if (this.m) {
                    return;
                }
                this.m = true;
                if (!this.k) {
                    this.k = true;
                    this.f968j.onComplete();
                    return;
                }
                x8.a aVar = this.l;
                if (aVar == null) {
                    aVar = new x8.a(4);
                    this.l = aVar;
                }
                aVar.a(l.f3995j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.m) {
                    this.m = true;
                    if (this.k) {
                        x8.a aVar = this.l;
                        if (aVar == null) {
                            aVar = new x8.a(4);
                            this.l = aVar;
                        }
                        aVar.b[0] = new k(th);
                        return;
                    }
                    this.k = true;
                    z10 = false;
                }
                if (z10) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    this.f968j.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.m) {
            return;
        }
        synchronized (this) {
            try {
                if (this.m) {
                    return;
                }
                if (!this.k) {
                    this.k = true;
                    this.f968j.onNext(obj);
                    d();
                } else {
                    x8.a aVar = this.l;
                    if (aVar == null) {
                        aVar = new x8.a(4);
                        this.l = aVar;
                    }
                    aVar.a(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        boolean z10 = true;
        if (!this.m) {
            synchronized (this) {
                try {
                    if (!this.m) {
                        if (this.k) {
                            x8.a aVar = this.l;
                            if (aVar == null) {
                                aVar = new x8.a(4);
                                this.l = aVar;
                            }
                            aVar.a(new j(bVar));
                            return;
                        }
                        this.k = true;
                        z10 = false;
                    }
                } finally {
                }
            }
        }
        if (z10) {
            bVar.dispose();
        } else {
            this.f968j.onSubscribe(bVar);
            d();
        }
    }

    @Override // g8.l
    public final void subscribeActual(r rVar) {
        this.f968j.subscribe(rVar);
    }

    @Override // k8.o
    public final boolean test(Object obj) {
        return l.a(this.f968j, obj);
    }
}
