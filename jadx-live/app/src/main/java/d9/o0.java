package d9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short[] f1830j;
    public int k;

    public o0(short[] array) {
        kotlin.jvm.internal.s.g(array, "array");
        this.f1830j = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.f1830j.length;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.k;
        short[] sArr = this.f1830j;
        if (i10 >= sArr.length) {
            throw new NoSuchElementException(String.valueOf(this.k));
        }
        this.k = i10 + 1;
        return new n0(sArr[i10]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
