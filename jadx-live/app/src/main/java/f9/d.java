package f9;

import f9.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2036j;

    public d(c backing) {
        s.g(backing, "backing");
        this.f2036j = backing;
    }

    @Override // e9.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        s.g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        s.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f2036j.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection elements) {
        s.g(elements, "elements");
        return this.f2036j.e(elements);
    }

    @Override // f9.a
    public final boolean containsEntry(Map.Entry element) {
        s.g(element, "element");
        return this.f2036j.f(element);
    }

    @Override // e9.m
    public final int getSize() {
        return this.f2036j.f2029r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f2036j.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        c cVar = this.f2036j;
        cVar.getClass();
        return new c.b(cVar);
    }

    @Override // f9.a
    public final boolean remove(Map.Entry element) {
        s.g(element, "element");
        c cVar = this.f2036j;
        cVar.getClass();
        cVar.c();
        int iH = cVar.h(element.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = cVar.k;
        s.d(objArr);
        if (!s.b(objArr[iH], element.getValue())) {
            return false;
        }
        cVar.l(iH);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        s.g(elements, "elements");
        this.f2036j.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        s.g(elements, "elements");
        this.f2036j.c();
        return super.retainAll(elements);
    }
}
