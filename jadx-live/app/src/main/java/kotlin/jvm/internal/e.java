package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f2471j;
    public int k;

    public e(Object[] array) {
        s.g(array, "array");
        this.f2471j = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.f2471j.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            Object[] objArr = this.f2471j;
            int i10 = this.k;
            this.k = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.k--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
