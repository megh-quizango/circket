package s8;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r9 extends AtomicBoolean implements g8.r, i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3456j;
    public final long k;
    public final long l;
    public final int m;
    public long o;
    public volatile boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f3457q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i8.b f3458r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicInteger f3459s = new AtomicInteger();
    public final ArrayDeque n = new ArrayDeque();

    public r9(g8.r rVar, long j10, long j11, int i10) {
        this.f3456j = rVar;
        this.k = j10;
        this.l = j11;
        this.m = i10;
    }

    @Override // i8.b
    public final void dispose() {
        this.p = true;
    }

    @Override // g8.r
    public final void onComplete() {
        while (true) {
            ArrayDeque arrayDeque = this.n;
            if (arrayDeque.isEmpty()) {
                this.f3456j.onComplete();
                return;
            }
            ((c9.f) arrayDeque.poll()).onComplete();
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        while (true) {
            ArrayDeque arrayDeque = this.n;
            if (arrayDeque.isEmpty()) {
                this.f3456j.onError(th);
                return;
            }
            ((c9.f) arrayDeque.poll()).onError(th);
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        ArrayDeque arrayDeque = this.n;
        long j10 = this.o;
        long j11 = this.l;
        if (j10 % j11 == 0 && !this.p) {
            this.f3459s.getAndIncrement();
            c9.f fVar = new c9.f(this.m, this);
            arrayDeque.offer(fVar);
            this.f3456j.onNext(fVar);
        }
        long j12 = this.f3457q + 1;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((c9.f) it.next()).onNext(obj);
        }
        if (j12 >= this.k) {
            ((c9.f) arrayDeque.poll()).onComplete();
            if (arrayDeque.isEmpty() && this.p) {
                this.f3458r.dispose();
                return;
            }
            this.f3457q = j12 - j11;
        } else {
            this.f3457q = j12;
        }
        this.o = j10 + 1;
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.f3458r, bVar)) {
            this.f3458r = bVar;
            this.f3456j.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3459s.decrementAndGet() == 0 && this.p) {
            this.f3458r.dispose();
        }
    }
}
