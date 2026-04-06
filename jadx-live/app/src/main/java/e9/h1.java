package e9;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends g implements RandomAccess {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f1910j;
    public final int k;
    public int l;
    public int m;

    public h1(Object[] buffer, int i10) {
        kotlin.jvm.internal.s.g(buffer, "buffer");
        this.f1910j = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i10 <= buffer.length) {
            this.k = buffer.length;
            this.m = i10;
        } else {
            StringBuilder sbP = a5.a.p(i10, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbP.append(buffer.length);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void a() {
        if (1 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 1, size = " + size()).toString());
        }
        int i10 = this.l;
        int i11 = this.k;
        int i12 = (i10 + 1) % i11;
        Object[] objArr = this.f1910j;
        if (i10 > i12) {
            t.r(i10, i11, objArr);
            t.r(0, i12, objArr);
        } else {
            t.r(i10, i12, objArr);
        }
        this.l = i12;
        this.m = size() - 1;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.b(i10, size);
        return this.f1910j[(this.l + i10) % this.k];
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.m;
    }

    @Override // e9.g, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new g1(this);
    }

    @Override // e9.a, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.s.g(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            kotlin.jvm.internal.s.f(array, "copyOf(...)");
        }
        int size = size();
        int i10 = this.l;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            objArr = this.f1910j;
            if (i12 >= size || i10 >= this.k) {
                break;
            }
            array[i12] = objArr[i10];
            i12++;
            i10++;
        }
        while (i12 < size) {
            array[i12] = objArr[i11];
            i12++;
            i11++;
        }
        if (size < array.length) {
            array[size] = null;
        }
        return array;
    }

    @Override // e9.a, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public h1(int i10) {
        this(new Object[i10], 0);
    }
}
