package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends i1 {
    public final /* synthetic */ int m;
    public final /* synthetic */ g1 n;

    public /* synthetic */ f1(g1 g1Var, int i10) {
        this.m = i10;
        this.n = g1Var;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        return a().b(i10, objArr);
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.m) {
            case 0:
                if (!(obj instanceof f2)) {
                    return false;
                }
                f2 f2Var = (f2) obj;
                if (f2Var.a() <= 0) {
                    return false;
                }
                return ((q2) this.n).n.b(f2Var.f2839a) == f2Var.a();
            default:
                return ((q2) this.n).contains(obj);
        }
    }

    @Override // p3.n0
    public final boolean f() {
        switch (this.m) {
            case 0:
                this.n.getClass();
                return false;
            default:
                return true;
        }
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return a().listIterator(0);
    }

    @Override // p3.i1, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.m) {
            case 0:
                return this.n.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // p3.i1
    public final s0 k() {
        return new j1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.m) {
            case 0:
                return this.n.h().size();
            default:
                return ((q2) this.n).n.c;
        }
    }
}
