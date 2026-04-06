package s8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f3351j;
    public final g8.p k;
    public Object l;
    public boolean m = true;
    public boolean n = true;
    public Throwable o;
    public boolean p;

    public i(g8.p pVar, j jVar) {
        this.k = pVar;
        this.f3351j = jVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Throwable th = this.o;
        if (th != null) {
            throw x8.h.d(th);
        }
        if (!this.m) {
            return false;
        }
        if (!this.n) {
            return true;
        }
        j jVar = this.f3351j;
        AtomicInteger atomicInteger = jVar.l;
        if (!this.p) {
            this.p = true;
            atomicInteger.set(1);
            new w4(this.k).subscribe(jVar);
        }
        try {
            atomicInteger.set(1);
            g8.k kVar = (g8.k) jVar.k.take();
            Object obj = kVar.f2178a;
            if (obj == null || (obj instanceof x8.k)) {
                this.m = false;
                if (obj == null) {
                    return false;
                }
                Throwable thA = kVar.a();
                this.o = thA;
                throw x8.h.d(thA);
            }
            this.n = false;
            if (obj == null || (obj instanceof x8.k)) {
                obj = null;
            }
            this.l = obj;
            return true;
        } catch (InterruptedException e) {
            jVar.dispose();
            this.o = e;
            throw x8.h.d(e);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Throwable th = this.o;
        if (th != null) {
            throw x8.h.d(th);
        }
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements");
        }
        this.n = true;
        return this.l;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Read only iterator");
    }
}
