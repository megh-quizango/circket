package e9;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f1 extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f1909j;

    public f1(List<Object> delegate) {
        kotlin.jvm.internal.s.g(delegate, "delegate");
        this.f1909j = delegate;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        if (i10 >= 0 && i10 <= d0.h(this)) {
            return this.f1909j.get(d0.h(this) - i10);
        }
        StringBuilder sbP = a5.a.p(i10, "Element index ", " must be in range [");
        sbP.append(new y9.f(0, d0.h(this)));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.f1909j.size();
    }

    @Override // e9.g, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new e1(this, 0);
    }

    @Override // e9.g, java.util.List
    public final ListIterator listIterator() {
        return new e1(this, 0);
    }

    @Override // e9.g, java.util.List
    public final ListIterator listIterator(int i10) {
        return new e1(this, i10);
    }
}
