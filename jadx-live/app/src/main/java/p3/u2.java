package p3;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u2 extends x2 {
    public final /* synthetic */ int k;
    public final /* synthetic */ Set l;
    public final /* synthetic */ Set m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2(Set set, Set set2, int i10) {
        super(1);
        this.k = i10;
        this.l = set;
        this.m = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.k) {
            case 0:
                return this.l.contains(obj) || this.m.contains(obj);
            default:
                return this.l.contains(obj) && this.m.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.k) {
            case 1:
                return this.l.containsAll(collection) && this.m.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.k) {
            case 0:
                return this.l.isEmpty() && this.m.isEmpty();
            default:
                return Collections.disjoint(this.m, this.l);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.k) {
            case 0:
                return new t2(this);
            default:
                return new k1(this);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.k) {
            case 0:
                Set set = this.l;
                int size = set.size();
                Iterator it = this.m.iterator();
                while (it.hasNext()) {
                    if (!set.contains(it.next())) {
                        size++;
                    }
                }
                return size;
            default:
                Iterator it2 = this.l.iterator();
                int i10 = 0;
                while (it2.hasNext()) {
                    if (this.m.contains(it2.next())) {
                        i10++;
                    }
                }
                return i10;
        }
    }
}
