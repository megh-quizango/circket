package p3;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends n0 {
    public final u0 k;

    public b1(u0 u0Var) {
        this.k = u0Var;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) this.k.b().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        u0 u0Var = this.k;
        u0Var.getClass();
        return new y0(u0Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.k.o;
    }
}
