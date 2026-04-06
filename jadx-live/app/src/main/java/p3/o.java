package p3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class o extends AbstractCollection implements List {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2847j;
    public Collection k;
    public final o l;
    public final Collection m;
    public final /* synthetic */ c n;
    public final /* synthetic */ c o;

    public o(c cVar, Object obj, List list, o oVar) {
        this.o = cVar;
        this.n = cVar;
        this.f2847j = obj;
        this.k = list;
        this.l = oVar;
        this.m = oVar == null ? null : oVar.k;
    }

    public final void a() {
        o oVar = this.l;
        if (oVar != null) {
            oVar.a();
        } else {
            this.n.n.put(this.f2847j, this.k);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.k.isEmpty();
        boolean zAdd = this.k.add(obj);
        if (zAdd) {
            this.n.o++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.k.addAll(collection);
        if (zAddAll) {
            this.n.o += this.k.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        o oVar = this.l;
        if (oVar != null) {
            oVar.b();
            if (oVar.k != this.m) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.k.isEmpty() || (collection = (Collection) this.n.n.get(this.f2847j)) == null) {
                return;
            }
            this.k = collection;
        }
    }

    public final void c() {
        o oVar = this.l;
        if (oVar != null) {
            oVar.c();
        } else if (this.k.isEmpty()) {
            this.n.n.remove(this.f2847j);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.k.clear();
        this.n.o -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        b();
        return this.k.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        b();
        return this.k.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.k.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        b();
        return ((List) this.k).get(i10);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        b();
        return this.k.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.k).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        b();
        return new f(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.k).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new n(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.k.remove(obj);
        if (zRemove) {
            c cVar = this.n;
            cVar.o--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.k.removeAll(collection);
        if (zRemoveAll) {
            this.n.o += this.k.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.k.retainAll(collection);
        if (zRetainAll) {
            this.n.o += this.k.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        b();
        return ((List) this.k).set(i10, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        b();
        return this.k.size();
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        b();
        List listSubList = ((List) this.k).subList(i10, i11);
        o oVar = this.l;
        if (oVar == null) {
            oVar = this;
        }
        boolean z10 = listSubList instanceof RandomAccess;
        c cVar = this.o;
        Object obj = this.f2847j;
        return z10 ? new k(cVar, obj, listSubList, oVar) : new o(cVar, obj, listSubList, oVar);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.k.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        b();
        return new n(this, i10);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        b();
        Object objRemove = ((List) this.k).remove(i10);
        c cVar = this.o;
        cVar.o--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        b();
        boolean zIsEmpty = this.k.isEmpty();
        ((List) this.k).add(i10, obj);
        this.o.o++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.k).addAll(i10, collection);
        if (zAddAll) {
            this.o.o += this.k.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }
}
