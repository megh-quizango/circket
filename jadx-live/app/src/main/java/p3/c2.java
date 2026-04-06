package p3;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c2 extends r implements p1 {
    public final p1 n;
    public final o3.x o;

    public c2(p1 p1Var, o3.x xVar) {
        p1Var.getClass();
        this.n = p1Var;
        this.o = xVar;
    }

    @Override // p3.z1
    public final void clear() {
        this.n.clear();
    }

    @Override // p3.r
    public final Map d() {
        return new y1(this.n.b(), new androidx.activity.compose.b(this, 28));
    }

    @Override // p3.r
    public final Collection e() {
        return new q(this, 0);
    }

    @Override // p3.r
    public final Set f() {
        return this.n.keySet();
    }

    @Override // p3.r
    public final Collection g() {
        return new w(this.n.a(), new u1(this.o, 0));
    }

    @Override // p3.r
    public final Iterator h() {
        return new l1(this.n.a().iterator(), new u1(this.o, 1));
    }

    @Override // p3.r, p3.z1
    public final boolean isEmpty() {
        return this.n.isEmpty();
    }

    @Override // p3.z1
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p3.r, p3.z1
    public final boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    @Override // p3.z1
    public final int size() {
        return this.n.size();
    }

    @Override // p3.z1
    public final List get(Object obj) {
        return v.v((List) this.n.get(obj), new t1(this.o, obj));
    }
}
