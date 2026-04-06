package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z4 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3577j;
    public final g8.r k;
    public final AtomicReference l;
    public final x8.c m;
    public volatile u8.d n;
    public Object o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f3578q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile int f3579r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReference f3580s;

    public z4(g8.r rVar, int i10) {
        this.f3577j = i10;
        switch (i10) {
            case 1:
                this.k = rVar;
                this.l = new AtomicReference();
                this.f3580s = new r8.a(this, 5);
                this.m = new x8.c();
                break;
            default:
                this.k = rVar;
                this.l = new AtomicReference();
                this.f3580s = new r8.a(this, 4);
                this.m = new x8.c();
                break;
        }
    }

    public final void a() {
        switch (this.f3577j) {
            case 0:
                g8.r rVar = this.k;
                int iAddAndGet = 1;
                while (!this.p) {
                    if (this.m.get() == null) {
                        int i10 = this.f3579r;
                        if (i10 == 1) {
                            Object obj = this.o;
                            this.o = null;
                            this.f3579r = 2;
                            rVar.onNext(obj);
                            i10 = 2;
                        }
                        boolean z10 = this.f3578q;
                        u8.d dVar = this.n;
                        Object objPoll = dVar != null ? dVar.poll() : null;
                        boolean z11 = objPoll == null;
                        if (z10 && z11 && i10 == 2) {
                            this.n = null;
                            rVar.onComplete();
                            break;
                        } else if (z11) {
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                break;
                            }
                        } else {
                            rVar.onNext(objPoll);
                        }
                    } else {
                        this.o = null;
                        this.n = null;
                        x8.c cVar = this.m;
                        cVar.getClass();
                        rVar.onError(x8.h.b(cVar));
                        break;
                    }
                }
                this.o = null;
                this.n = null;
                break;
            default:
                g8.r rVar2 = this.k;
                int iAddAndGet2 = 1;
                while (!this.p) {
                    if (this.m.get() == null) {
                        int i11 = this.f3579r;
                        if (i11 == 1) {
                            Object obj2 = this.o;
                            this.o = null;
                            this.f3579r = 2;
                            rVar2.onNext(obj2);
                            i11 = 2;
                        }
                        boolean z12 = this.f3578q;
                        u8.d dVar2 = this.n;
                        Object objPoll2 = dVar2 != null ? dVar2.poll() : null;
                        boolean z13 = objPoll2 == null;
                        if (z12 && z13 && i11 == 2) {
                            this.n = null;
                            rVar2.onComplete();
                            break;
                        } else if (z13) {
                            iAddAndGet2 = addAndGet(-iAddAndGet2);
                            if (iAddAndGet2 == 0) {
                                break;
                            }
                        } else {
                            rVar2.onNext(objPoll2);
                        }
                    } else {
                        this.o = null;
                        this.n = null;
                        x8.c cVar2 = this.m;
                        cVar2.getClass();
                        rVar2.onError(x8.h.b(cVar2));
                        break;
                    }
                }
                this.o = null;
                this.n = null;
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3577j) {
            case 0:
                this.p = true;
                l8.c.a(this.l);
                l8.c.a((r8.a) this.f3580s);
                if (getAndIncrement() == 0) {
                    this.n = null;
                    this.o = null;
                }
                break;
            default:
                this.p = true;
                l8.c.a(this.l);
                l8.c.a((r8.a) this.f3580s);
                if (getAndIncrement() == 0) {
                    this.n = null;
                    this.o = null;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3577j) {
            case 0:
                this.f3578q = true;
                if (getAndIncrement() == 0) {
                    a();
                }
                break;
            default:
                this.f3578q = true;
                if (getAndIncrement() == 0) {
                    a();
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3577j) {
            case 0:
                x8.c cVar = this.m;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    l8.c.a((r8.a) this.f3580s);
                    if (getAndIncrement() == 0) {
                        a();
                    }
                }
                break;
            default:
                x8.c cVar2 = this.m;
                cVar2.getClass();
                if (!x8.h.a(cVar2, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    l8.c.a((r8.a) this.f3580s);
                    if (getAndIncrement() == 0) {
                        a();
                    }
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3577j) {
            case 0:
                if (compareAndSet(0, 1)) {
                    this.k.onNext(obj);
                    if (decrementAndGet() == 0) {
                    }
                } else {
                    u8.d dVar = this.n;
                    if (dVar == null) {
                        dVar = new u8.d(g8.l.bufferSize());
                        this.n = dVar;
                    }
                    dVar.offer(obj);
                    if (getAndIncrement() != 0) {
                    }
                }
                a();
                break;
            default:
                if (compareAndSet(0, 1)) {
                    this.k.onNext(obj);
                    if (decrementAndGet() == 0) {
                    }
                } else {
                    u8.d dVar2 = this.n;
                    if (dVar2 == null) {
                        dVar2 = new u8.d(g8.l.bufferSize());
                        this.n = dVar2;
                    }
                    dVar2.offer(obj);
                    if (getAndIncrement() != 0) {
                    }
                }
                a();
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3577j) {
            case 0:
                l8.c.e(this.l, bVar);
                break;
            default:
                l8.c.e(this.l, bVar);
                break;
        }
    }
}
