package p3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends AbstractCollection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Collection f2865j;
    public final u1 k;

    public w(Collection collection, u1 u1Var) {
        collection.getClass();
        this.f2865j = collection;
        this.k = u1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f2865j.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f2865j.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f2865j.iterator();
        u1 u1Var = this.k;
        u1Var.getClass();
        return new l1(it, u1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f2865j.size();
    }
}
