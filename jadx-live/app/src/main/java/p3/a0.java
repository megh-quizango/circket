package p3;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f2822s = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Object f2823j;
    public transient int[] k;
    public transient Object[] l;
    public transient Object[] m;
    public transient int n;
    public transient int o;
    public transient y p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public transient y f2824q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public transient q f2825r;

    public static a0 a() {
        a0 a0Var = new a0();
        a0Var.n = Math.min(Math.max(3, 1), 1073741823);
        return a0Var;
    }

    public static a0 b(int i10) {
        a0 a0Var = new a0();
        com.bumptech.glide.d.n(i10 >= 0, "Expected size must be >= 0");
        a0Var.n = Math.min(Math.max(i10, 1), 1073741823);
        return a0Var;
    }

    public final Map c() {
        Object obj = this.f2823j;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.n += 32;
        Map mapC = c();
        if (mapC != null) {
            this.n = Math.min(Math.max(size(), 3), 1073741823);
            mapC.clear();
            this.f2823j = null;
            this.o = 0;
            return;
        }
        Arrays.fill(j(), 0, this.o, (Object) null);
        Arrays.fill(k(), 0, this.o, (Object) null);
        Object obj = this.f2823j;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(i(), 0, this.o, 0);
        this.o = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapC = c();
        return mapC != null ? mapC.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.o; i10++) {
            if (ea.f0.t(obj, k()[i10])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.n & 31)) - 1;
    }

    public final int e(Object obj) {
        if (g()) {
            return -1;
        }
        int iR = v.r(obj);
        int iD = d();
        Object obj2 = this.f2823j;
        Objects.requireNonNull(obj2);
        int iS = v.s(iR & iD, obj2);
        if (iS == 0) {
            return -1;
        }
        int i10 = ~iD;
        int i11 = iR & i10;
        do {
            int i12 = iS - 1;
            int i13 = i()[i12];
            if ((i13 & i10) == i11 && ea.f0.t(obj, j()[i12])) {
                return i12;
            }
            iS = i13 & iD;
        } while (iS != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        y yVar = this.f2824q;
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(this, 0);
        this.f2824q = yVar2;
        return yVar2;
    }

    public final void f(int i10, int i11) {
        Object obj = this.f2823j;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        Object[] objArrJ = j();
        Object[] objArrK = k();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrJ[i10] = null;
            objArrK[i10] = null;
            iArrI[i10] = 0;
            return;
        }
        Object obj2 = objArrJ[i12];
        objArrJ[i10] = obj2;
        objArrK[i10] = objArrK[i12];
        objArrJ[i12] = null;
        objArrK[i12] = null;
        iArrI[i10] = iArrI[i12];
        iArrI[i12] = 0;
        int iR = v.r(obj2) & i11;
        int iS = v.s(iR, obj);
        if (iS == size) {
            v.t(iR, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = iS - 1;
            int i14 = iArrI[i13];
            int i15 = i14 & i11;
            if (i15 == size) {
                iArrI[i13] = v.n(i14, i10 + 1, i11);
                return;
            }
            iS = i15;
        }
    }

    public final boolean g() {
        return this.f2823j == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        return k()[iE];
    }

    public final Object h(Object obj) {
        if (!g()) {
            int iD = d();
            Object obj2 = this.f2823j;
            Objects.requireNonNull(obj2);
            int iO = v.o(obj, null, iD, obj2, i(), j(), null);
            if (iO != -1) {
                Object obj3 = k()[iO];
                f(iO, iD);
                this.o--;
                this.n += 32;
                return obj3;
            }
        }
        return f2822s;
    }

    public final int[] i() {
        int[] iArr = this.k;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.l;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] k() {
        Object[] objArr = this.m;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        y yVar = this.p;
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(this, 1);
        this.p = yVar2;
        return yVar2;
    }

    public final int l(int i10, int i11, int i12, int i13) {
        Object objF = v.f(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            v.t(i12 & i14, i13 + 1, objF);
        }
        Object obj = this.f2823j;
        Objects.requireNonNull(obj);
        int[] iArrI = i();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iS = v.s(i15, obj);
            while (iS != 0) {
                int i16 = iS - 1;
                int i17 = iArrI[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iS2 = v.s(i19, objF);
                v.t(i19, iS, objF);
                iArrI[i16] = v.n(i18, iS2, i14);
                iS = i17 & i10;
            }
        }
        this.f2823j = objF;
        this.n = v.n(this.n, 32 - Integer.numberOfLeadingZeros(i14), 31);
        return i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fe -> B:37:0x00e4). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p3.a0.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapC = c();
        if (mapC != null) {
            return mapC.remove(obj);
        }
        Object objH = h(obj);
        if (objH == f2822s) {
            return null;
        }
        return objH;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapC = c();
        return mapC != null ? mapC.size() : this.o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        q qVar = this.f2825r;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this, 2);
        this.f2825r = qVar2;
        return qVar2;
    }
}
