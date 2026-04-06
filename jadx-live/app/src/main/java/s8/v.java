package s8;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends AtomicBoolean implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3490j;
    public final int k;
    public final int l;
    public final Callable m;
    public i8.b n;
    public final ArrayDeque o = new ArrayDeque();
    public long p;

    public v(g8.r rVar, int i10, int i11, Callable callable) {
        this.f3490j = rVar;
        this.k = i10;
        this.l = i11;
        this.m = callable;
    }

    @Override // i8.b
    public final void dispose() {
        this.n.dispose();
    }

    @Override // g8.r
    public final void onComplete() {
        while (true) {
            ArrayDeque arrayDeque = this.o;
            boolean zIsEmpty = arrayDeque.isEmpty();
            g8.r rVar = this.f3490j;
            if (zIsEmpty) {
                rVar.onComplete();
                return;
            }
            rVar.onNext(arrayDeque.poll());
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        this.o.clear();
        this.f3490j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        long j10 = this.p;
        this.p = 1 + j10;
        long j11 = j10 % ((long) this.l);
        g8.r rVar = this.f3490j;
        ArrayDeque arrayDeque = this.o;
        if (j11 == 0) {
            try {
                Object objCall = this.m.call();
                m8.i.b(objCall, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                arrayDeque.offer((Collection) objCall);
            } catch (Throwable th) {
                arrayDeque.clear();
                this.n.dispose();
                rVar.onError(th);
                return;
            }
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            Collection collection = (Collection) it.next();
            collection.add(obj);
            if (this.k <= collection.size()) {
                it.remove();
                rVar.onNext(collection);
            }
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.n, bVar)) {
            this.n = bVar;
            this.f3490j.onSubscribe(this);
        }
    }
}
