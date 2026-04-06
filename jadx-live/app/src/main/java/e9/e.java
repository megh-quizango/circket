package e9;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e extends d implements ListIterator {
    public final /* synthetic */ g l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, int i10) {
        super(gVar);
        this.l = gVar;
        c cVar = g.Companion;
        int size = gVar.size();
        cVar.getClass();
        c.c(i10, size);
        this.f1905j = i10;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1905j > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1905j;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f1905j - 1;
        this.f1905j = i10;
        return this.l.get(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1905j - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
