package e9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends c0 {
    public static ArrayList d(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new p(objArr, true));
    }

    public static int e(List list, int i10, s9.c cVar) {
        kotlin.jvm.internal.s.g(list, "<this>");
        l(list.size(), i10);
        int i11 = i10 - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int iIntValue = ((Number) cVar.invoke(list.get(i13))).intValue();
            if (iIntValue < 0) {
                i12 = i13 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public static int f(List list, Comparable comparable) {
        int size = list.size();
        kotlin.jvm.internal.s.g(list, "<this>");
        l(list.size(), size);
        int i10 = size - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            int iA = g9.a.a((Comparable) list.get(i12), comparable);
            if (iA < 0) {
                i11 = i12 + 1;
            } else {
                if (iA <= 0) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static y9.f g(Collection collection) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        return new y9.f(0, collection.size() - 1);
    }

    public static int h(List list) {
        kotlin.jvm.internal.s.g(list, "<this>");
        return list.size() - 1;
    }

    public static List i(Object... elements) {
        kotlin.jvm.internal.s.g(elements, "elements");
        return elements.length > 0 ? t.d(elements) : p0.f1915j;
    }

    public static ArrayList j(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new p(objArr, true));
    }

    public static final List k(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : c0.c(list.get(0)) : p0.f1915j;
    }

    public static final void l(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i11, "fromIndex (0) is greater than toIndex (", ")."));
        }
        if (i11 > i10) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.b.o(i11, i10, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static void m() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
