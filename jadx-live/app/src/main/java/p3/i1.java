package p3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i1 extends n0 implements Set {
    public static final /* synthetic */ int l = 0;
    public transient s0 k;

    public static int h(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            com.bumptech.glide.d.n(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static i1 i(int i10, Object... objArr) {
        if (i10 == 0) {
            return r2.f2855s;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new y2(obj);
        }
        int iH = h(i10);
        Object[] objArr2 = new Object[iH];
        int i11 = iH - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(a5.a.h(i14, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iQ = v.q(iHashCode);
            while (true) {
                int i15 = iQ & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iQ++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new y2(obj4);
        }
        if (h(i13) < iH / 2) {
            return i(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new r2(objArr, i12, objArr2, i11, i13);
    }

    public static i1 j(Collection collection) {
        if ((collection instanceof i1) && !(collection instanceof SortedSet)) {
            i1 i1Var = (i1) collection;
            if (!i1Var.f()) {
                return i1Var;
            }
        }
        Object[] array = collection.toArray();
        return i(array.length, array);
    }

    @Override // p3.n0
    public s0 a() {
        s0 s0Var = this.k;
        if (s0Var != null) {
            return s0Var;
        }
        s0 s0VarK = k();
        this.k = s0VarK;
        return s0VarK;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof i1) && (this instanceof r2) && (((i1) obj) instanceof r2) && hashCode() != obj.hashCode()) {
            return false;
        }
        return v.h(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return v.l(this);
    }

    public s0 k() {
        Object[] array = toArray(n0.f2845j);
        q0 q0Var = s0.k;
        return s0.h(array.length, array);
    }
}
