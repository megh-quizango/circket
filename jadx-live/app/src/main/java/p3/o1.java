package p3;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends c3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2849j;
    public boolean k;

    public o1(Object obj) {
        this.f2849j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.k;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.k) {
            throw new NoSuchElementException();
        }
        this.k = true;
        return this.f2849j;
    }
}
