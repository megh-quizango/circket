package p3;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w2 extends v2 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f2864j).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f2864j.iterator();
        it.getClass();
        o3.o oVar = this.k;
        oVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (oVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new w2(((SortedSet) this.f2864j).headSet(obj), this.k);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f2864j;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.k.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new w2(((SortedSet) this.f2864j).subSet(obj, obj2), this.k);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new w2(((SortedSet) this.f2864j).tailSet(obj), this.k);
    }
}
