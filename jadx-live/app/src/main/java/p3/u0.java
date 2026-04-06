package p3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class u0 extends t implements p1, Serializable {
    public final transient p2 n;
    public final transient int o;

    public u0(p2 p2Var, int i10) {
        this.n = p2Var;
        this.o = i10;
    }

    @Override // p3.r, p3.z1
    public final Collection a() {
        return (n0) super.a();
    }

    @Override // p3.r
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // p3.z1
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p3.r
    public final Map d() {
        throw new AssertionError("should never be called");
    }

    @Override // p3.r
    public final Collection e() {
        return new b1(this);
    }

    @Override // p3.r
    public final Set f() {
        throw new AssertionError("unreachable");
    }

    @Override // p3.r
    public final Collection g() {
        return new c1(this);
    }

    @Override // p3.r
    public final Iterator h() {
        return new y0(this);
    }

    @Override // p3.r, p3.z1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public x0 b() {
        return this.n;
    }

    @Override // p3.z1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final s0 get(Object obj) {
        s0 s0Var = (s0) this.n.get(obj);
        if (s0Var != null) {
            return s0Var;
        }
        q0 q0Var = s0.k;
        return k2.n;
    }

    @Override // p3.r, p3.z1
    public final Set keySet() {
        return this.n.keySet();
    }

    @Override // p3.z1
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p3.r, p3.z1
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p3.z1
    public final int size() {
        return this.o;
    }

    @Override // p3.r, p3.z1
    public final Collection values() {
        return (n0) super.values();
    }
}
