package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z7 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l8.a f3582j;
    public final a8 k;
    public final z8.e l;
    public i8.b m;

    public z7(l8.a aVar, a8 a8Var, z8.e eVar) {
        this.f3582j = aVar;
        this.k = a8Var;
        this.l = eVar;
    }

    @Override // g8.r
    public final void onComplete() {
        this.k.m = true;
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.f3582j.dispose();
        this.l.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.m.dispose();
        this.k.m = true;
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.m, bVar)) {
            this.m = bVar;
            this.f3582j.a(1, bVar);
        }
    }
}
