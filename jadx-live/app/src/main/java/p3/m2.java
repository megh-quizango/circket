package p3;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m2 extends i1 {
    public final transient x0 m;
    public final transient Object[] n;
    public final transient int o;

    public m2(x0 x0Var, Object[] objArr, int i10) {
        this.m = x0Var;
        this.n = objArr;
        this.o = i10;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        return a().b(i10, objArr);
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.m.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // p3.n0
    public final boolean f() {
        return true;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return a().listIterator(0);
    }

    @Override // p3.i1
    public final s0 k() {
        return new l2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.o;
    }
}
