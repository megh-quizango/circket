package p3;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class q extends AbstractCollection {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2850j;
    public final Object k;

    public /* synthetic */ q(Object obj, int i10) {
        this.f2850j = i10;
        this.k = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f2850j) {
            case 0:
                ((r) this.k).clear();
                break;
            case 1:
                ((c) this.k).clear();
                break;
            case 2:
                ((a0) this.k).clear();
                break;
            default:
                ((AbstractMap) this.k).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f2850j) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                r rVar = (r) this.k;
                Object key = entry.getKey();
                Object value = entry.getValue();
                Collection collection = (Collection) rVar.b().get(key);
                return collection != null && collection.contains(value);
            case 1:
                return ((c) this.k).c(obj);
            case 2:
            default:
                return super.contains(obj);
            case 3:
                return ((AbstractMap) this.k).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f2850j) {
            case 3:
                return ((AbstractMap) this.k).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f2850j) {
            case 0:
                return ((r) this.k).h();
            case 1:
                return new d((c) this.k, 0);
            case 2:
                a0 a0Var = (a0) this.k;
                Map mapC = a0Var.c();
                return mapC != null ? mapC.values().iterator() : new x(a0Var, 2);
            default:
                return new w1(((AbstractMap) this.k).entrySet().iterator(), 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f2850j) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((r) this.k).remove(entry.getKey(), entry.getValue());
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.k;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry2 : abstractMap.entrySet()) {
                        if (ea.f0.t(obj, entry2.getValue())) {
                            abstractMap.remove(entry2.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f2850j) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.k;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f2850j) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.k;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f2850j) {
            case 0:
                return ((r) this.k).size();
            case 1:
                return ((c) this.k).o;
            case 2:
                return ((a0) this.k).size();
            default:
                return ((AbstractMap) this.k).size();
        }
    }

    public q(AbstractMap abstractMap) {
        this.f2850j = 3;
        this.k = abstractMap;
    }
}
