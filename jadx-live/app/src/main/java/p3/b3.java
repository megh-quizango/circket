package p3;

import java.util.AbstractMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f2831a = new TreeMap();

    public final Map a() {
        return new y1(this, this.f2831a.values());
    }

    public final Map.Entry b(Long l) {
        Map.Entry entryFloorEntry = this.f2831a.floorEntry(new g0(l, 2));
        if (entryFloorEntry == null) {
            return null;
        }
        i2 i2Var = ((a3) entryFloorEntry.getValue()).f2828j;
        i2Var.getClass();
        if (!i2Var.f2843j.e(l) || i2Var.k.e(l)) {
            return null;
        }
        return (Map.Entry) entryFloorEntry.getValue();
    }

    public final void c(i2 i2Var, Object obj) {
        h0 h0Var = i2Var.f2843j;
        h0 h0Var2 = i2Var.k;
        boolean zEquals = h0Var.equals(h0Var2);
        h0 h0Var3 = i2Var.f2843j;
        if (zEquals) {
            return;
        }
        obj.getClass();
        boolean zEquals2 = h0Var3.equals(h0Var2);
        TreeMap treeMap = this.f2831a;
        if (!zEquals2) {
            Map.Entry entryLowerEntry = treeMap.lowerEntry(h0Var3);
            if (entryLowerEntry != null) {
                i2 i2Var2 = ((a3) entryLowerEntry.getValue()).f2828j;
                h0 h0Var4 = i2Var2.k;
                h0 h0Var5 = i2Var2.k;
                if (h0Var4.compareTo(h0Var3) > 0) {
                    if (h0Var5.compareTo(h0Var2) > 0) {
                        d(h0Var2, h0Var5, ((a3) entryLowerEntry.getValue()).k);
                    }
                    d(i2Var2.f2843j, h0Var3, ((a3) entryLowerEntry.getValue()).k);
                }
            }
            Map.Entry entryLowerEntry2 = treeMap.lowerEntry(h0Var2);
            if (entryLowerEntry2 != null) {
                a3 a3Var = (a3) entryLowerEntry2.getValue();
                if (a3Var.f2828j.k.compareTo(h0Var2) > 0) {
                    d(h0Var2, a3Var.f2828j.k, ((a3) entryLowerEntry2.getValue()).k);
                }
            }
            treeMap.subMap(h0Var3, h0Var2).clear();
        }
        treeMap.put(h0Var3, new a3(i2Var, obj));
    }

    public final void d(h0 h0Var, h0 h0Var2, Object obj) {
        this.f2831a.put(h0Var, new a3(new i2(h0Var, h0Var2), obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b3)) {
            return false;
        }
        return ((AbstractMap) a()).equals(((b3) obj).a());
    }

    public final int hashCode() {
        return ((AbstractMap) a()).hashCode();
    }

    public final String toString() {
        return this.f2831a.values().toString();
    }
}
