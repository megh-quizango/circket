package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3497j;
    public final g8.r k;
    public final l8.g l;
    public boolean m;
    public final g8.p n;

    public v1(g8.r rVar, g8.p pVar) {
        this.f3497j = 1;
        this.k = rVar;
        this.n = pVar;
        this.m = true;
        this.l = new l8.g();
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3497j) {
            case 0:
                if (!this.m) {
                    this.m = true;
                    ((w1) this.n).f3515j.subscribe(new u1(this, 0));
                    break;
                }
                break;
            default:
                if (!this.m) {
                    this.k.onComplete();
                } else {
                    this.m = false;
                    this.n.subscribe(this);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3497j) {
            case 0:
                if (!this.m) {
                    this.m = true;
                    this.k.onError(th);
                } else {
                    com.bumptech.glide.d.d0(th);
                }
                break;
            default:
                this.k.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3497j) {
            case 0:
                onComplete();
                break;
            default:
                if (this.m) {
                    this.m = false;
                }
                this.k.onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3497j) {
            case 0:
                l8.g gVar = this.l;
                gVar.getClass();
                l8.c.d(gVar, bVar);
                break;
            default:
                l8.g gVar2 = this.l;
                gVar2.getClass();
                l8.c.d(gVar2, bVar);
                break;
        }
    }

    public v1(w1 w1Var, l8.g gVar, g8.r rVar) {
        this.f3497j = 0;
        this.n = w1Var;
        this.l = gVar;
        this.k = rVar;
    }
}
