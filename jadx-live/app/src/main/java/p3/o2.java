package p3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o2 extends s0 {
    public final transient Object[] l;
    public final transient int m;
    public final transient int n;

    public o2(Object[] objArr, int i10, int i11) {
        this.l = objArr;
        this.m = i10;
        this.n = i11;
    }

    @Override // p3.n0
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        com.bumptech.glide.d.t(i10, this.n);
        Object obj = this.l[(i10 * 2) + this.m];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }
}
