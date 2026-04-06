package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends c3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c3 f2874j;
    public c3 k = m1.m;

    public z0(u0 u0Var) {
        this.f2874j = ((s0) u0Var.n.values()).listIterator(0);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k.hasNext() || this.f2874j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.k.hasNext()) {
            this.k = ((n0) this.f2874j.next()).iterator();
        }
        return this.k.next();
    }
}
