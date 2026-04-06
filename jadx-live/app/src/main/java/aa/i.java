package aa;

import d9.r0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends j implements Iterator, i9.e, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f155j;
    public Object k;
    public Iterator l;
    public i9.e m;

    @Override // aa.j
    public final void a(i9.e frame, Object obj) {
        this.k = obj;
        this.f155j = 3;
        this.m = frame;
        j9.a aVar = j9.a.f2417j;
        kotlin.jvm.internal.s.g(frame, "frame");
    }

    @Override // aa.j
    public final Object b(Iterator it, i9.e eVar) {
        if (!it.hasNext()) {
            return r0.f1833a;
        }
        this.l = it;
        this.f155j = 2;
        this.m = eVar;
        return j9.a.f2417j;
    }

    public final RuntimeException c() {
        int i10 = this.f155j;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f155j);
    }

    @Override // i9.e
    public final i9.j getContext() {
        return i9.k.f2339j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i10 = this.f155j;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator it = this.l;
                kotlin.jvm.internal.s.d(it);
                if (it.hasNext()) {
                    this.f155j = 2;
                    return true;
                }
                this.l = null;
            }
            this.f155j = 5;
            i9.e eVar = this.m;
            kotlin.jvm.internal.s.d(eVar);
            this.m = null;
            int i11 = d9.u.f1836j;
            eVar.resumeWith(r0.f1833a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f155j;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f155j = 1;
            Iterator it = this.l;
            kotlin.jvm.internal.s.d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw c();
        }
        this.f155j = 0;
        Object obj = this.k;
        this.k = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        com.bumptech.glide.d.p0(obj);
        this.f155j = 4;
    }
}
