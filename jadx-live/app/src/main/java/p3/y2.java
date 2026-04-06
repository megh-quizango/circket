package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends i1 {
    public final transient Object m;

    public y2(Object obj) {
        obj.getClass();
        this.m = obj;
    }

    @Override // p3.i1, p3.n0
    public final s0 a() {
        return s0.n(this.m);
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        objArr[i10] = this.m;
        return i10 + 1;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.m.equals(obj);
    }

    @Override // p3.n0
    public final boolean f() {
        return false;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return new o1(this.m);
    }

    @Override // p3.i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.m.toString() + ']';
    }
}
