package e9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1904j;
    public Object k;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f1904j;
        if (i10 == 0) {
            this.f1904j = 3;
            a();
            return this.f1904j == 1;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f1904j;
        if (i10 == 1) {
            this.f1904j = 0;
            return this.k;
        }
        if (i10 != 2) {
            this.f1904j = 3;
            a();
            if (this.f1904j == 1) {
                this.f1904j = 0;
                return this.k;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
