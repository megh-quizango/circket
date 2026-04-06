package e9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1905j;
    public final /* synthetic */ g k;

    public d(g gVar) {
        this.k = gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1905j < this.k.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f1905j;
        this.f1905j = i10 + 1;
        return this.k.get(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
