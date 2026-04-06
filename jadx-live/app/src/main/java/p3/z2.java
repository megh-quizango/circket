package p3;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z2 implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Iterator f2875j;

    public z2(Iterator it) {
        it.getClass();
        this.f2875j = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2875j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f2875j.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f2875j.remove();
    }
}
