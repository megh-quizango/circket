package e9;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i0 extends h0 {
    public static void q(PersistentCollection.Builder builder, aa.h elements) {
        kotlin.jvm.internal.s.g(builder, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            builder.add(it.next());
        }
    }

    public static void r(Iterable elements, Collection collection) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void s(Collection collection, Object[] elements) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        collection.addAll(t.d(elements));
    }

    public static final boolean t(Iterable iterable, s9.c cVar, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) cVar.invoke(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static void u(Iterable elements, Collection collection) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        collection.removeAll(elements instanceof Collection ? (Collection) elements : m0.S(elements));
    }

    public static void v(Collection collection, aa.h elements) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        List listC = aa.t.c(elements);
        if (listC.isEmpty()) {
            return;
        }
        collection.removeAll(listC);
    }

    public static void w(Collection collection, Object[] elements) {
        kotlin.jvm.internal.s.g(collection, "<this>");
        kotlin.jvm.internal.s.g(elements, "elements");
        if (elements.length == 0) {
            return;
        }
        collection.removeAll(t.d(elements));
    }

    public static void x(List list, s9.c predicate) {
        int iH;
        kotlin.jvm.internal.s.g(list, "<this>");
        kotlin.jvm.internal.s.g(predicate, "predicate");
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof t9.a) || (list instanceof t9.b)) {
                t(list, predicate, true);
                return;
            } else {
                kotlin.jvm.internal.p0.g(list, "kotlin.collections.MutableIterable");
                throw null;
            }
        }
        int iH2 = d0.h(list);
        int i10 = 0;
        if (iH2 >= 0) {
            int i11 = 0;
            while (true) {
                Object obj = list.get(i10);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i11 != i10) {
                        list.set(i11, obj);
                    }
                    i11++;
                }
                if (i10 == iH2) {
                    break;
                } else {
                    i10++;
                }
            }
            i10 = i11;
        }
        if (i10 >= list.size() || i10 > (iH = d0.h(list))) {
            return;
        }
        while (true) {
            list.remove(iH);
            if (iH == i10) {
                return;
            } else {
                iH--;
            }
        }
    }

    public static Object y(List list) {
        kotlin.jvm.internal.s.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(d0.h(list));
    }
}
