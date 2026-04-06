package e9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f1923j;
    public int k;

    public v0(Iterator<Object> iterator) {
        kotlin.jvm.internal.s.g(iterator, "iterator");
        this.f1923j = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1923j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.k;
        this.k = i10 + 1;
        if (i10 >= 0) {
            return new t0(i10, this.f1923j.next());
        }
        d0.m();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
