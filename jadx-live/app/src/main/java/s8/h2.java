package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends o8.b implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3346j;
    public final k8.a k;
    public i8.b l;
    public n8.b m;
    public boolean n;

    public h2(g8.r rVar, k8.a aVar) {
        this.f3346j = rVar;
        this.k = aVar;
    }

    public final void a() {
        if (compareAndSet(0, 1)) {
            try {
                this.k.run();
            } catch (Throwable th) {
                ea.f0.b0(th);
                com.bumptech.glide.d.d0(th);
            }
        }
    }

    @Override // n8.c
    public final int b(int i10) {
        n8.b bVar = this.m;
        if (bVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iB = bVar.b(i10);
        if (iB != 0) {
            this.n = iB == 1;
        }
        return iB;
    }

    @Override // n8.f
    public final void clear() {
        this.m.clear();
    }

    @Override // i8.b
    public final void dispose() {
        this.l.dispose();
        a();
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.m.isEmpty();
    }

    @Override // g8.r
    public final void onComplete() {
        this.f3346j.onComplete();
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3346j.onError(th);
        a();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3346j.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.l, bVar)) {
            this.l = bVar;
            if (bVar instanceof n8.b) {
                this.m = (n8.b) bVar;
            }
            this.f3346j.onSubscribe(this);
        }
    }

    @Override // n8.f
    public final Object poll() {
        Object objPoll = this.m.poll();
        if (objPoll == null && this.n) {
            a();
        }
        return objPoll;
    }
}
