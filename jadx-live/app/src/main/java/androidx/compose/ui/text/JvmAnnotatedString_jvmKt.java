package androidx.compose.ui.text;

import aa.l;
import androidx.compose.ui.text.AnnotatedString;
import d9.q;
import e9.a0;
import e9.a1;
import e9.d1;
import e9.g;
import e9.l1;
import e9.o0;
import e9.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmAnnotatedString_jvmKt {
    private static final void collectRangeTransitions(List<? extends AnnotatedString.Range<?>> list, SortedSet<Integer> sortedSet) {
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                AnnotatedString.Range<?> range = list.get(i10);
                sortedSet.add(Integer.valueOf(range.getStart()));
                sortedSet.add(Integer.valueOf(range.getEnd()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AnnotatedString transform(AnnotatedString annotatedString, s9.f fVar) {
        Integer[] numArr = {0, Integer.valueOf(annotatedString.getText().length())};
        TreeSet treeSet = new TreeSet();
        a0.J(numArr, treeSet);
        collectRangeTransitions(annotatedString.getAnnotations$ui_text(), treeSet);
        l0 l0Var = new l0();
        l0Var.f2480j = "";
        q[] qVarArr = {new q(0, 0)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(z0.a(1));
        a1.h(linkedHashMap, qVarArr);
        ArrayList arrayList = null;
        if ((treeSet instanceof RandomAccess) && (treeSet instanceof List)) {
            List list = (List) treeSet;
            int size = list.size();
            ArrayList arrayList2 = new ArrayList((size % 1 == 0 ? 0 : 1) + size);
            d1 d1Var = new d1(list);
            for (int i10 = 0; i10 >= 0 && i10 < size; i10++) {
                int i11 = size - i10;
                if (2 <= i11) {
                    i11 = 2;
                }
                if (i11 < 2) {
                    break;
                }
                int i12 = i11 + i10;
                e9.c cVar = g.Companion;
                int size2 = d1Var.f1906j.size();
                cVar.getClass();
                e9.c.d(i10, i12, size2);
                d1Var.k = i10;
                d1Var.l = i12 - i10;
                arrayList2.add(transform$lambda$0(l0Var, fVar, annotatedString, linkedHashMap, d1Var));
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator iterator = treeSet.iterator();
            s.g(iterator, "iterator");
            Iterator itA = !iterator.hasNext() ? o0.f1913j : l.a(new l1(iterator, null));
            while (itA.hasNext()) {
                arrayList3.add(transform$lambda$0(l0Var, fVar, annotatedString, linkedHashMap, (List) itA.next()));
            }
        }
        List<AnnotatedString.Range<? extends AnnotatedString.Annotation>> annotations$ui_text = annotatedString.getAnnotations$ui_text();
        if (annotations$ui_text != null) {
            arrayList = new ArrayList(annotations$ui_text.size());
            int size3 = annotations$ui_text.size();
            for (int i13 = 0; i13 < size3; i13++) {
                AnnotatedString.Range<? extends AnnotatedString.Annotation> range = annotations$ui_text.get(i13);
                AnnotatedString.Annotation item = range.getItem();
                Object obj = linkedHashMap.get(Integer.valueOf(range.getStart()));
                s.d(obj);
                int iIntValue = ((Number) obj).intValue();
                Object obj2 = linkedHashMap.get(Integer.valueOf(range.getEnd()));
                s.d(obj2);
                arrayList.add(new AnnotatedString.Range(item, iIntValue, ((Number) obj2).intValue()));
            }
        }
        return new AnnotatedString(arrayList, (String) l0Var.f2480j);
    }

    private static final Integer transform$lambda$0(l0 l0Var, s9.f fVar, AnnotatedString annotatedString, Map map, List list) {
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        l0Var.f2480j = ((String) l0Var.f2480j) + ((String) fVar.invoke(annotatedString.getText(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        return (Integer) map.put(Integer.valueOf(iIntValue2), Integer.valueOf(((String) l0Var.f2480j).length()));
    }
}
