package s8;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import s8.t3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends AtomicInteger implements i8.b, g8.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3499j;
    public final u8.d k;
    public final t3.a l;
    public final boolean m;
    public volatile boolean n;
    public Throwable o;
    public final AtomicBoolean p = new AtomicBoolean();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f3500q = new AtomicBoolean();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicReference f3501r = new AtomicReference();

    public v3(int i10, t3.a aVar, Object obj, boolean z10) {
        this.k = new u8.d(i10);
        this.l = aVar;
        this.f3499j = obj;
        this.m = z10;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        u8.d dVar = this.k;
        boolean z10 = this.m;
        g8.r rVar = (g8.r) this.f3501r.get();
        int iAddAndGet = 1;
        while (true) {
            if (rVar != null) {
                while (true) {
                    boolean z11 = this.n;
                    Object objPoll = dVar.poll();
                    boolean z12 = objPoll == null;
                    u8.d dVar2 = this.k;
                    AtomicReference atomicReference = this.f3501r;
                    if (this.p.get()) {
                        dVar2.clear();
                        t3.a aVar = this.l;
                        Object obj = this.f3499j;
                        aVar.getClass();
                        if (obj == null) {
                            obj = t3.a.f3473r;
                        }
                        aVar.o.remove(obj);
                        if (aVar.decrementAndGet() == 0) {
                            aVar.p.dispose();
                        }
                        atomicReference.lazySet(null);
                        return;
                    }
                    if (z11) {
                        if (!z10) {
                            Throwable th = this.o;
                            if (th != null) {
                                dVar2.clear();
                                atomicReference.lazySet(null);
                                rVar.onError(th);
                                return;
                            } else if (z12) {
                                atomicReference.lazySet(null);
                                rVar.onComplete();
                                return;
                            }
                        } else if (z12) {
                            Throwable th2 = this.o;
                            atomicReference.lazySet(null);
                            if (th2 != null) {
                                rVar.onError(th2);
                                return;
                            } else {
                                rVar.onComplete();
                                return;
                            }
                        }
                    }
                    if (z12) {
                        break;
                    } else {
                        rVar.onNext(objPoll);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (rVar == null) {
                rVar = (g8.r) this.f3501r.get();
            }
        }
    }

    @Override // i8.b
    public final void dispose() {
        if (this.p.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.f3501r.lazySet(null);
            t3.a aVar = this.l;
            aVar.getClass();
            Object obj = this.f3499j;
            if (obj == null) {
                obj = t3.a.f3473r;
            }
            aVar.o.remove(obj);
            if (aVar.decrementAndGet() == 0) {
                aVar.p.dispose();
            }
        }
    }

    @Override // g8.p
    public final void subscribe(g8.r rVar) {
        if (!this.f3500q.compareAndSet(false, true)) {
            l8.d.c(new IllegalStateException("Only one Observer allowed!"), rVar);
            return;
        }
        rVar.onSubscribe(this);
        AtomicReference atomicReference = this.f3501r;
        atomicReference.lazySet(rVar);
        if (this.p.get()) {
            atomicReference.lazySet(null);
        } else {
            a();
        }
    }
}
