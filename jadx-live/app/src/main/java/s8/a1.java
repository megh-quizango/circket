package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends AtomicReference implements g8.r, g8.c, i8.b, g8.i, g8.x {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3249j;
    public final g8.r k;
    public boolean l;
    public Object m;

    public /* synthetic */ a1(g8.r rVar, Object obj, int i10) {
        this.f3249j = i10;
        this.k = rVar;
        this.m = obj;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3249j) {
            case 0:
                l8.c.a(this);
                break;
            case 1:
                l8.c.a(this);
                break;
            default:
                l8.c.a(this);
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3249j) {
            case 0:
                if (!this.l) {
                    this.l = true;
                    l8.c.c(this, null);
                    g8.d dVar = (g8.d) this.m;
                    this.m = null;
                    ((g8.b) dVar).b(this);
                } else {
                    this.k.onComplete();
                }
                break;
            case 1:
                if (!this.l) {
                    this.l = true;
                    l8.c.c(this, null);
                    g8.j jVar = (g8.j) this.m;
                    this.m = null;
                    ((g8.h) jVar).b(this);
                } else {
                    this.k.onComplete();
                }
                break;
            default:
                this.l = true;
                l8.c.c(this, null);
                g8.y yVar = (g8.y) this.m;
                this.m = null;
                ((g8.w) yVar).b(this);
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3249j) {
            case 0:
                this.k.onError(th);
                break;
            case 1:
                this.k.onError(th);
                break;
            default:
                this.k.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3249j) {
            case 0:
                this.k.onNext(obj);
                break;
            case 1:
                this.k.onNext(obj);
                break;
            default:
                this.k.onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3249j) {
            case 0:
                if (l8.c.e(this, bVar) && !this.l) {
                    this.k.onSubscribe(this);
                    break;
                }
                break;
            case 1:
                if (l8.c.e(this, bVar) && !this.l) {
                    this.k.onSubscribe(this);
                    break;
                }
                break;
            default:
                if (l8.c.e(this, bVar) && !this.l) {
                    this.k.onSubscribe(this);
                    break;
                }
                break;
        }
    }

    @Override // g8.i, g8.x
    public void onSuccess(Object obj) {
        switch (this.f3249j) {
            case 1:
                g8.r rVar = this.k;
                rVar.onNext(obj);
                rVar.onComplete();
                break;
            default:
                g8.r rVar2 = this.k;
                rVar2.onNext(obj);
                rVar2.onComplete();
                break;
        }
    }
}
