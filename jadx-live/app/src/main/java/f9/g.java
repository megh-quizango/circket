package f9;

import e9.m;
import f9.c;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends m implements Set, Serializable {
    public static final g k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2039j;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(k kVar) {
        }
    }

    static {
        new a(null);
        c.f2025w.getClass();
        k = new g(c.f2026x);
    }

    public g(c backing) {
        s.g(backing, "backing");
        this.f2039j = backing;
    }

    @Override // e9.m, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f2039j.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        s.g(elements, "elements");
        this.f2039j.c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f2039j.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f2039j.containsKey(obj);
    }

    @Override // e9.m
    public final int getSize() {
        return this.f2039j.f2029r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f2039j.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        c cVar = this.f2039j;
        cVar.getClass();
        return new c.e(cVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        c cVar = this.f2039j;
        cVar.c();
        int iH = cVar.h(obj);
        if (iH < 0) {
            return false;
        }
        cVar.l(iH);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        s.g(elements, "elements");
        this.f2039j.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        s.g(elements, "elements");
        this.f2039j.c();
        return super.retainAll(elements);
    }

    public g() {
        this(new c());
    }

    public g(int i10) {
        this(new c(i10));
    }
}
