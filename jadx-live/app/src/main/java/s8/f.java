package s8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f3304j;
    public final /* synthetic */ g k;

    public f(g gVar) {
        this.k = gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object obj = this.k.k;
        this.f3304j = obj;
        return !(obj == x8.l.f3995j);
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            if (this.f3304j == null) {
                this.f3304j = this.k.k;
            }
            Object obj = this.f3304j;
            if (obj == x8.l.f3995j) {
                throw new NoSuchElementException();
            }
            if (obj instanceof x8.k) {
                throw x8.h.d(((x8.k) obj).f3994j);
            }
            this.f3304j = null;
            return obj;
        } catch (Throwable th) {
            this.f3304j = null;
            throw th;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Read only iterator");
    }
}
