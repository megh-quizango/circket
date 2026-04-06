package p3;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class f implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2837j = 0;
    public final Iterator k;
    public Object l;
    public final /* synthetic */ Object m;

    public f(o oVar) {
        this.m = oVar;
        Collection collection = oVar.k;
        this.l = collection;
        this.k = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        o oVar = (o) this.m;
        oVar.b();
        if (oVar.k != ((Collection) this.l)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2837j) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.k.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2837j) {
            case 0:
                Map.Entry entry = (Map.Entry) this.k.next();
                this.l = (Collection) entry.getValue();
                return ((g) this.m).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.k.next();
                this.l = entry2;
                return entry2.getKey();
            default:
                a();
                return this.k.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2837j) {
            case 0:
                com.bumptech.glide.d.A(((Collection) this.l) != null, "no calls to next() since the last call to remove()");
                this.k.remove();
                ((g) this.m).m.o -= ((Collection) this.l).size();
                ((Collection) this.l).clear();
                this.l = null;
                break;
            case 1:
                com.bumptech.glide.d.A(((Map.Entry) this.l) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.l).getValue();
                this.k.remove();
                ((h) this.m).l.o -= collection.size();
                collection.clear();
                this.l = null;
                break;
            default:
                this.k.remove();
                o oVar = (o) this.m;
                c cVar = oVar.n;
                cVar.o--;
                oVar.c();
                break;
        }
    }

    public f(o oVar, ListIterator listIterator) {
        this.m = oVar;
        this.l = oVar.k;
        this.k = listIterator;
    }

    public f(h hVar, Iterator it) {
        this.k = it;
        this.m = hVar;
    }

    public f(g gVar) {
        this.m = gVar;
        this.k = gVar.l.entrySet().iterator();
    }
}
