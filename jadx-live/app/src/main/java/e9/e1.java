package e9;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e1 implements ListIterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ListIterator f1907j;
    public final /* synthetic */ f1 k;

    public e1(f1 f1Var, int i10) {
        this.k = f1Var;
        List list = f1Var.f1909j;
        if (i10 >= 0 && i10 <= f1Var.size()) {
            this.f1907j = list.listIterator(f1Var.size() - i10);
            return;
        }
        StringBuilder sbP = a5.a.p(i10, "Position index ", " must be in range [");
        sbP.append(new y9.f(0, f1Var.size()));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f1907j.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1907j.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f1907j.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return d0.h(this.k) - this.f1907j.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.f1907j.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return d0.h(this.k) - this.f1907j.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
