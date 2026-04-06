package s8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AtomicReference implements g8.r, Iterator, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u8.d f3253j;
    public final ReentrantLock k;
    public final Condition l;
    public volatile boolean m;
    public volatile Throwable n;

    public b(int i10) {
        this.f3253j = new u8.d(i10);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.k = reentrantLock;
        this.l = reentrantLock.newCondition();
    }

    public final void a() {
        ReentrantLock reentrantLock = this.k;
        reentrantLock.lock();
        try {
            this.l.signalAll();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // i8.b
    public final void dispose() {
        l8.c.a(this);
        a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (!l8.c.b((i8.b) get())) {
            boolean z10 = this.m;
            boolean zIsEmpty = this.f3253j.isEmpty();
            if (z10) {
                Throwable th = this.n;
                if (th != null) {
                    throw x8.h.d(th);
                }
                if (zIsEmpty) {
                    return false;
                }
            }
            if (!zIsEmpty) {
                return true;
            }
            try {
                this.k.lock();
                while (!this.m && this.f3253j.isEmpty() && !l8.c.b((i8.b) get())) {
                    try {
                        this.l.await();
                    } catch (Throwable th2) {
                        this.k.unlock();
                        throw th2;
                    }
                }
                this.k.unlock();
            } catch (InterruptedException e) {
                l8.c.a(this);
                a();
                throw x8.h.d(e);
            }
        }
        Throwable th3 = this.n;
        if (th3 == null) {
            return false;
        }
        throw x8.h.d(th3);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            return this.f3253j.poll();
        }
        throw new NoSuchElementException();
    }

    @Override // g8.r
    public final void onComplete() {
        this.m = true;
        a();
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.n = th;
        this.m = true;
        a();
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        this.f3253j.offer(obj);
        a();
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        l8.c.e(this, bVar);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
