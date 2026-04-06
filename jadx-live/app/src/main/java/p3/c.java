package p3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends r implements p1, Serializable {
    public final transient Map n;
    public transient int o;

    public c(Map map) {
        com.bumptech.glide.d.m(map.isEmpty());
        this.n = map;
    }

    @Override // p3.z1
    public final void clear() {
        Map map = this.n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.o = 0;
    }

    @Override // p3.r
    public Map d() {
        return new g(this, this.n);
    }

    @Override // p3.r
    public final Collection e() {
        return new q(this, 0);
    }

    @Override // p3.r
    public Set f() {
        return new h(this, this.n);
    }

    @Override // p3.r
    public final Collection g() {
        return new q(this, 1);
    }

    @Override // p3.r
    public final Iterator h() {
        return new d(this, 1);
    }

    public abstract Collection j();

    @Override // p3.z1
    public final boolean put(Object obj, Object obj2) {
        Map map = this.n;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.o++;
            return true;
        }
        Collection collectionJ = j();
        if (!collectionJ.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.o++;
        map.put(obj, collectionJ);
        return true;
    }

    @Override // p3.z1
    public final int size() {
        return this.o;
    }

    @Override // p3.z1
    public final List get(Object obj) {
        Collection collectionJ = (Collection) this.n.get(obj);
        if (collectionJ == null) {
            collectionJ = j();
        }
        List list = (List) collectionJ;
        return list instanceof RandomAccess ? new k(this, obj, list, null) : new o(this, obj, list, null);
    }
}
