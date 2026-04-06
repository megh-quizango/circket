package s8;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h7 extends AtomicReference implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z8.e f3349j;
    public final g8.p k;
    public final AtomicReference l = new AtomicReference();
    public i8.b m;

    public h7(z8.e eVar, g8.p pVar) {
        this.f3349j = eVar;
        this.k = pVar;
    }

    public abstract void a();

    public abstract void b();

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.l);
        this.m.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        l8.c.a(this.l);
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        l8.c.a(this.l);
        this.f3349j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        lazySet(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.m, bVar)) {
            this.m = bVar;
            this.f3349j.onSubscribe(this);
            if (this.l.get() == null) {
                this.k.subscribe(new u1(this, 1));
            }
        }
    }
}
