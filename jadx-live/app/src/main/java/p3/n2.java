package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n2 extends i1 {
    public final transient x0 m;
    public final transient o2 n;

    public n2(x0 x0Var, o2 o2Var) {
        this.m = x0Var;
        this.n = o2Var;
    }

    @Override // p3.i1, p3.n0
    public final s0 a() {
        return this.n;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        return this.n.b(i10, objArr);
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.m.get(obj) != null;
    }

    @Override // p3.n0
    public final boolean f() {
        return true;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return this.n.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((p2) this.m).o;
    }
}
