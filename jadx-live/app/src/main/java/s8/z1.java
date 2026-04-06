package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3574j;
    public Object k;
    public i8.b l;

    private final void a(Object obj) {
    }

    private final void b(Object obj) {
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3574j) {
            case 0:
                i8.b bVar = this.l;
                x8.e eVar = x8.e.f3989j;
                this.l = eVar;
                this.k = eVar;
                bVar.dispose();
                break;
            case 1:
                this.l.dispose();
                break;
            case 2:
                this.l.dispose();
                break;
            case 3:
                this.l.dispose();
                break;
            default:
                this.l.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3574j) {
            case 0:
                g8.r rVar = (g8.r) this.k;
                x8.e eVar = x8.e.f3989j;
                this.l = eVar;
                this.k = eVar;
                rVar.onComplete();
                break;
            case 1:
                ((g8.r) this.k).onComplete();
                break;
            case 2:
                ((g8.r) this.k).onComplete();
                break;
            case 3:
                g8.r rVar2 = (g8.r) this.k;
                rVar2.onNext(g8.k.b);
                rVar2.onComplete();
                break;
            default:
                ((g8.c) this.k).onComplete();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3574j) {
            case 0:
                g8.r rVar = (g8.r) this.k;
                x8.e eVar = x8.e.f3989j;
                this.l = eVar;
                this.k = eVar;
                rVar.onError(th);
                break;
            case 1:
                ((g8.r) this.k).onError(th);
                break;
            case 2:
                ((g8.r) this.k).onError(th);
                break;
            case 3:
                m8.i.b(th, "error is null");
                g8.k kVar = new g8.k(new x8.k(th));
                g8.r rVar2 = (g8.r) this.k;
                rVar2.onNext(kVar);
                rVar2.onComplete();
                break;
            default:
                ((g8.c) this.k).onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3574j) {
            case 0:
                ((g8.r) this.k).onNext(obj);
                break;
            case 1:
                ((g8.r) this.k).onNext(obj);
                break;
            case 3:
                g8.r rVar = (g8.r) this.k;
                m8.i.b(obj, "value is null");
                rVar.onNext(new g8.k(obj));
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3574j) {
            case 0:
                if (l8.c.f(this.l, bVar)) {
                    this.l = bVar;
                    ((g8.r) this.k).onSubscribe(this);
                }
                break;
            case 1:
                if (l8.c.f(this.l, bVar)) {
                    this.l = bVar;
                    ((g8.r) this.k).onSubscribe(this);
                }
                break;
            case 2:
                this.l = bVar;
                ((g8.r) this.k).onSubscribe(this);
                break;
            case 3:
                if (l8.c.f(this.l, bVar)) {
                    this.l = bVar;
                    ((g8.r) this.k).onSubscribe(this);
                }
                break;
            default:
                this.l = bVar;
                ((g8.c) this.k).onSubscribe(this);
                break;
        }
    }

    public /* synthetic */ z1(Object obj, int i10) {
        this.f3574j = i10;
        this.k = obj;
    }
}
