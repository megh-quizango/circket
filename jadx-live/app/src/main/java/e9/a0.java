package e9;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a0 extends t {
    public static Object A(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static y9.f B(int[] iArr) {
        return new y9.f(0, iArr.length - 1);
    }

    public static int C(long[] jArr) {
        kotlin.jvm.internal.s.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static int D(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Object E(int i10, Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static int F(Object[] objArr, Object obj) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (obj.equals(objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static String G(Object[] objArr, String str, int i10) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        String str2 = (i10 & 4) == 0 ? ")" : "";
        kotlin.jvm.internal.s.g(objArr, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str);
        int i11 = 0;
        for (Object obj : objArr) {
            i11++;
            if (i11 > 1) {
                sb.append((CharSequence) ", ");
            }
            ba.q.a(sb, obj, null);
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    public static int H(int[] iArr) {
        if (iArr.length == 0) {
            throw new NoSuchElementException();
        }
        int i10 = iArr[0];
        int i11 = 1;
        int length = iArr.length - 1;
        if (1 <= length) {
            while (true) {
                int i12 = iArr[i11];
                if (i10 < i12) {
                    i10 = i12;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return i10;
    }

    public static List I(Object[] objArr, y9.f indices) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        kotlin.jvm.internal.s.g(indices, "indices");
        return indices.isEmpty() ? p0.f1915j : t.d(t.q(indices.f4030j, indices.k + 1, objArr));
    }

    public static final void J(Object[] objArr, AbstractSet abstractSet) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List K(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new p(objArr, false)) : c0.c(objArr[0]) : p0.f1915j;
    }

    public static Set L(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return r0.f1918j;
        }
        if (length == 1) {
            return i1.b(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(z0.a(objArr.length));
        J(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static boolean w(Object[] objArr, Object obj) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        return F(objArr, obj) >= 0;
    }

    public static List x(int i10, Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i10;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return p0.f1915j;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return K(objArr);
        }
        if (length == 1) {
            return c0.c(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = length2 - length; i11 < length2; i11++) {
            arrayList.add(objArr[i11]);
        }
        return arrayList;
    }

    public static ArrayList y(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object z(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }
}
