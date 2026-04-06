package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 implements g8.r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3486j;
    public final g8.r k;

    public /* synthetic */ u1(g8.r rVar, int i10) {
        this.f3486j = i10;
        this.k = rVar;
    }

    private final void a() {
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3486j) {
            case 0:
                ((v1) this.k).k.onComplete();
                break;
            case 1:
                h7 h7Var = (h7) this.k;
                h7Var.m.dispose();
                h7Var.a();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3486j) {
            case 0:
                ((v1) this.k).k.onError(th);
                break;
            case 1:
                h7 h7Var = (h7) this.k;
                h7Var.m.dispose();
                h7Var.f3349j.onError(th);
                break;
            default:
                ha haVar = (ha) this.k;
                l8.c.a(haVar.l);
                haVar.f3350j.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3486j) {
            case 0:
                ((v1) this.k).k.onNext(obj);
                break;
            case 1:
                ((h7) this.k).b();
                break;
            default:
                ((ha) this.k).lazySet(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3486j) {
            case 0:
                l8.g gVar = ((v1) this.k).l;
                gVar.getClass();
                l8.c.d(gVar, bVar);
                break;
            case 1:
                l8.c.e(((h7) this.k).l, bVar);
                break;
            default:
                l8.c.e(((ha) this.k).m, bVar);
                break;
        }
    }
}
