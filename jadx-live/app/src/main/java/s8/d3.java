package s8;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends AtomicInteger implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3277j;
    public final g8.r k;
    public final boolean l;
    public final i8.a m;
    public final AtomicInteger n;
    public final x8.c o;
    public final k8.n p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicReference f3278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i8.b f3279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3280s;

    public d3(int i10, g8.r rVar, k8.n nVar, boolean z10) {
        this.f3277j = i10;
        switch (i10) {
            case 1:
                this.k = rVar;
                this.p = nVar;
                this.l = z10;
                this.m = new i8.a();
                this.o = new x8.c();
                this.n = new AtomicInteger(1);
                this.f3278q = new AtomicReference();
                break;
            default:
                this.k = rVar;
                this.p = nVar;
                this.l = z10;
                this.m = new i8.a();
                this.o = new x8.c();
                this.n = new AtomicInteger(1);
                this.f3278q = new AtomicReference();
                break;
        }
    }

    public final void a() {
        switch (this.f3277j) {
            case 0:
                g8.r rVar = this.k;
                AtomicInteger atomicInteger = this.n;
                AtomicReference atomicReference = this.f3278q;
                int iAddAndGet = 1;
                while (!this.f3280s) {
                    if (!this.l && ((Throwable) this.o.get()) != null) {
                        x8.c cVar = this.o;
                        cVar.getClass();
                        Throwable thB = x8.h.b(cVar);
                        u8.d dVar = (u8.d) this.f3278q.get();
                        if (dVar != null) {
                            dVar.clear();
                        }
                        rVar.onError(thB);
                        break;
                    } else {
                        boolean z10 = atomicInteger.get() == 0;
                        u8.d dVar2 = (u8.d) atomicReference.get();
                        Object objPoll = dVar2 != null ? dVar2.poll() : null;
                        boolean z11 = objPoll == null;
                        if (z10 && z11) {
                            x8.c cVar2 = this.o;
                            cVar2.getClass();
                            Throwable thB2 = x8.h.b(cVar2);
                            if (thB2 == null) {
                                rVar.onComplete();
                            } else {
                                rVar.onError(thB2);
                            }
                            break;
                        } else if (z11) {
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                break;
                            }
                        } else {
                            rVar.onNext(objPoll);
                        }
                    }
                }
                u8.d dVar3 = (u8.d) this.f3278q.get();
                if (dVar3 != null) {
                    dVar3.clear();
                }
                break;
            default:
                g8.r rVar2 = this.k;
                AtomicInteger atomicInteger2 = this.n;
                AtomicReference atomicReference2 = this.f3278q;
                int iAddAndGet2 = 1;
                while (!this.f3280s) {
                    if (!this.l && ((Throwable) this.o.get()) != null) {
                        x8.c cVar3 = this.o;
                        cVar3.getClass();
                        Throwable thB3 = x8.h.b(cVar3);
                        u8.d dVar4 = (u8.d) this.f3278q.get();
                        if (dVar4 != null) {
                            dVar4.clear();
                        }
                        rVar2.onError(thB3);
                        break;
                    } else {
                        boolean z12 = atomicInteger2.get() == 0;
                        u8.d dVar5 = (u8.d) atomicReference2.get();
                        Object objPoll2 = dVar5 != null ? dVar5.poll() : null;
                        boolean z13 = objPoll2 == null;
                        if (z12 && z13) {
                            x8.c cVar4 = this.o;
                            cVar4.getClass();
                            Throwable thB4 = x8.h.b(cVar4);
                            if (thB4 == null) {
                                rVar2.onComplete();
                            } else {
                                rVar2.onError(thB4);
                            }
                            break;
                        } else if (z13) {
                            iAddAndGet2 = addAndGet(-iAddAndGet2);
                            if (iAddAndGet2 == 0) {
                                break;
                            }
                        } else {
                            rVar2.onNext(objPoll2);
                        }
                    }
                }
                u8.d dVar6 = (u8.d) this.f3278q.get();
                if (dVar6 != null) {
                    dVar6.clear();
                }
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3277j) {
            case 0:
                this.f3280s = true;
                this.f3279r.dispose();
                this.m.dispose();
                break;
            default:
                this.f3280s = true;
                this.f3279r.dispose();
                this.m.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3277j) {
            case 0:
                this.n.decrementAndGet();
                if (getAndIncrement() == 0) {
                    a();
                }
                break;
            default:
                this.n.decrementAndGet();
                if (getAndIncrement() == 0) {
                    a();
                }
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3277j) {
            case 0:
                this.n.decrementAndGet();
                x8.c cVar = this.o;
                cVar.getClass();
                if (!x8.h.a(cVar, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (!this.l) {
                        this.m.dispose();
                    }
                    if (getAndIncrement() == 0) {
                        a();
                    }
                }
                break;
            default:
                this.n.decrementAndGet();
                x8.c cVar2 = this.o;
                cVar2.getClass();
                if (!x8.h.a(cVar2, th)) {
                    com.bumptech.glide.d.d0(th);
                } else {
                    if (!this.l) {
                        this.m.dispose();
                    }
                    if (getAndIncrement() == 0) {
                        a();
                    }
                }
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3277j) {
            case 0:
                try {
                    Object objApply = this.p.apply(obj);
                    m8.i.b(objApply, "The mapper returned a null MaybeSource");
                    g8.j jVar = (g8.j) objApply;
                    this.n.getAndIncrement();
                    y2 y2Var = new y2(this, 2);
                    if (!this.f3280s && this.m.a(y2Var)) {
                        ((g8.h) jVar).b(y2Var);
                        break;
                    }
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    this.f3279r.dispose();
                    onError(th);
                }
                break;
            default:
                try {
                    Object objApply2 = this.p.apply(obj);
                    m8.i.b(objApply2, "The mapper returned a null SingleSource");
                    g8.y yVar = (g8.y) objApply2;
                    this.n.getAndIncrement();
                    y2 y2Var2 = new y2(this, 3);
                    if (!this.f3280s && this.m.a(y2Var2)) {
                        ((g8.w) yVar).b(y2Var2);
                        break;
                    }
                } catch (Throwable th2) {
                    ea.f0.b0(th2);
                    this.f3279r.dispose();
                    onError(th2);
                    return;
                }
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3277j) {
            case 0:
                if (l8.c.f(this.f3279r, bVar)) {
                    this.f3279r = bVar;
                    this.k.onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.f3279r, bVar)) {
                    this.f3279r = bVar;
                    this.k.onSubscribe(this);
                }
                break;
        }
    }
}
