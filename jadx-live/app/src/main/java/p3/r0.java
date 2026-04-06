package p3;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends s0 {
    public final transient int l;
    public final transient int m;
    public final /* synthetic */ s0 n;

    public r0(s0 s0Var, int i10, int i11) {
        this.n = s0Var;
        this.l = i10;
        this.m = i11;
    }

    @Override // p3.n0
    public final Object[] c() {
        return this.n.c();
    }

    @Override // p3.n0
    public final int d() {
        return this.n.e() + this.l + this.m;
    }

    @Override // p3.n0
    public final int e() {
        return this.n.e() + this.l;
    }

    @Override // p3.n0
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        com.bumptech.glide.d.t(i10, this.m);
        return this.n.get(i10 + this.l);
    }

    @Override // p3.s0, p3.n0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p3.s0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p3.s0, java.util.List
    /* JADX INFO: renamed from: r */
    public final s0 subList(int i10, int i11) {
        com.bumptech.glide.d.y(i10, i11, this.m);
        int i12 = this.l;
        return this.n.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.m;
    }

    @Override // p3.s0, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
        return listIterator(i10);
    }
}
