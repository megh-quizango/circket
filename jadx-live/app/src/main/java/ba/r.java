package ba;

import e9.d0;
import e9.e0;
import e9.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class r extends q {
    public static String b(String str) {
        Comparable comparable;
        kotlin.jvm.internal.s.g(str, "<this>");
        List listC = aa.t.c(new z(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!a0.C((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(e0.n(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!a.b(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listC.size();
        int iH = d0.h(listC);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listC) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                d0.m();
                throw null;
            }
            String str3 = (String) obj3;
            String strT = ((i10 == 0 || i10 == iH) && a0.C(str3)) ? null : c0.T(iIntValue, str3);
            if (strT != null) {
                arrayList3.add(strT);
            }
            i10 = i12;
        }
        StringBuilder sb = new StringBuilder(length3);
        m0.F(arrayList3, sb, null, 124);
        return sb.toString();
    }

    public static String c(String str) {
        kotlin.jvm.internal.s.g(str, "<this>");
        if (a0.C("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listC = aa.t.c(new z(str));
        int length = str.length();
        listC.size();
        int iH = d0.h(listC);
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        int i10 = 0;
        while (true) {
            String strSubstring = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                m0.F(arrayList, sb, null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                d0.m();
                throw null;
            }
            String str2 = (String) next;
            if ((i10 != 0 && i10 != iH) || !a0.C(str2)) {
                int length2 = str2.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!a.b(str2.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1 && y.r(str2, "|", i12, false)) {
                    strSubstring = str2.substring("|".length() + i12);
                    kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i10 = i11;
        }
    }
}
