package f1;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends ArrayMap {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1984j;

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final void clear() {
        this.f1984j = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final int hashCode() {
        if (this.f1984j == 0) {
            this.f1984j = super.hashCode();
        }
        return this.f1984j;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f1984j = 0;
        return super.put(obj, obj2);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final void putAll(SimpleArrayMap simpleArrayMap) {
        this.f1984j = 0;
        super.putAll(simpleArrayMap);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object removeAt(int i10) {
        this.f1984j = 0;
        return super.removeAt(i10);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object setValueAt(int i10, Object obj) {
        this.f1984j = 0;
        return super.setValueAt(i10, obj);
    }
}
