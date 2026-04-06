package p3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f2832j;
    public Object k = null;
    public Collection l = null;
    public Iterator m = n1.f2846j;
    public final /* synthetic */ c n;
    public final /* synthetic */ int o;

    public d(c cVar, int i10) {
        this.o = i10;
        this.n = cVar;
        this.f2832j = cVar.n.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2832j.hasNext() || this.m.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.m.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f2832j.next();
            this.k = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.l = collection;
            this.m = collection.iterator();
        }
        Object obj = this.k;
        Object next = this.m.next();
        switch (this.o) {
            case 0:
                return next;
            default:
                return new o0(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.m.remove();
        Collection collection = this.l;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f2832j.remove();
        }
        c cVar = this.n;
        cVar.o--;
    }
}
