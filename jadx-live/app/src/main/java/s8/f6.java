package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f6 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3307j;
    public final g8.r k;
    public final AtomicInteger l;
    public final x8.c m;
    public final c9.c n;
    public final AtomicReference o;
    public final g8.p p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicReference f3309r;

    public f6(g8.r rVar, c9.c cVar, g8.p pVar, int i10) {
        this.f3307j = i10;
        switch (i10) {
            case 1:
                this.k = rVar;
                this.n = cVar;
                this.p = pVar;
                this.l = new AtomicInteger();
                this.m = new x8.c();
                this.f3309r = new e6(this, 1);
                this.o = new AtomicReference();
                break;
            default:
                this.k = rVar;
                this.n = cVar;
                this.p = pVar;
                this.l = new AtomicInteger();
                this.m = new x8.c();
                this.f3309r = new e6(this, 0);
                this.o = new AtomicReference();
                break;
        }
    }

    public final void a() {
        switch (this.f3307j) {
            case 0:
                if (this.l.getAndIncrement() == 0) {
                    while (!l8.c.b((i8.b) this.o.get())) {
                        if (!this.f3308q) {
                            this.f3308q = true;
                            this.p.subscribe(this);
                        }
                        if (this.l.decrementAndGet() == 0) {
                            break;
                        }
                    }
                }
                break;
            default:
                if (this.l.getAndIncrement() == 0) {
                    while (!l8.c.b((i8.b) this.o.get())) {
                        if (!this.f3308q) {
                            this.f3308q = true;
                            this.p.subscribe(this);
                        }
                        if (this.l.decrementAndGet() == 0) {
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3307j) {
            case 0:
                l8.c.a(this.o);
                l8.c.a((e6) this.f3309r);
                break;
            default:
                l8.c.a(this.o);
                l8.c.a((e6) this.f3309r);
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3307j) {
            case 0:
                l8.c.c(this.o, null);
                this.f3308q = false;
                this.n.onNext(0);
                break;
            default:
                l8.c.a((e6) this.f3309r);
                p9.a.B(this.k, this, this.m);
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3307j) {
            case 0:
                l8.c.a((e6) this.f3309r);
                p9.a.C(this.k, th, this, this.m);
                break;
            default:
                l8.c.c(this.o, null);
                this.f3308q = false;
                this.n.onNext(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3307j) {
            case 0:
                p9.a.D(this.k, obj, this, this.m);
                break;
            default:
                p9.a.D(this.k, obj, this, this.m);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3307j) {
            case 0:
                l8.c.e(this.o, bVar);
                break;
            default:
                l8.c.c(this.o, bVar);
                break;
        }
    }
}
