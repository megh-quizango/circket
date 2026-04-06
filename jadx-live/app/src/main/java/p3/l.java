package p3;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class l extends g implements SortedMap {
    public SortedSet n;
    public final /* synthetic */ b2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b2 b2Var, SortedMap sortedMap) {
        super(b2Var, sortedMap);
        this.o = b2Var;
    }

    public SortedSet b() {
        return new m(this.o, d());
    }

    @Override // p3.g, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.n;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.n = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.l;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new l(this.o, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new l(this.o, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new l(this.o, d().tailMap(obj));
    }
}
