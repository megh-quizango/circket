package s8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends z8.c implements Iterator {
    public g8.k k;
    public final Semaphore l = new Semaphore(0);
    public final AtomicReference m = new AtomicReference();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        g8.k kVar = this.k;
        if (kVar != null && (kVar.f2178a instanceof x8.k)) {
            throw x8.h.d(kVar.a());
        }
        if (kVar == null) {
            try {
                this.l.acquire();
                g8.k kVar2 = (g8.k) this.m.getAndSet(null);
                this.k = kVar2;
                if (kVar2.f2178a instanceof x8.k) {
                    throw x8.h.d(kVar2.a());
                }
            } catch (InterruptedException e) {
                dispose();
                this.k = new g8.k(new x8.k(e));
                throw x8.h.d(e);
            }
        }
        Object obj = this.k.f2178a;
        return (obj == null || (obj instanceof x8.k)) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object obj = this.k.f2178a;
        if (obj == null || (obj instanceof x8.k)) {
            obj = null;
        }
        this.k = null;
        return obj;
    }

    @Override // g8.r
    public final void onComplete() {
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.m.getAndSet((g8.k) obj) == null) {
            this.l.release();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Read-only iterator.");
    }
}
