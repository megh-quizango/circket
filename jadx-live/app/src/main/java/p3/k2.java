package p3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k2 extends s0 {
    public static final k2 n = new k2(new Object[0], 0);
    public final transient Object[] l;
    public final transient int m;

    public k2(Object[] objArr, int i10) {
        this.l = objArr;
        this.m = i10;
    }

    @Override // p3.s0, p3.n0
    public final int b(int i10, Object[] objArr) {
        Object[] objArr2 = this.l;
        int i11 = this.m;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // p3.n0
    public final Object[] c() {
        return this.l;
    }

    @Override // p3.n0
    public final int d() {
        return this.m;
    }

    @Override // p3.n0
    public final int e() {
        return 0;
    }

    @Override // p3.n0
    public final boolean f() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        com.bumptech.glide.d.t(i10, this.m);
        Object obj = this.l[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }
}
