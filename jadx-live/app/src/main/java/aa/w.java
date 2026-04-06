package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f163j;
    public final /* synthetic */ x k;

    public w(x xVar) {
        this.k = xVar;
        this.f163j = xVar.f164a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f163j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.k.b.invoke(this.f163j.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
