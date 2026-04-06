package p3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r implements z1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Collection f2852j;
    public transient Set k;
    public transient Collection l;
    public transient Map m;

    @Override // p3.z1
    public Collection a() {
        Collection collection = this.f2852j;
        if (collection != null) {
            return collection;
        }
        Collection collectionE = e();
        this.f2852j = collectionE;
        return collectionE;
    }

    @Override // p3.z1
    public Map b() {
        Map map = this.m;
        if (map != null) {
            return map;
        }
        Map mapD = d();
        this.m = mapD;
        return mapD;
    }

    public boolean c(Object obj) {
        Iterator it = b().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map d();

    public abstract Collection e();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z1) {
            return b().equals(((z1) obj).b());
        }
        return false;
    }

    public abstract Set f();

    public abstract Collection g();

    public abstract Iterator h();

    public final int hashCode() {
        return b().hashCode();
    }

    public final void i(String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        get(str).addAll(arrayList);
    }

    @Override // p3.z1
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // p3.z1
    public Set keySet() {
        Set set = this.k;
        if (set != null) {
            return set;
        }
        Set setF = f();
        this.k = setF;
        return setF;
    }

    @Override // p3.z1
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return b().toString();
    }

    @Override // p3.z1
    public Collection values() {
        Collection collection = this.l;
        if (collection != null) {
            return collection;
        }
        Collection collectionG = g();
        this.l = collectionG;
        return collectionG;
    }
}
