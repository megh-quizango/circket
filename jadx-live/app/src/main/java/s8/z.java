package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3573j = 1;
    public final long k;
    public final Object l;

    public z(long j10, b9 b9Var) {
        this.k = j10;
        this.l = b9Var;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3573j) {
            case 0:
                l8.c.a(this);
                break;
            default:
                l8.c.a(this);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, s8.f9] */
    @Override // g8.r
    public final void onComplete() {
        switch (this.f3573j) {
            case 0:
                Object obj = get();
                l8.c cVar = l8.c.f2560j;
                if (obj != cVar) {
                    lazySet(cVar);
                    ((y) this.l).a(this, this.k);
                }
                break;
            default:
                Object obj2 = get();
                l8.c cVar2 = l8.c.f2560j;
                if (obj2 != cVar2) {
                    lazySet(cVar2);
                    this.l.b(this.k);
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, s8.b9] */
    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3573j) {
            case 0:
                Object obj = get();
                l8.c cVar = l8.c.f2560j;
                if (obj == cVar) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    lazySet(cVar);
                    y yVar = (y) this.l;
                    l8.c.a(yVar.o);
                    yVar.n.c(this);
                    yVar.onError(th);
                }
                break;
            default:
                Object obj2 = get();
                l8.c cVar2 = l8.c.f2560j;
                if (obj2 == cVar2) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    lazySet(cVar2);
                    this.l.a(this.k, th);
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, s8.f9] */
    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3573j) {
            case 0:
                i8.b bVar = (i8.b) get();
                l8.c cVar = l8.c.f2560j;
                if (bVar != cVar) {
                    lazySet(cVar);
                    bVar.dispose();
                    ((y) this.l).a(this, this.k);
                }
                break;
            default:
                i8.b bVar2 = (i8.b) get();
                l8.c cVar2 = l8.c.f2560j;
                if (bVar2 != cVar2) {
                    bVar2.dispose();
                    lazySet(cVar2);
                    this.l.b(this.k);
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3573j) {
            case 0:
                l8.c.e(this, bVar);
                break;
            default:
                l8.c.e(this, bVar);
                break;
        }
    }

    public z(y yVar, long j10) {
        this.l = yVar;
        this.k = j10;
    }
}
