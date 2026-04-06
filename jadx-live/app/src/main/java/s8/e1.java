package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3299j;
    public final Object k;
    public long l;
    public i8.b m;

    public /* synthetic */ e1(Object obj, int i10) {
        this.f3299j = i10;
        this.k = obj;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3299j) {
            case 0:
                this.m.dispose();
                break;
            case 1:
                this.m.dispose();
                break;
            default:
                this.m.dispose();
                this.m = l8.c.f2560j;
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3299j) {
            case 0:
                g8.r rVar = (g8.r) this.k;
                rVar.onNext(Long.valueOf(this.l));
                rVar.onComplete();
                break;
            case 1:
                ((g8.r) this.k).onComplete();
                break;
            default:
                this.m = l8.c.f2560j;
                ((g8.x) this.k).onSuccess(Long.valueOf(this.l));
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3299j) {
            case 0:
                ((g8.r) this.k).onError(th);
                break;
            case 1:
                ((g8.r) this.k).onError(th);
                break;
            default:
                this.m = l8.c.f2560j;
                ((g8.x) this.k).onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3299j) {
            case 0:
                this.l++;
                break;
            case 1:
                long j10 = this.l;
                if (j10 == 0) {
                    ((g8.r) this.k).onNext(obj);
                } else {
                    this.l = j10 - 1;
                }
                break;
            default:
                this.l++;
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3299j) {
            case 0:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.r) this.k).onSubscribe(this);
                }
                break;
            case 1:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.r) this.k).onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.m, bVar)) {
                    this.m = bVar;
                    ((g8.x) this.k).onSubscribe(this);
                }
                break;
        }
    }

    public e1(g8.r rVar, long j10) {
        this.f3299j = 1;
        this.k = rVar;
        this.l = j10;
    }
}
