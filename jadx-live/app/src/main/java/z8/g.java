package z8;

import g8.i;
import g8.r;
import g8.x;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import x8.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g extends a implements r, i, x, g8.c {
    public final r n;
    public final AtomicReference o;

    public g() {
        this(f.f4104j);
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this.o);
    }

    @Override // g8.r
    public final void onComplete() {
        CountDownLatch countDownLatch = this.f4099j;
        if (!this.m) {
            this.m = true;
            if (this.o.get() == null) {
                this.l.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            Thread.currentThread();
            this.n.onComplete();
        } finally {
            countDownLatch.countDown();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        CountDownLatch countDownLatch = this.f4099j;
        boolean z10 = this.m;
        n nVar = this.l;
        if (!z10) {
            this.m = true;
            if (this.o.get() == null) {
                nVar.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            Thread.currentThread();
            if (th == null) {
                nVar.add(new NullPointerException("onError received a null Throwable"));
            } else {
                nVar.add(th);
            }
            this.n.onError(th);
            countDownLatch.countDown();
        } catch (Throwable th2) {
            countDownLatch.countDown();
            throw th2;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        boolean z10 = this.m;
        n nVar = this.l;
        if (!z10) {
            this.m = true;
            if (this.o.get() == null) {
                nVar.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        Thread.currentThread();
        this.k.add(obj);
        if (obj == null) {
            nVar.add(new NullPointerException("onNext received a null value"));
        }
        this.n.onNext(obj);
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        AtomicReference atomicReference;
        Thread.currentThread();
        n nVar = this.l;
        if (bVar == null) {
            nVar.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        do {
            atomicReference = this.o;
            if (atomicReference.compareAndSet(null, bVar)) {
                this.n.onSubscribe(bVar);
                return;
            }
        } while (atomicReference.get() == null);
        bVar.dispose();
        if (atomicReference.get() != l8.c.f2560j) {
            nVar.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
        }
    }

    @Override // g8.i, g8.x
    public final void onSuccess(Object obj) {
        onNext(obj);
        onComplete();
    }

    public g(r rVar) {
        this.o = new AtomicReference();
        this.n = rVar;
    }
}
