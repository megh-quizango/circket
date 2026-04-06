package f9;

import e9.k;
import e9.t;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends k implements List, RandomAccess, Serializable {
    public static final b m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f2021j;
    public int k;
    public boolean l;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k implements List, RandomAccess, Serializable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Object[] f2022j;
        public final int k;
        public int l;
        public final a m;
        public final b n;

        /* JADX INFO: renamed from: f9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C0228a implements ListIterator, t9.a {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final a f2023j;
            public int k;
            public int l;
            public int m;

            public C0228a(a list, int i10) {
                s.g(list, "list");
                this.f2023j = list;
                this.k = i10;
                this.l = -1;
                this.m = ((AbstractList) list).modCount;
            }

            public final void a() {
                if (((AbstractList) this.f2023j.n).modCount != this.m) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public final void add(Object obj) {
                a();
                int i10 = this.k;
                this.k = i10 + 1;
                a aVar = this.f2023j;
                aVar.add(i10, obj);
                this.l = -1;
                this.m = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.k < this.f2023j.l;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.k > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final Object next() {
                a();
                int i10 = this.k;
                a aVar = this.f2023j;
                if (i10 >= aVar.l) {
                    throw new NoSuchElementException();
                }
                this.k = i10 + 1;
                this.l = i10;
                return aVar.f2022j[aVar.k + i10];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.k;
            }

            @Override // java.util.ListIterator
            public final Object previous() {
                a();
                int i10 = this.k;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.k = i11;
                this.l = i11;
                a aVar = this.f2023j;
                return aVar.f2022j[aVar.k + i11];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.k - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                a();
                int i10 = this.l;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a aVar = this.f2023j;
                aVar.removeAt(i10);
                this.k = this.l;
                this.l = -1;
                this.m = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(Object obj) {
                a();
                int i10 = this.l;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f2023j.set(i10, obj);
            }
        }

        public a(Object[] backing, int i10, int i11, a aVar, b root) {
            s.g(backing, "backing");
            s.g(root, "root");
            this.f2022j = backing;
            this.k = i10;
            this.l = i11;
            this.m = aVar;
            this.n = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(Object obj) {
            e();
            d();
            c(this.k + this.l, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection elements) {
            s.g(elements, "elements");
            e();
            d();
            int size = elements.size();
            b(this.k + this.l, elements, size);
            return size > 0;
        }

        public final void b(int i10, Collection collection, int i11) {
            ((AbstractList) this).modCount++;
            b bVar = this.n;
            a aVar = this.m;
            if (aVar != null) {
                aVar.b(i10, collection, i11);
            } else {
                b bVar2 = b.m;
                bVar.b(i10, collection, i11);
            }
            this.f2022j = bVar.f2021j;
            this.l += i11;
        }

        public final void c(int i10, Object obj) {
            ((AbstractList) this).modCount++;
            b bVar = this.n;
            a aVar = this.m;
            if (aVar != null) {
                aVar.c(i10, obj);
            } else {
                b bVar2 = b.m;
                bVar.c(i10, obj);
            }
            this.f2022j = bVar.f2021j;
            this.l++;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            e();
            d();
            g(this.k, this.l);
        }

        public final void d() {
            if (((AbstractList) this.n).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        public final void e() {
            if (this.n.l) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            d();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.f2022j;
                int i10 = this.l;
                if (i10 == list.size()) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (s.b(objArr[this.k + i11], list.get(i11))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final Object f(int i10) {
            Object objF;
            ((AbstractList) this).modCount++;
            a aVar = this.m;
            if (aVar != null) {
                objF = aVar.f(i10);
            } else {
                b bVar = b.m;
                objF = this.n.f(i10);
            }
            this.l--;
            return objF;
        }

        public final void g(int i10, int i11) {
            if (i11 > 0) {
                ((AbstractList) this).modCount++;
            }
            a aVar = this.m;
            if (aVar != null) {
                aVar.g(i10, i11);
            } else {
                b bVar = b.m;
                this.n.g(i10, i11);
            }
            this.l -= i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.b(i10, i11);
            return this.f2022j[this.k + i10];
        }

        @Override // e9.k
        public final int getSize() {
            d();
            return this.l;
        }

        public final int h(int i10, int i11, Collection collection, boolean z10) {
            int iH;
            a aVar = this.m;
            if (aVar != null) {
                iH = aVar.h(i10, i11, collection, z10);
            } else {
                b bVar = b.m;
                iH = this.n.h(i10, i11, collection, z10);
            }
            if (iH > 0) {
                ((AbstractList) this).modCount++;
            }
            this.l -= iH;
            return iH;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            d();
            Object[] objArr = this.f2022j;
            int i10 = this.l;
            int iHashCode = 1;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[this.k + i11];
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            d();
            for (int i10 = 0; i10 < this.l; i10++) {
                if (s.b(this.f2022j[this.k + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            d();
            return this.l == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            d();
            for (int i10 = this.l - 1; i10 >= 0; i10--) {
                if (s.b(this.f2022j[this.k + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            e();
            d();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection elements) {
            s.g(elements, "elements");
            e();
            d();
            return h(this.k, this.l, elements, false) > 0;
        }

        @Override // e9.k
        public final Object removeAt(int i10) {
            e();
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.b(i10, i11);
            return f(this.k + i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection elements) {
            s.g(elements, "elements");
            e();
            d();
            return h(this.k, this.l, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            e();
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.b(i10, i11);
            Object[] objArr = this.f2022j;
            int i12 = this.k + i10;
            Object obj2 = objArr[i12];
            objArr[i12] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List subList(int i10, int i11) {
            e9.c cVar = e9.g.Companion;
            int i12 = this.l;
            cVar.getClass();
            e9.c.d(i10, i11, i12);
            return new a(this.f2022j, this.k + i10, i11 - i10, this, this.n);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray(Object[] array) {
            s.g(array, "array");
            d();
            int length = array.length;
            int i10 = this.l;
            int i11 = this.k;
            if (length < i10) {
                Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f2022j, i11, i10 + i11, array.getClass());
                s.f(objArrCopyOfRange, "copyOfRange(...)");
                return objArrCopyOfRange;
            }
            t.k(this.f2022j, 0, array, i11, i10 + i11);
            int i12 = this.l;
            if (i12 < array.length) {
                array[i12] = null;
            }
            return array;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            d();
            return com.bumptech.glide.d.d(this.f2022j, this.k, this.l, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator listIterator(int i10) {
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.c(i10, i11);
            return new C0228a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, Object obj) {
            e();
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.c(i10, i11);
            c(this.k + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection elements) {
            s.g(elements, "elements");
            e();
            d();
            e9.c cVar = e9.g.Companion;
            int i11 = this.l;
            cVar.getClass();
            e9.c.c(i10, i11);
            int size = elements.size();
            b(this.k + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            d();
            Object[] objArr = this.f2022j;
            int i10 = this.l;
            int i11 = this.k;
            return t.q(i11, i10 + i11, objArr);
        }
    }

    /* JADX INFO: renamed from: f9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0229b {
        public C0229b(kotlin.jvm.internal.k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c implements ListIterator, t9.a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final b f2024j;
        public int k;
        public int l;
        public int m;

        public c(b list, int i10) {
            s.g(list, "list");
            this.f2024j = list;
            this.k = i10;
            this.l = -1;
            this.m = ((AbstractList) list).modCount;
        }

        public final void a() {
            if (((AbstractList) this.f2024j).modCount != this.m) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            a();
            int i10 = this.k;
            this.k = i10 + 1;
            b bVar = this.f2024j;
            bVar.add(i10, obj);
            this.l = -1;
            this.m = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.k < this.f2024j.k;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.k > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.k;
            b bVar = this.f2024j;
            if (i10 >= bVar.k) {
                throw new NoSuchElementException();
            }
            this.k = i10 + 1;
            this.l = i10;
            return bVar.f2021j[i10];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.k;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            a();
            int i10 = this.k;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.k = i11;
            this.l = i11;
            return this.f2024j.f2021j[i11];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.k - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            a();
            int i10 = this.l;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            b bVar = this.f2024j;
            bVar.removeAt(i10);
            this.k = this.l;
            this.l = -1;
            this.m = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            a();
            int i10 = this.l;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f2024j.set(i10, obj);
        }
    }

    static {
        new C0229b(null);
        b bVar = new b(0);
        bVar.l = true;
        m = bVar;
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i10 = this.k;
        ((AbstractList) this).modCount++;
        e(i10, 1);
        this.f2021j[i10] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        s.g(elements, "elements");
        d();
        int size = elements.size();
        b(this.k, elements, size);
        return size > 0;
    }

    public final void b(int i10, Collection collection, int i11) {
        ((AbstractList) this).modCount++;
        e(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f2021j[i10 + i12] = it.next();
        }
    }

    public final void c(int i10, Object obj) {
        ((AbstractList) this).modCount++;
        e(i10, 1);
        this.f2021j[i10] = obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        g(0, this.k);
    }

    public final void d() {
        if (this.l) {
            throw new UnsupportedOperationException();
        }
    }

    public final void e(int i10, int i11) {
        int i12 = this.k + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f2021j;
        if (i12 > objArr.length) {
            e9.c cVar = e9.g.Companion;
            int length = objArr.length;
            cVar.getClass();
            int iE = e9.c.e(length, i12);
            Object[] objArr2 = this.f2021j;
            s.g(objArr2, "<this>");
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, iE);
            s.f(objArrCopyOf, "copyOf(...)");
            this.f2021j = objArrCopyOf;
        }
        Object[] objArr3 = this.f2021j;
        t.k(objArr3, i10 + i11, objArr3, i10, this.k);
        this.k += i11;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f2021j;
            int i10 = this.k;
            if (i10 == list.size()) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (s.b(objArr[i11], list.get(i11))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final Object f(int i10) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f2021j;
        Object obj = objArr[i10];
        t.k(objArr, i10, objArr, i10 + 1, this.k);
        Object[] objArr2 = this.f2021j;
        int i11 = this.k - 1;
        s.g(objArr2, "<this>");
        objArr2[i11] = null;
        this.k--;
        return obj;
    }

    public final void g(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f2021j;
        t.k(objArr, i10, objArr, i10 + i11, this.k);
        Object[] objArr2 = this.f2021j;
        int i12 = this.k;
        com.bumptech.glide.d.h0(i12 - i11, i12, objArr2);
        this.k -= i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.b(i10, i11);
        return this.f2021j[i10];
    }

    @Override // e9.k
    public final int getSize() {
        return this.k;
    }

    public final int h(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f2021j[i14]) == z10) {
                Object[] objArr = this.f2021j;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f2021j;
        t.k(objArr2, i10 + i13, objArr2, i11 + i10, this.k);
        Object[] objArr3 = this.f2021j;
        int i16 = this.k;
        com.bumptech.glide.d.h0(i16 - i15, i16, objArr3);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.k -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f2021j;
        int i10 = this.k;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.k; i10++) {
            if (s.b(this.f2021j[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.k == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.k - 1; i10 >= 0; i10--) {
            if (s.b(this.f2021j[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        s.g(elements, "elements");
        d();
        return h(0, this.k, elements, false) > 0;
    }

    @Override // e9.k
    public final Object removeAt(int i10) {
        d();
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.b(i10, i11);
        return f(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        s.g(elements, "elements");
        d();
        return h(0, this.k, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        d();
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.b(i10, i11);
        Object[] objArr = this.f2021j;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        e9.c cVar = e9.g.Companion;
        int i12 = this.k;
        cVar.getClass();
        e9.c.d(i10, i11, i12);
        return new a(this.f2021j, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        s.g(array, "array");
        int length = array.length;
        int i10 = this.k;
        if (length < i10) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f2021j, 0, i10, array.getClass());
            s.f(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        t.k(this.f2021j, 0, array, 0, i10);
        int i11 = this.k;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return com.bumptech.glide.d.d(this.f2021j, 0, this.k, this);
    }

    public /* synthetic */ b(int i10, int i11, kotlin.jvm.internal.k kVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.c(i10, i11);
        return new c(this, i10);
    }

    public b(int i10) {
        if (i10 >= 0) {
            this.f2021j = new Object[i10];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection elements) {
        s.g(elements, "elements");
        d();
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.c(i10, i11);
        int size = elements.size();
        b(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        d();
        e9.c cVar = e9.g.Companion;
        int i11 = this.k;
        cVar.getClass();
        e9.c.c(i10, i11);
        ((AbstractList) this).modCount++;
        e(i10, 1);
        this.f2021j[i10] = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return t.q(0, this.k, this.f2021j);
    }
}
