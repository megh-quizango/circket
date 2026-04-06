package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends n0 {
    public final transient u0 k;

    public c1(u0 u0Var) {
        this.k = u0Var;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        q0 q0VarListIterator = ((s0) this.k.n.values()).listIterator(0);
        while (q0VarListIterator.hasNext()) {
            i10 = ((n0) q0VarListIterator.next()).b(i10, objArr);
        }
        return i10;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.k.c(obj);
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        u0 u0Var = this.k;
        u0Var.getClass();
        return new z0(u0Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.k.o;
    }
}
