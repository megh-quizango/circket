package p3;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class m extends h implements SortedSet {
    public final /* synthetic */ b2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(b2 b2Var, SortedMap sortedMap) {
        super(b2Var, sortedMap);
        this.m = b2Var;
    }

    public SortedMap a() {
        return (SortedMap) this.k;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new m(this.m, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new m(this.m, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new m(this.m, a().tailMap(obj));
    }
}
