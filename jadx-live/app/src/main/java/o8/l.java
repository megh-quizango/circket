package o8;

import g8.r;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends CountDownLatch implements r, Future, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f2761j;
    public Throwable k;
    public final AtomicReference l;

    public l() {
        super(1);
        this.l = new AtomicReference();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        l8.c cVar;
        while (true) {
            AtomicReference atomicReference = this.l;
            i8.b bVar = (i8.b) atomicReference.get();
            if (bVar == this || bVar == (cVar = l8.c.f2560j)) {
                return false;
            }
            while (!atomicReference.compareAndSet(bVar, cVar)) {
                if (atomicReference.get() != bVar) {
                    break;
                }
            }
            if (bVar != null) {
                bVar.dispose();
            }
            countDown();
            return true;
        }
    }

    @Override // i8.b
    public final void dispose() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.k;
        if (th == null) {
            return this.f2761j;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return l8.c.b((i8.b) this.l.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return getCount() == 0;
    }

    @Override // g8.r
    public final void onComplete() {
        if (this.f2761j == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        while (true) {
            AtomicReference atomicReference = this.l;
            i8.b bVar = (i8.b) atomicReference.get();
            if (bVar == this || bVar == l8.c.f2560j) {
                return;
            }
            while (!atomicReference.compareAndSet(bVar, this)) {
                if (atomicReference.get() != bVar) {
                    break;
                }
            }
            countDown();
            return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0026, code lost:
    
        com.bumptech.glide.d.d0(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        return;
     */
    @Override // g8.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(java.lang.Throwable r4) {
        /*
            r3 = this;
            java.lang.Throwable r0 = r3.k
            if (r0 != 0) goto L2a
            r3.k = r4
        L6:
            java.util.concurrent.atomic.AtomicReference r0 = r3.l
            java.lang.Object r1 = r0.get()
            i8.b r1 = (i8.b) r1
            if (r1 == r3) goto L26
            l8.c r2 = l8.c.f2560j
            if (r1 != r2) goto L15
            goto L26
        L15:
            boolean r2 = r0.compareAndSet(r1, r3)
            if (r2 == 0) goto L1f
            r3.countDown()
            return
        L1f:
            java.lang.Object r2 = r0.get()
            if (r2 == r1) goto L15
            goto L6
        L26:
            com.bumptech.glide.d.d0(r4)
            return
        L2a:
            com.bumptech.glide.d.d0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o8.l.onError(java.lang.Throwable):void");
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.f2761j == null) {
            this.f2761j = obj;
        } else {
            ((i8.b) this.l.get()).dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this.l, bVar);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0 && !await(j10, timeUnit)) {
            throw new TimeoutException(x8.h.c(j10, timeUnit));
        }
        if (!isCancelled()) {
            Throwable th = this.k;
            if (th == null) {
                return this.f2761j;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
