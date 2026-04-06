package androidx.compose.ui.util;

import androidx.collection.MutableScatterSet;
import d9.i;
import e9.d0;
import e9.i0;
import e9.m0;
import e9.p0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ListUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> void appendElement(Appendable appendable, T t2, c cVar) throws IOException {
        if (cVar != null) {
            appendable.append((CharSequence) cVar.invoke(t2));
            return;
        }
        if (t2 == 0 ? true : t2 instanceof CharSequence) {
            appendable.append((CharSequence) t2);
        } else if (t2 instanceof Character) {
            appendable.append(((Character) t2).charValue());
        } else {
            appendable.append(t2.toString());
        }
    }

    public static final <T> boolean fastAll(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((Boolean) cVar.invoke(list.get(i10))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean fastAny(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Boolean) cVar.invoke(list.get(i10))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <T, K> List<T> fastDistinctBy(List<? extends T> list, c cVar) {
        MutableScatterSet mutableScatterSet = new MutableScatterSet(list.size());
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (mutableScatterSet.add(cVar.invoke(t2))) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static final <T> List<T> fastFilter(List<? extends T> list, c cVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (((Boolean) cVar.invoke(t2)).booleanValue()) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static final <T> List<T> fastFilterNotNull(List<? extends T> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (t2 != null) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    public static final <T, R> List<R> fastFilteredMap(List<? extends T> list, c cVar, c cVar2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (((Boolean) cVar.invoke(t2)).booleanValue()) {
                arrayList.add(cVar2.invoke(t2));
            }
        }
        return arrayList;
    }

    public static final <T> T fastFirst(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (((Boolean) cVar.invoke(t2)).booleanValue()) {
                return t2;
            }
        }
        throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new i();
    }

    public static final <T> T fastFirstOrNull(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            T t2 = list.get(i10);
            if (((Boolean) cVar.invoke(t2)).booleanValue()) {
                return t2;
            }
        }
        return null;
    }

    public static final <T, R> List<R> fastFlatMap(List<? extends T> list, c cVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            i0.r((Iterable) cVar.invoke(list.get(i10)), arrayList);
        }
        return arrayList;
    }

    public static final <T, R> R fastFold(List<? extends T> list, R r10, e eVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            r10 = (R) eVar.invoke(r10, list.get(i10));
        }
        return r10;
    }

    public static final <T> void fastForEach(List<? extends T> list, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            cVar.invoke(list.get(i10));
        }
    }

    public static final <T> void fastForEachIndexed(List<? extends T> list, e eVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            eVar.invoke(Integer.valueOf(i10), list.get(i10));
        }
    }

    public static final <T> void fastForEachReversed(List<? extends T> list, c cVar) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i10 = size - 1;
            cVar.invoke(list.get(size));
            if (i10 < 0) {
                return;
            } else {
                size = i10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, A extends Appendable> A fastJoinTo(List<? extends T> list, A a9, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, c cVar) throws IOException {
        a9.append(charSequence2);
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            T t2 = list.get(i12);
            i11++;
            if (i11 > 1) {
                a9.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            appendElement(a9, t2, cVar);
        }
        if (i10 >= 0 && i11 > i10) {
            a9.append(charSequence4);
        }
        a9.append(charSequence3);
        return a9;
    }

    public static final <T> String fastJoinToString(List<? extends T> list, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, c cVar) {
        return ((StringBuilder) fastJoinTo(list, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, cVar)).toString();
    }

    public static /* synthetic */ String fastJoinToString$default(List list, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            cVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        c cVar2 = cVar;
        return fastJoinToString(list, charSequence, charSequence2, charSequence3, i10, charSequence5, cVar2);
    }

    public static final <T> T fastLastOrNull(List<? extends T> list, c cVar) {
        int size = list.size() - 1;
        if (size < 0) {
            return null;
        }
        while (true) {
            int i10 = size - 1;
            T t2 = list.get(size);
            if (((Boolean) cVar.invoke(t2)).booleanValue()) {
                return t2;
            }
            if (i10 < 0) {
                return null;
            }
            size = i10;
        }
    }

    public static final <T, R> List<R> fastMap(List<? extends T> list, c cVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(cVar.invoke(list.get(i10)));
        }
        return arrayList;
    }

    public static final <T, R> List<R> fastMapIndexed(List<? extends T> list, e eVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(eVar.invoke(Integer.valueOf(i10), list.get(i10)));
        }
        return arrayList;
    }

    public static final <T, R> List<R> fastMapIndexedNotNull(List<? extends T> list, e eVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object objInvoke = eVar.invoke(Integer.valueOf(i10), list.get(i10));
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    public static final <T, R> List<R> fastMapNotNull(List<? extends T> list, c cVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object objInvoke = cVar.invoke(list.get(i10));
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    public static final <T, R, C extends Collection<? super R>> C fastMapTo(List<? extends T> list, C c, c cVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            c.add(cVar.invoke(list.get(i10)));
        }
        return c;
    }

    public static final <T, R extends Comparable<? super R>> T fastMaxBy(List<? extends T> list, c cVar) {
        if (list.isEmpty()) {
            return null;
        }
        T t2 = list.get(0);
        Comparable comparable = (Comparable) cVar.invoke(t2);
        int iH = d0.h(list);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                T t10 = list.get(i10);
                Comparable comparable2 = (Comparable) cVar.invoke(t10);
                if (comparable.compareTo(comparable2) < 0) {
                    t2 = t10;
                    comparable = comparable2;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return t2;
    }

    public static final <T, R extends Comparable<? super R>> R fastMaxOfOrDefault(List<? extends T> list, R r10, c cVar) {
        if (list.isEmpty()) {
            return r10;
        }
        R r11 = (R) cVar.invoke(list.get(0));
        int iH = d0.h(list);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                Comparable comparable = (Comparable) cVar.invoke(list.get(i10));
                if (comparable.compareTo(r11) > 0) {
                    r11 = (R) comparable;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return (R) r11;
    }

    public static final <T, R extends Comparable<? super R>> R fastMaxOfOrNull(List<? extends T> list, c cVar) {
        if (list.isEmpty()) {
            return null;
        }
        R r10 = (R) cVar.invoke(list.get(0));
        int iH = d0.h(list);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                Comparable comparable = (Comparable) cVar.invoke(list.get(i10));
                if (comparable.compareTo(r10) > 0) {
                    r10 = (R) comparable;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return (R) r10;
    }

    public static final <T, R extends Comparable<? super R>> T fastMinByOrNull(List<? extends T> list, c cVar) {
        if (list.isEmpty()) {
            return null;
        }
        T t2 = list.get(0);
        Comparable comparable = (Comparable) cVar.invoke(t2);
        int iH = d0.h(list);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                T t10 = list.get(i10);
                Comparable comparable2 = (Comparable) cVar.invoke(t10);
                if (comparable.compareTo(comparable2) > 0) {
                    t2 = t10;
                    comparable = comparable2;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return t2;
    }

    public static final <S, T extends S> S fastReduce(List<? extends T> list, e eVar) {
        if (list.isEmpty()) {
            throwUnsupportedOperationException("Empty collection can't be reduced.");
        }
        S s10 = (S) m0.B(list);
        int iH = d0.h(list);
        int i10 = 1;
        if (1 <= iH) {
            while (true) {
                s10 = (S) eVar.invoke(s10, list.get(i10));
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return s10;
    }

    public static final <T> int fastSumBy(List<? extends T> list, c cVar) {
        int size = list.size();
        int iIntValue = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iIntValue += ((Number) cVar.invoke(list.get(i10))).intValue();
        }
        return iIntValue;
    }

    public static final <T, R, V> List<V> fastZip(List<? extends T> list, List<? extends R> list2, e eVar) {
        int iMin = Math.min(list.size(), list2.size());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(eVar.invoke(list.get(i10), list2.get(i10)));
        }
        return arrayList;
    }

    public static final <T, R> List<R> fastZipWithNext(List<? extends T> list, e eVar) {
        if (list.size() <= 1) {
            return p0.f1915j;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        T t2 = list.get(0);
        int iH = d0.h(list);
        while (i10 < iH) {
            i10++;
            T t10 = list.get(i10);
            arrayList.add(eVar.invoke(t2, t10));
            t2 = t10;
        }
        return arrayList;
    }

    public static final Void throwNoSuchElementException(String str) {
        throw new NoSuchElementException(str);
    }

    public static final void throwUnsupportedOperationException(String str) {
        throw new UnsupportedOperationException(str);
    }
}
