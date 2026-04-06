package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j2 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3359j;
    public final k8.f k;
    public final k8.f l;
    public final k8.a m;
    public final k8.a n;
    public i8.b o;
    public boolean p;

    public j2(g8.r rVar, k8.f fVar, k8.f fVar2, k8.a aVar, k8.a aVar2) {
        this.f3359j = rVar;
        this.k = fVar;
        this.l = fVar2;
        this.m = aVar;
        this.n = aVar2;
    }

    @Override // i8.b
    public final void dispose() {
        this.o.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.p) {
            return;
        }
        try {
            this.m.run();
            this.p = true;
            this.f3359j.onComplete();
            try {
                this.n.run();
            } catch (Throwable th) {
                ea.f0.b0(th);
                com.bumptech.glide.d.d0(th);
            }
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            onError(th2);
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        if (this.p) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.p = true;
        try {
            this.l.accept(th);
        } catch (Throwable th2) {
            ea.f0.b0(th2);
            th = new j8.b(th, th2);
        }
        this.f3359j.onError(th);
        try {
            this.n.run();
        } catch (Throwable th3) {
            ea.f0.b0(th3);
            com.bumptech.glide.d.d0(th3);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.p) {
            return;
        }
        try {
            this.k.accept(obj);
            this.f3359j.onNext(obj);
        } catch (Throwable th) {
            ea.f0.b0(th);
            this.o.dispose();
            onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.o, bVar)) {
            this.o = bVar;
            this.f3359j.onSubscribe(this);
        }
    }
}
