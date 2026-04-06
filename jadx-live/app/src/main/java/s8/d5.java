package s8;

import g8.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d5 extends o8.b implements g8.r, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3282j;
    public final v.a k;
    public final boolean l;
    public final int m;
    public n8.f n;
    public i8.b o;
    public Throwable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f3284r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3285s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3286t;

    public d5(g8.r rVar, v.a aVar, boolean z10, int i10) {
        this.f3282j = rVar;
        this.k = aVar;
        this.l = z10;
        this.m = i10;
    }

    public final boolean a(boolean z10, boolean z11, g8.r rVar) {
        if (this.f3284r) {
            this.n.clear();
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th = this.p;
        if (this.l) {
            if (!z11) {
                return false;
            }
            this.f3284r = true;
            if (th != null) {
                rVar.onError(th);
            } else {
                rVar.onComplete();
            }
            this.k.dispose();
            return true;
        }
        if (th != null) {
            this.f3284r = true;
            this.n.clear();
            rVar.onError(th);
            this.k.dispose();
            return true;
        }
        if (!z11) {
            return false;
        }
        this.f3284r = true;
        rVar.onComplete();
        this.k.dispose();
        return true;
    }

    @Override // n8.c
    public final int b(int i10) {
        this.f3286t = true;
        return 2;
    }

    @Override // n8.f
    public final void clear() {
        this.n.clear();
    }

    @Override // i8.b
    public final void dispose() {
        if (this.f3284r) {
            return;
        }
        this.f3284r = true;
        this.o.dispose();
        this.k.dispose();
        if (this.f3286t || getAndIncrement() != 0) {
            return;
        }
        this.n.clear();
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.n.isEmpty();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.f3283q) {
            return;
        }
        this.f3283q = true;
        if (getAndIncrement() == 0) {
            this.k.b(this);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.f3283q) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.p = th;
        this.f3283q = true;
        if (getAndIncrement() == 0) {
            this.k.b(this);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f3283q) {
            return;
        }
        if (this.f3285s != 2) {
            this.n.offer(obj);
        }
        if (getAndIncrement() == 0) {
            this.k.b(this);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            if (bVar instanceof n8.b) {
                n8.b bVar2 = (n8.b) bVar;
                int iB = bVar2.b(7);
                if (iB == 1) {
                    this.f3285s = iB;
                    this.n = bVar2;
                    this.f3283q = true;
                    this.f3282j.onSubscribe(this);
                    if (getAndIncrement() == 0) {
                        this.k.b(this);
                        return;
                    }
                    return;
                }
                if (iB == 2) {
                    this.f3285s = iB;
                    this.n = bVar2;
                    this.f3282j.onSubscribe(this);
                    return;
                }
            }
            this.n = new u8.d(this.m);
            this.f3282j.onSubscribe(this);
        }
    }

    @Override // n8.f
    public final Object poll() {
        return this.n.poll();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        r3 = addAndGet(-r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
    
        if (r3 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            boolean r0 = r7.f3286t
            r1 = 1
            if (r0 == 0) goto L4e
            r0 = r1
        L6:
            boolean r2 = r7.f3284r
            if (r2 == 0) goto Lc
            goto L7b
        Lc:
            boolean r2 = r7.f3283q
            java.lang.Throwable r3 = r7.p
            boolean r4 = r7.l
            if (r4 != 0) goto L27
            if (r2 == 0) goto L27
            if (r3 == 0) goto L27
            r7.f3284r = r1
            g8.r r0 = r7.f3282j
            java.lang.Throwable r1 = r7.p
            r0.onError(r1)
            g8.v$a r0 = r7.k
            r0.dispose()
            return
        L27:
            g8.r r3 = r7.f3282j
            r4 = 0
            r3.onNext(r4)
            if (r2 == 0) goto L46
            r7.f3284r = r1
            java.lang.Throwable r0 = r7.p
            if (r0 == 0) goto L3b
            g8.r r1 = r7.f3282j
            r1.onError(r0)
            goto L40
        L3b:
            g8.r r0 = r7.f3282j
            r0.onComplete()
        L40:
            g8.v$a r0 = r7.k
            r0.dispose()
            return
        L46:
            int r0 = -r0
            int r0 = r7.addAndGet(r0)
            if (r0 != 0) goto L6
            goto L7b
        L4e:
            n8.f r0 = r7.n
            g8.r r2 = r7.f3282j
            r3 = r1
        L53:
            boolean r4 = r7.f3283q
            boolean r5 = r0.isEmpty()
            boolean r4 = r7.a(r4, r5, r2)
            if (r4 == 0) goto L60
            goto L7b
        L60:
            boolean r4 = r7.f3283q
            java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L80
            if (r5 != 0) goto L6a
            r6 = r1
            goto L6b
        L6a:
            r6 = 0
        L6b:
            boolean r4 = r7.a(r4, r6, r2)
            if (r4 == 0) goto L72
            goto L7b
        L72:
            if (r6 == 0) goto L7c
            int r3 = -r3
            int r3 = r7.addAndGet(r3)
            if (r3 != 0) goto L53
        L7b:
            return
        L7c:
            r2.onNext(r5)
            goto L60
        L80:
            r3 = move-exception
            ea.f0.b0(r3)
            r7.f3284r = r1
            i8.b r1 = r7.o
            r1.dispose()
            r0.clear()
            r2.onError(r3)
            g8.v$a r0 = r7.k
            r0.dispose()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s8.d5.run():void");
    }
}
