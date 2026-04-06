package aa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f150j = 0;
    public int k;
    public final Object l;

    public b(ra.p pVar) {
        this.l = pVar;
        this.k = pVar.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f150j) {
            case 0:
                Iterator it = (Iterator) this.l;
                while (this.k > 0 && it.hasNext()) {
                    it.next();
                    this.k--;
                }
                return it.hasNext();
            case 1:
                return this.k > 0 && ((Iterator) this.l).hasNext();
            default:
                return this.k > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f150j) {
            case 0:
                Iterator it = (Iterator) this.l;
                while (this.k > 0 && it.hasNext()) {
                    it.next();
                    this.k--;
                }
                return it.next();
            case 1:
                int i10 = this.k;
                if (i10 == 0) {
                    throw new NoSuchElementException();
                }
                this.k = i10 - 1;
                return ((Iterator) this.l).next();
            default:
                ra.p pVar = (ra.p) this.l;
                int iD = pVar.d();
                int i11 = this.k;
                this.k = i11 - 1;
                return pVar.g(iD - i11);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f150j) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(v vVar) {
        this.k = vVar.b;
        this.l = vVar.f162a.iterator();
    }

    public b(c cVar) {
        this.l = cVar.f151a.iterator();
        this.k = cVar.b;
    }
}
