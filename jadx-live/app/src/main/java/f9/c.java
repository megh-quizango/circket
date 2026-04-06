package f9;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Map, Serializable, t9.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f2025w = new a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c f2026x;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f2027j;
    public Object[] k;
    public int[] l;
    public int[] m;
    public int n;
    public int o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2028q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f9.e f2030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f9.f f2031t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f9.d f2032u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2033v;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(k kVar) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends d implements Iterator, t9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c map) {
            super(map);
            s.g(map, "map");
        }

        @Override // java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.k;
            c cVar = this.f2035j;
            if (i10 >= cVar.o) {
                throw new NoSuchElementException();
            }
            this.k = i10 + 1;
            this.l = i10;
            C0230c c0230c = new C0230c(cVar, i10);
            b();
            return c0230c;
        }
    }

    /* JADX INFO: renamed from: f9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0230c implements Map.Entry, t9.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final c f2034j;
        public final int k;
        public final int l;

        public C0230c(c map, int i10) {
            s.g(map, "map");
            this.f2034j = map;
            this.k = i10;
            this.l = map.f2028q;
        }

        public final void a() {
            if (this.f2034j.f2028q != this.l) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return s.b(entry.getKey(), getKey()) && s.b(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            a();
            return this.f2034j.f2027j[this.k];
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            a();
            Object[] objArr = this.f2034j.k;
            s.d(objArr);
            return objArr[this.k];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            a();
            c cVar = this.f2034j;
            cVar.c();
            Object[] objArr = cVar.k;
            if (objArr == null) {
                int length = cVar.f2027j.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                cVar.k = objArr;
            }
            int i10 = this.k;
            Object obj2 = objArr[i10];
            objArr[i10] = obj;
            return obj2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final c f2035j;
        public int k;
        public int l;
        public int m;

        public d(c map) {
            s.g(map, "map");
            this.f2035j = map;
            this.l = -1;
            this.m = map.f2028q;
            b();
        }

        public final void a() {
            if (this.f2035j.f2028q != this.m) {
                throw new ConcurrentModificationException();
            }
        }

        public final void b() {
            while (true) {
                int i10 = this.k;
                c cVar = this.f2035j;
                if (i10 >= cVar.o || cVar.l[i10] >= 0) {
                    return;
                } else {
                    this.k = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.k < this.f2035j.o;
        }

        public final void remove() {
            a();
            if (this.l == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            c cVar = this.f2035j;
            cVar.c();
            cVar.l(this.l);
            this.l = -1;
            this.m = cVar.f2028q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends d implements Iterator, t9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(c map) {
            super(map);
            s.g(map, "map");
        }

        @Override // java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.k;
            c cVar = this.f2035j;
            if (i10 >= cVar.o) {
                throw new NoSuchElementException();
            }
            this.k = i10 + 1;
            this.l = i10;
            Object obj = cVar.f2027j[i10];
            b();
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends d implements Iterator, t9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(c map) {
            super(map);
            s.g(map, "map");
        }

        @Override // java.util.Iterator
        public final Object next() {
            a();
            int i10 = this.k;
            c cVar = this.f2035j;
            if (i10 >= cVar.o) {
                throw new NoSuchElementException();
            }
            this.k = i10 + 1;
            this.l = i10;
            Object[] objArr = cVar.k;
            s.d(objArr);
            Object obj = objArr[this.l];
            b();
            return obj;
        }
    }

    static {
        c cVar = new c(0);
        cVar.f2033v = true;
        f2026x = cVar;
    }

    public c() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i10 = this.n * 2;
            int length = this.m.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.m;
                int i12 = iArr[iJ];
                if (i12 <= 0) {
                    int i13 = this.o;
                    Object[] objArr = this.f2027j;
                    if (i13 < objArr.length) {
                        int i14 = i13 + 1;
                        this.o = i14;
                        objArr[i13] = obj;
                        this.l[i13] = iJ;
                        iArr[iJ] = i14;
                        this.f2029r++;
                        this.f2028q++;
                        if (i11 > this.n) {
                            this.n = i11;
                        }
                        return i13;
                    }
                    g(1);
                } else {
                    if (s.b(this.f2027j[i12 - 1], obj)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > i10) {
                        k(this.m.length * 2);
                        break;
                    }
                    iJ = iJ == 0 ? this.m.length - 1 : iJ - 1;
                }
            }
        }
    }

    public final c b() {
        c();
        this.f2033v = true;
        if (this.f2029r > 0) {
            return this;
        }
        c cVar = f2026x;
        s.e(cVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return cVar;
    }

    public final void c() {
        if (this.f2033v) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i10 = this.o - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.l;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.m[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        com.bumptech.glide.d.h0(0, this.o, this.f2027j);
        Object[] objArr = this.k;
        if (objArr != null) {
            com.bumptech.glide.d.h0(0, this.o, objArr);
        }
        this.f2029r = 0;
        this.o = 0;
        this.f2028q++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z10) {
        int i10;
        Object[] objArr = this.k;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.o;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.l;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f2027j;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.m[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        com.bumptech.glide.d.h0(i12, i10, this.f2027j);
        if (objArr != null) {
            com.bumptech.glide.d.h0(i12, this.o, objArr);
        }
        this.o = i12;
    }

    public final boolean e(Collection m) {
        s.g(m, "m");
        for (Object obj : m) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        f9.d dVar = this.f2032u;
        if (dVar != null) {
            return dVar;
        }
        f9.d dVar2 = new f9.d(this);
        this.f2032u = dVar2;
        return dVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f2029r == map.size() && e(map.entrySet());
    }

    public final boolean f(Map.Entry entry) {
        s.g(entry, "entry");
        int iH = h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = this.k;
        s.d(objArr);
        return s.b(objArr[iH], entry.getValue());
    }

    public final void g(int i10) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f2027j;
        int length = objArr.length;
        int i11 = this.o;
        int i12 = length - i11;
        int i13 = i11 - this.f2029r;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i14 = i11 + i10;
        if (i14 < 0) {
            throw new OutOfMemoryError();
        }
        if (i14 > objArr.length) {
            e9.c cVar = e9.g.Companion;
            int length2 = objArr.length;
            cVar.getClass();
            int iE = e9.c.e(length2, i14);
            Object[] objArr2 = this.f2027j;
            s.g(objArr2, "<this>");
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, iE);
            s.f(objArrCopyOf2, "copyOf(...)");
            this.f2027j = objArrCopyOf2;
            Object[] objArr3 = this.k;
            if (objArr3 != null) {
                objArrCopyOf = Arrays.copyOf(objArr3, iE);
                s.f(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.k = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.l, iE);
            s.f(iArrCopyOf, "copyOf(...)");
            this.l = iArrCopyOf;
            f2025w.getClass();
            int iHighestOneBit = Integer.highestOneBit((iE >= 1 ? iE : 1) * 3);
            if (iHighestOneBit > this.m.length) {
                k(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.k;
        s.d(objArr);
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iJ = j(obj);
        int i10 = this.n;
        while (true) {
            int i11 = this.m[iJ];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (s.b(this.f2027j[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.m.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            int i11 = bVar.k;
            c cVar = bVar.f2035j;
            if (i11 >= cVar.o) {
                throw new NoSuchElementException();
            }
            bVar.k = i11 + 1;
            bVar.l = i11;
            Object obj = cVar.f2027j[i11];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = cVar.k;
            s.d(objArr);
            Object obj2 = objArr[bVar.l];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            bVar.b();
            i10 += iHashCode ^ iHashCode2;
        }
        return i10;
    }

    public final int i(Object obj) {
        int i10 = this.o;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.l[i10] >= 0) {
                Object[] objArr = this.k;
                s.d(objArr);
                if (s.b(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f2029r == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        r3[r0] = r6;
        r5.l[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r6) {
        /*
            r5 = this;
            int r0 = r5.f2028q
            int r0 = r0 + 1
            r5.f2028q = r0
            int r0 = r5.o
            int r1 = r5.f2029r
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.m = r0
            f9.c$a r0 = f9.c.f2025w
            r0.getClass()
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.p = r6
        L21:
            int r6 = r5.o
            if (r2 >= r6) goto L55
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f2027j
            r0 = r0[r2]
            int r0 = r5.j(r0)
            int r1 = r5.n
        L31:
            int[] r3 = r5.m
            r4 = r3[r0]
            if (r4 != 0) goto L3f
            r3[r0] = r6
            int[] r1 = r5.l
            r1[r2] = r0
            r2 = r6
            goto L21
        L3f:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L4d
            int r4 = r0 + (-1)
            if (r0 != 0) goto L4b
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L31
        L4b:
            r0 = r4
            goto L31
        L4d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        f9.e eVar = this.f2030s;
        if (eVar != null) {
            return eVar;
        }
        f9.e eVar2 = new f9.e(this);
        this.f2030s = eVar2;
        return eVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[LOOP:0: B:9:0x0024->B:33:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f2027j
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.s.g(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.k
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.l
            r0 = r0[r12]
            int r1 = r11.n
            int r1 = r1 * 2
            int[] r2 = r11.m
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.m
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.n
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.m
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.m
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f2027j
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.j(r5)
            int r5 = r5 - r0
            int[] r9 = r11.m
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.l
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.m
            r0[r1] = r6
        L6c:
            int[] r0 = r11.l
            r0[r12] = r6
            int r12 = r11.f2029r
            int r12 = r12 + r6
            r11.f2029r = r12
            int r12 = r11.f2028q
            int r12 = r12 + 1
            r11.f2028q = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.l(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.k;
        if (objArr == null) {
            int length = this.f2027j.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.k = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i10 = (-iA) - 1;
        Object obj3 = objArr[i10];
        objArr[i10] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        s.g(from, "from");
        c();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.k;
            if (objArr == null) {
                int length = this.f2027j.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.k = objArr;
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i10 = (-iA) - 1;
                if (!s.b(entry.getValue(), objArr[i10])) {
                    objArr[i10] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.k;
        s.d(objArr);
        Object obj2 = objArr[iH];
        l(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2029r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f2029r * 3) + 2);
        sb.append("{");
        b bVar = new b(this);
        int i10 = 0;
        while (bVar.hasNext()) {
            if (i10 > 0) {
                sb.append(", ");
            }
            int i11 = bVar.k;
            c cVar = bVar.f2035j;
            if (i11 >= cVar.o) {
                throw new NoSuchElementException();
            }
            bVar.k = i11 + 1;
            bVar.l = i11;
            Object obj = cVar.f2027j[i11];
            if (obj == cVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = cVar.k;
            s.d(objArr);
            Object obj2 = objArr[bVar.l];
            if (obj2 == cVar) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            bVar.b();
            i10++;
        }
        sb.append("}");
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        f9.f fVar = this.f2031t;
        if (fVar != null) {
            return fVar;
        }
        f9.f fVar2 = new f9.f(this);
        this.f2031t = fVar2;
        return fVar2;
    }

    public c(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i10];
        int[] iArr = new int[i10];
        f2025w.getClass();
        int iHighestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f2027j = objArr;
        this.k = null;
        this.l = iArr;
        this.m = new int[iHighestOneBit];
        this.n = 2;
        this.o = 0;
        this.p = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
