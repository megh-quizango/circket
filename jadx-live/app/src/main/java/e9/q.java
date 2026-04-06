package e9;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends k {
    public static final Object[] m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1916j;
    public Object[] k;
    public int l;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    static {
        new a(null);
        m = new Object[0];
    }

    public q() {
        this.k = m;
    }

    public final void a(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.k.length;
        while (i10 < length && it.hasNext()) {
            this.k[i10] = it.next();
            i10++;
        }
        int i11 = this.f1916j;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.k[i12] = it.next();
        }
        this.l = collection.size() + size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.s.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        g();
        b(elements.size() + size());
        a(f(size() + this.f1916j), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        g();
        b(size() + 1);
        int i10 = this.f1916j;
        int iD = i10 == 0 ? a0.D(this.k) : i10 - 1;
        this.f1916j = iD;
        this.k[iD] = obj;
        this.l = size() + 1;
    }

    public final void addLast(Object obj) {
        g();
        b(size() + 1);
        this.k[f(size() + this.f1916j)] = obj;
        this.l = size() + 1;
    }

    public final void b(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.k;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == m) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.k = new Object[i10];
            return;
        }
        c cVar = g.Companion;
        int length = objArr.length;
        cVar.getClass();
        Object[] objArr2 = new Object[c.e(length, i10)];
        Object[] objArr3 = this.k;
        t.k(objArr3, 0, objArr2, this.f1916j, objArr3.length);
        Object[] objArr4 = this.k;
        int length2 = objArr4.length;
        int i11 = this.f1916j;
        t.k(objArr4, length2 - i11, objArr2, 0, i11);
        this.f1916j = 0;
        this.k = objArr2;
    }

    public final int c(int i10) {
        if (i10 == a0.D(this.k)) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            g();
            e(this.f1916j, f(size() + this.f1916j));
        }
        this.f1916j = 0;
        this.l = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final int d(int i10) {
        return i10 < 0 ? i10 + this.k.length : i10;
    }

    public final void e(int i10, int i11) {
        if (i10 < i11) {
            t.r(i10, i11, this.k);
            return;
        }
        Object[] objArr = this.k;
        t.r(i10, objArr.length, objArr);
        t.r(0, i11, this.k);
    }

    public final int f(int i10) {
        Object[] objArr = this.k;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.k[this.f1916j];
    }

    public final void g() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.b(i10, size);
        return this.k[f(this.f1916j + i10)];
    }

    @Override // e9.k
    public final int getSize() {
        return this.l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int iF = f(size() + this.f1916j);
        int length = this.f1916j;
        if (length < iF) {
            while (length < iF) {
                if (kotlin.jvm.internal.s.b(obj, this.k[length])) {
                    i10 = this.f1916j;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iF) {
            return -1;
        }
        int length2 = this.k.length;
        while (true) {
            if (length >= length2) {
                for (int i11 = 0; i11 < iF; i11++) {
                    if (kotlin.jvm.internal.s.b(obj, this.k[i11])) {
                        length = i11 + this.k.length;
                        i10 = this.f1916j;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.s.b(obj, this.k[length])) {
                i10 = this.f1916j;
                break;
            }
            length++;
        }
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.k[f(d0.h(this) + this.f1916j)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int iD;
        int i10;
        int iF = f(size() + this.f1916j);
        int i11 = this.f1916j;
        if (i11 < iF) {
            iD = iF - 1;
            if (i11 <= iD) {
                while (!kotlin.jvm.internal.s.b(obj, this.k[iD])) {
                    if (iD != i11) {
                        iD--;
                    }
                }
                i10 = this.f1916j;
                return iD - i10;
            }
            return -1;
        }
        if (i11 > iF) {
            int i12 = iF - 1;
            while (true) {
                if (-1 >= i12) {
                    iD = a0.D(this.k);
                    int i13 = this.f1916j;
                    if (i13 <= iD) {
                        while (!kotlin.jvm.internal.s.b(obj, this.k[iD])) {
                            if (iD != i13) {
                                iD--;
                            }
                        }
                        i10 = this.f1916j;
                    }
                } else {
                    if (kotlin.jvm.internal.s.b(obj, this.k[i12])) {
                        iD = i12 + this.k.length;
                        i10 = this.f1916j;
                        break;
                    }
                    i12--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iF;
        kotlin.jvm.internal.s.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.k.length != 0) {
            int iF2 = f(size() + this.f1916j);
            int i10 = this.f1916j;
            if (i10 < iF2) {
                iF = i10;
                while (i10 < iF2) {
                    Object obj = this.k[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.k[iF] = obj;
                        iF++;
                    }
                    i10++;
                }
                t.r(iF, iF2, this.k);
            } else {
                int length = this.k.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.k;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.k[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iF = f(i11);
                for (int i12 = 0; i12 < iF2; i12++) {
                    Object[] objArr2 = this.k;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.k[iF] = obj3;
                        iF = c(iF);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                g();
                this.l = d(iF - this.f1916j);
            }
        }
        return z10;
    }

    @Override // e9.k
    public final Object removeAt(int i10) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.b(i10, size);
        if (i10 == d0.h(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        g();
        int iF = f(this.f1916j + i10);
        Object obj = this.k[iF];
        if (i10 < (size() >> 1)) {
            int i11 = this.f1916j;
            if (iF >= i11) {
                Object[] objArr = this.k;
                t.k(objArr, i11 + 1, objArr, i11, iF);
            } else {
                Object[] objArr2 = this.k;
                t.k(objArr2, 1, objArr2, 0, iF);
                Object[] objArr3 = this.k;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f1916j;
                t.k(objArr3, i12 + 1, objArr3, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.k;
            int i13 = this.f1916j;
            objArr4[i13] = null;
            this.f1916j = c(i13);
        } else {
            int iF2 = f(d0.h(this) + this.f1916j);
            if (iF <= iF2) {
                Object[] objArr5 = this.k;
                t.k(objArr5, iF, objArr5, iF + 1, iF2 + 1);
            } else {
                Object[] objArr6 = this.k;
                t.k(objArr6, iF, objArr6, iF + 1, objArr6.length);
                Object[] objArr7 = this.k;
                objArr7[objArr7.length - 1] = objArr7[0];
                t.k(objArr7, 0, objArr7, 1, iF2 + 1);
            }
            this.k[iF2] = null;
        }
        this.l = size() - 1;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        g();
        Object[] objArr = this.k;
        int i10 = this.f1916j;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f1916j = c(i10);
        this.l = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        g();
        int iF = f(d0.h(this) + this.f1916j);
        Object[] objArr = this.k;
        Object obj = objArr[iF];
        objArr[iF] = null;
        this.l = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.d(i10, i11, size);
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            removeAt(i10);
            return;
        }
        g();
        if (i10 < size() - i11) {
            int iF = f(this.f1916j + (i10 - 1));
            int iF2 = f(this.f1916j + (i11 - 1));
            while (i10 > 0) {
                int i13 = iF + 1;
                int iMin = Math.min(i10, Math.min(i13, iF2 + 1));
                Object[] objArr = this.k;
                int i14 = iF2 - iMin;
                int i15 = iF - iMin;
                t.k(objArr, i14 + 1, objArr, i15 + 1, i13);
                iF = d(i15);
                iF2 = d(i14);
                i10 -= iMin;
            }
            int iF3 = f(this.f1916j + i12);
            e(this.f1916j, iF3);
            this.f1916j = iF3;
        } else {
            int iF4 = f(this.f1916j + i11);
            int iF5 = f(this.f1916j + i10);
            int size2 = size();
            while (true) {
                size2 -= i11;
                if (size2 <= 0) {
                    break;
                }
                Object[] objArr2 = this.k;
                i11 = Math.min(size2, Math.min(objArr2.length - iF4, objArr2.length - iF5));
                Object[] objArr3 = this.k;
                int i16 = iF4 + i11;
                t.k(objArr3, iF5, objArr3, iF4, i16);
                iF4 = f(i16);
                iF5 = f(iF5 + i11);
            }
            int iF6 = f(size() + this.f1916j);
            e(d(iF6 - i12), iF6);
        }
        this.l = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iF;
        kotlin.jvm.internal.s.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.k.length != 0) {
            int iF2 = f(size() + this.f1916j);
            int i10 = this.f1916j;
            if (i10 < iF2) {
                iF = i10;
                while (i10 < iF2) {
                    Object obj = this.k[i10];
                    if (elements.contains(obj)) {
                        this.k[iF] = obj;
                        iF++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                t.r(iF, iF2, this.k);
            } else {
                int length = this.k.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.k;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.k[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iF = f(i11);
                for (int i12 = 0; i12 < iF2; i12++) {
                    Object[] objArr2 = this.k;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.k[iF] = obj3;
                        iF = c(iF);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                g();
                this.l = d(iF - this.f1916j);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.b(i10, size);
        int iF = f(this.f1916j + i10);
        Object[] objArr = this.k;
        Object obj2 = objArr[iF];
        objArr[iF] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.s.g(array, "array");
        if (array.length < size()) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), size());
            kotlin.jvm.internal.s.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        Object[] objArr = array;
        int iF = f(size() + this.f1916j);
        int i10 = this.f1916j;
        if (i10 < iF) {
            t.o(this.k, objArr, 0, i10, iF, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.k;
            t.k(objArr2, 0, objArr, this.f1916j, objArr2.length);
            Object[] objArr3 = this.k;
            t.k(objArr3, objArr3.length - this.f1916j, objArr, 0, iF);
        }
        int size = size();
        if (size < objArr.length) {
            objArr[size] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.c(i10, size);
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        g();
        b(size() + 1);
        int iF = f(this.f1916j + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iD = iF == 0 ? a0.D(this.k) : iF - 1;
            int i11 = this.f1916j;
            int iD2 = i11 == 0 ? a0.D(this.k) : i11 - 1;
            int i12 = this.f1916j;
            if (iD >= i12) {
                Object[] objArr = this.k;
                objArr[iD2] = objArr[i12];
                t.k(objArr, i12, objArr, i12 + 1, iD + 1);
            } else {
                Object[] objArr2 = this.k;
                t.k(objArr2, i12 - 1, objArr2, i12, objArr2.length);
                Object[] objArr3 = this.k;
                objArr3[objArr3.length - 1] = objArr3[0];
                t.k(objArr3, 0, objArr3, 1, iD + 1);
            }
            this.k[iD] = obj;
            this.f1916j = iD2;
        } else {
            int iF2 = f(size() + this.f1916j);
            if (iF < iF2) {
                Object[] objArr4 = this.k;
                t.k(objArr4, iF + 1, objArr4, iF, iF2);
            } else {
                Object[] objArr5 = this.k;
                t.k(objArr5, 1, objArr5, 0, iF2);
                Object[] objArr6 = this.k;
                objArr6[0] = objArr6[objArr6.length - 1];
                t.k(objArr6, iF + 1, objArr6, iF, objArr6.length - 1);
            }
            this.k[iF] = obj;
        }
        this.l = size() + 1;
    }

    public q(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = m;
        } else if (i10 > 0) {
            objArr = new Object[i10];
        } else {
            throw new IllegalArgumentException(a5.a.h(i10, "Illegal Capacity: "));
        }
        this.k = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection elements) {
        kotlin.jvm.internal.s.g(elements, "elements");
        c cVar = g.Companion;
        int size = size();
        cVar.getClass();
        c.c(i10, size);
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        g();
        b(elements.size() + size());
        int iF = f(size() + this.f1916j);
        int iF2 = f(this.f1916j + i10);
        int size2 = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f1916j;
            int length = i11 - size2;
            if (iF2 < i11) {
                Object[] objArr = this.k;
                t.k(objArr, length, objArr, i11, objArr.length);
                if (size2 >= iF2) {
                    Object[] objArr2 = this.k;
                    t.k(objArr2, objArr2.length - size2, objArr2, 0, iF2);
                } else {
                    Object[] objArr3 = this.k;
                    t.k(objArr3, objArr3.length - size2, objArr3, 0, size2);
                    Object[] objArr4 = this.k;
                    t.k(objArr4, 0, objArr4, size2, iF2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.k;
                t.k(objArr5, length, objArr5, i11, iF2);
            } else {
                Object[] objArr6 = this.k;
                length += objArr6.length;
                int i12 = iF2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    t.k(objArr6, length, objArr6, i11, iF2);
                } else {
                    t.k(objArr6, length, objArr6, i11, i11 + length2);
                    Object[] objArr7 = this.k;
                    t.k(objArr7, 0, objArr7, this.f1916j + length2, iF2);
                }
            }
            this.f1916j = length;
            a(d(iF2 - size2), elements);
            return true;
        }
        int i13 = iF2 + size2;
        if (iF2 < iF) {
            int i14 = size2 + iF;
            Object[] objArr8 = this.k;
            if (i14 <= objArr8.length) {
                t.k(objArr8, i13, objArr8, iF2, iF);
            } else if (i13 >= objArr8.length) {
                t.k(objArr8, i13 - objArr8.length, objArr8, iF2, iF);
            } else {
                int length3 = iF - (i14 - objArr8.length);
                t.k(objArr8, 0, objArr8, length3, iF);
                Object[] objArr9 = this.k;
                t.k(objArr9, i13, objArr9, iF2, length3);
            }
        } else {
            Object[] objArr10 = this.k;
            t.k(objArr10, size2, objArr10, 0, iF);
            Object[] objArr11 = this.k;
            if (i13 >= objArr11.length) {
                t.k(objArr11, i13 - objArr11.length, objArr11, iF2, objArr11.length);
            } else {
                t.k(objArr11, 0, objArr11, objArr11.length - size2, objArr11.length);
                Object[] objArr12 = this.k;
                t.k(objArr12, i13, objArr12, iF2, objArr12.length - size2);
            }
        }
        a(iF2, elements);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }

    public q(Collection<Object> elements) {
        kotlin.jvm.internal.s.g(elements, "elements");
        Object[] array = elements.toArray(new Object[0]);
        this.k = array;
        this.l = array.length;
        if (array.length == 0) {
            this.k = m;
        }
    }
}
