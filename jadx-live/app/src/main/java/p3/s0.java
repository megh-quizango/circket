package p3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s0 extends n0 implements List, RandomAccess {
    public static final q0 k = new q0(0, k2.n);

    public static k2 h(int i10, Object[] objArr) {
        return i10 == 0 ? k2.n : new k2(objArr, i10);
    }

    public static p0 i(int i10) {
        v.c(i10, "expectedSize");
        return new p0(i10);
    }

    public static s0 j(Collection collection) {
        if (!(collection instanceof n0)) {
            Object[] array = collection.toArray();
            v.a(array.length, array);
            return h(array.length, array);
        }
        s0 s0VarA = ((n0) collection).a();
        if (!s0VarA.f()) {
            return s0VarA;
        }
        Object[] array2 = s0VarA.toArray(n0.f2845j);
        return h(array2.length, array2);
    }

    public static k2 k(Object[] objArr) {
        if (objArr.length == 0) {
            return k2.n;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        v.a(objArr2.length, objArr2);
        return h(objArr2.length, objArr2);
    }

    public static k2 m(Long l, Long l4, Long l10, Long l11, Long l12) {
        Object[] objArr = {l, l4, l10, l11, l12};
        v.a(5, objArr);
        return h(5, objArr);
    }

    public static k2 n(Object obj) {
        Object[] objArr = {obj};
        v.a(1, objArr);
        return h(1, objArr);
    }

    public static k2 o(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        v.a(2, objArr);
        return h(2, objArr);
    }

    public static k2 p(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Object... objArr) {
        com.bumptech.glide.d.n(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        objArr2[6] = str7;
        objArr2[7] = str8;
        objArr2[8] = str9;
        objArr2[9] = str10;
        objArr2[10] = str11;
        objArr2[11] = str12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        v.a(length, objArr2);
        return h(length, objArr2);
    }

    public static k2 q(List list, Comparator comparator) {
        comparator.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        v.a(array.length, array);
        Arrays.sort(array, comparator);
        return h(array.length, array);
    }

    @Override // p3.n0
    public final s0 a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p3.n0
    public int b(int i10, Object[] objArr) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && ea.f0.t(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        if (ea.f0.t(get(i10), list.get(i10))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~(get(i11).hashCode() + (i10 * 31)));
        }
        return i10;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final q0 listIterator(int i10) {
        com.bumptech.glide.d.x(i10, size());
        return isEmpty() ? k : new q0(i10, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public s0 subList(int i10, int i11) {
        com.bumptech.glide.d.y(i10, i11, size());
        int i12 = i11 - i10;
        return i12 == size() ? this : i12 == 0 ? k2.n : new r0(this, i10, i12);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
