package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p5 extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3432j;
    public final g8.r k;
    public Object l;

    public p5(g8.r rVar, int i10) {
        this.f3432j = i10;
        switch (i10) {
            case 1:
                this.k = rVar;
                this.l = new AtomicReference();
                break;
            default:
                this.k = rVar;
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3432j) {
            case 0:
                ((i8.b) this.l).dispose();
                l8.c.a(this);
                break;
            default:
                l8.c.a((AtomicReference) this.l);
                l8.c.a(this);
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3432j) {
            case 0:
                l8.c.a(this);
                this.k.onComplete();
                break;
            default:
                this.k.onComplete();
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3432j) {
            case 0:
                l8.c.a(this);
                this.k.onError(th);
                break;
            default:
                this.k.onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3432j) {
            case 0:
                this.k.onNext(obj);
                break;
            default:
                this.k.onNext(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3432j) {
            case 0:
                if (l8.c.f((i8.b) this.l, bVar)) {
                    this.l = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            default:
                l8.c.e((AtomicReference) this.l, bVar);
                break;
        }
    }
}
