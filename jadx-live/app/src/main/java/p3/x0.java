package p3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 implements Map, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient m2 f2868j;
    public transient n2 k;
    public transient o2 l;

    public static x0 a(Map map) {
        if ((map instanceof x0) && !(map instanceof SortedMap)) {
            return (x0) map;
        }
        Set setEntrySet = map.entrySet();
        w0 w0Var = new w0(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        w0Var.c(setEntrySet);
        return w0Var.a(true);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final i1 entrySet() {
        m2 m2Var = this.f2868j;
        if (m2Var != null) {
            return m2Var;
        }
        p2 p2Var = (p2) this;
        m2 m2Var2 = new m2(p2Var, p2Var.n, p2Var.o);
        this.f2868j = m2Var2;
        return m2Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final i1 keySet() {
        n2 n2Var = this.k;
        if (n2Var != null) {
            return n2Var;
        }
        p2 p2Var = (p2) this;
        n2 n2Var2 = new n2(p2Var, new o2(p2Var.n, 0, p2Var.o));
        this.k = n2Var2;
        return n2Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final n0 values() {
        o2 o2Var = this.l;
        if (o2Var != null) {
            return o2Var;
        }
        p2 p2Var = (p2) this;
        o2 o2Var2 = new o2(p2Var.n, 1, p2Var.o);
        this.l = o2Var2;
        return o2Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return v.g(this, obj);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return v.l(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((p2) this).size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return v.u(this);
    }
}
