package p3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g1 extends n0 implements d2 {
    public static final /* synthetic */ int m = 0;
    public transient k2 k;
    public transient i1 l;

    @Override // p3.n0
    public final s0 a() {
        k2 k2Var = this.k;
        if (k2Var != null) {
            return k2Var;
        }
        s0 s0VarA = super.a();
        this.k = (k2) s0VarA;
        return s0VarA;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        c3 it = i().iterator();
        while (it.hasNext()) {
            f2 f2Var = (f2) it.next();
            Arrays.fill(objArr, i10, f2Var.a() + i10, f2Var.f2839a);
            i10 += f2Var.a();
        }
        return i10;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((q2) this).n.b(obj) > 0;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        q2 q2Var = (q2) this;
        if (q2Var.size() != d2Var.size()) {
            return false;
        }
        g1 g1Var = (g1) d2Var;
        if (i().size() != g1Var.i().size()) {
            return false;
        }
        for (f2 f2Var : g1Var.i()) {
            if (q2Var.n.b(f2Var.f2839a) != f2Var.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return new d1(i().iterator());
    }

    public abstract i1 h();

    @Override // java.util.Collection
    public final int hashCode() {
        return v.l(i());
    }

    public final i1 i() {
        i1 f1Var = this.l;
        if (f1Var == null) {
            f1Var = isEmpty() ? r2.f2855s : new f1(this, 0);
            this.l = f1Var;
        }
        return f1Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return i().toString();
    }
}
