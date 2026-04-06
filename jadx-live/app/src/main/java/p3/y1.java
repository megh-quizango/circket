package p3;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends AbstractMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2872j = 0;
    public final Object k;
    public final Object l;

    public y1(b3 b3Var, Collection collection) {
        this.l = b3Var;
        this.k = collection;
    }

    public final void a() {
        v.d(b());
    }

    public final Iterator b() {
        switch (this.f2872j) {
            case 0:
                Iterator it = ((Map) this.k).entrySet().iterator();
                x1 x1Var = (x1) this.l;
                x1Var.getClass();
                return new l1(it, new u1(x1Var, 1));
            default:
                return ((Iterable) this.k).iterator();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        switch (this.f2872j) {
            case 0:
                ((Map) this.k).clear();
                break;
            default:
                a();
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f2872j) {
            case 0:
                return ((Map) this.k).containsKey(obj);
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new e(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        switch (this.f2872j) {
            case 0:
                Map map = (Map) this.k;
                Object obj2 = map.get(obj);
                if (obj2 != null || map.containsKey(obj)) {
                    return ((x1) this.l).a(obj, obj2);
                }
                return null;
            default:
                if (obj instanceof i2) {
                    i2 i2Var = (i2) obj;
                    a3 a3Var = (a3) ((b3) this.l).f2831a.get(i2Var.f2843j);
                    if (a3Var != null && a3Var.f2828j.equals(i2Var)) {
                        return a3Var.k;
                    }
                }
                return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        switch (this.f2872j) {
            case 0:
                return ((Map) this.k).keySet();
            default:
                return super.keySet();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        switch (this.f2872j) {
            case 0:
                Map map = (Map) this.k;
                if (map.containsKey(obj)) {
                    return ((x1) this.l).a(obj, map.remove(obj));
                }
                return null;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.f2872j) {
            case 0:
                return ((Map) this.k).size();
            default:
                return ((b3) this.l).f2831a.size();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        switch (this.f2872j) {
            case 0:
                return new q(this);
            default:
                return super.values();
        }
    }

    public y1(Map map, x1 x1Var) {
        map.getClass();
        this.k = map;
        this.l = x1Var;
    }
}
