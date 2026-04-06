package p3;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g extends AbstractMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient e f2840j;
    public transient q k;
    public final transient Map l;
    public final /* synthetic */ c m;

    public g(c cVar, Map map) {
        this.m = cVar;
        this.l = map;
    }

    public final o0 a(Map.Entry entry) {
        Object key = entry.getKey();
        List list = (List) ((Collection) entry.getValue());
        boolean z10 = list instanceof RandomAccess;
        c cVar = this.m;
        return new o0(key, z10 ? new k(cVar, key, list, null) : new o(cVar, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        c cVar = this.m;
        if (this.l == cVar.n) {
            cVar.clear();
        } else {
            v.d(new f(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.l;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        e eVar = this.f2840j;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this, 0);
        this.f2840j = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.l.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.l;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z10 = list instanceof RandomAccess;
        c cVar = this.m;
        return z10 ? new k(cVar, obj, list, null) : new o(cVar, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.l.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.m.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.l.remove(obj);
        if (collection == null) {
            return null;
        }
        c cVar = this.m;
        Collection collectionJ = cVar.j();
        collectionJ.addAll(collection);
        cVar.o -= collection.size();
        collection.clear();
        return collectionJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.l.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.l.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        q qVar = this.k;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this);
        this.k = qVar2;
        return qVar2;
    }
}
