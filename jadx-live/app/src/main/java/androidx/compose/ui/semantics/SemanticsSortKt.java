package androidx.compose.ui.semantics;

import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.text.selection.b;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.LayoutDirection;
import d9.q;
import e9.d0;
import e9.h0;
import g9.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SemanticsSortKt {
    private static final e UnmergedConfigComparator;
    private static final Comparator<SemanticsNode>[] semanticComparators;

    /* JADX INFO: renamed from: androidx.compose.ui.semantics.SemanticsSortKt$sortByGeometryGroupings$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public final Boolean invoke(SemanticsNode semanticsNode) {
            return Boolean.FALSE;
        }
    }

    static {
        Comparator<SemanticsNode>[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            final Comparator comparator = i10 == 0 ? RtlBoundsComparator.INSTANCE : LtrBoundsComparator.INSTANCE;
            final Comparator<LayoutNode> zComparator$ui_release = LayoutNode.Companion.getZComparator$ui_release();
            final Comparator comparator2 = new Comparator() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$special$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t10) {
                    int iCompare = comparator.compare(t2, t10);
                    return iCompare != 0 ? iCompare : zComparator$ui_release.compare(((SemanticsNode) t2).getLayoutNode$ui_release(), ((SemanticsNode) t10).getLayoutNode$ui_release());
                }
            };
            comparatorArr[i10] = new Comparator() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$special$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t10) {
                    int iCompare = comparator2.compare(t2, t10);
                    return iCompare != 0 ? iCompare : a.a(Integer.valueOf(((SemanticsNode) t2).getId()), Integer.valueOf(((SemanticsNode) t10).getId()));
                }
            };
            i10++;
        }
        semanticComparators = comparatorArr;
        UnmergedConfigComparator = SemanticsSortKt$UnmergedConfigComparator$1.INSTANCE;
    }

    private static final void geometryDepthFirstSearch(SemanticsNode semanticsNode, ArrayList<SemanticsNode> arrayList, c cVar, c cVar2, MutableIntObjectMap<List<SemanticsNode>> mutableIntObjectMap) {
        boolean zBooleanValue = ((Boolean) semanticsNode.getUnmergedConfig$ui_release().getOrElse(SemanticsProperties.INSTANCE.getIsTraversalGroup(), SemanticsSortKt$geometryDepthFirstSearch$isTraversalGroup$1.INSTANCE)).booleanValue();
        if ((zBooleanValue || ((Boolean) cVar2.invoke(semanticsNode)).booleanValue()) && ((Boolean) cVar.invoke(semanticsNode)).booleanValue()) {
            arrayList.add(semanticsNode);
        }
        if (zBooleanValue) {
            mutableIntObjectMap.set(semanticsNode.getId(), subtreeSortedByGeometryGrouping(semanticsNode, cVar, cVar2, semanticsNode.getChildren()));
            return;
        }
        List<SemanticsNode> children = semanticsNode.getChildren();
        int size = children.size();
        for (int i10 = 0; i10 < size; i10++) {
            geometryDepthFirstSearch(children.get(i10), arrayList, cVar, cVar2, mutableIntObjectMap);
        }
    }

    private static final boolean placedEntryRowOverlaps(ArrayList<q> arrayList, SemanticsNode semanticsNode) {
        float top = semanticsNode.getBoundsInWindow().getTop();
        float bottom = semanticsNode.getBoundsInWindow().getBottom();
        boolean z10 = top >= bottom;
        int iH = d0.h(arrayList);
        if (iH >= 0) {
            int i10 = 0;
            while (true) {
                Rect rect = (Rect) arrayList.get(i10).f1832j;
                boolean z11 = rect.getTop() >= rect.getBottom();
                if (!z10 && !z11 && Math.max(top, rect.getTop()) < Math.min(bottom, rect.getBottom())) {
                    arrayList.set(i10, new q(rect.intersect(0.0f, top, Float.POSITIVE_INFINITY, bottom), arrayList.get(i10).k));
                    ((List) arrayList.get(i10).k).add(semanticsNode);
                    return true;
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    public static final List<SemanticsNode> sortByGeometryGroupings(SemanticsNode semanticsNode, List<SemanticsNode> list, c cVar, IntObjectMap<List<SemanticsNode>> intObjectMap) {
        int size = 0;
        char c = semanticsNode.getLayoutInfo().getLayoutDirection() == LayoutDirection.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iH = d0.h(list);
        if (iH >= 0) {
            int i10 = 0;
            while (true) {
                SemanticsNode semanticsNode2 = list.get(i10);
                if (i10 == 0 || !placedEntryRowOverlaps(arrayList, semanticsNode2)) {
                    arrayList.add(new q(semanticsNode2.getBoundsInWindow(), d0.j(semanticsNode2)));
                }
                if (i10 == iH) {
                    break;
                }
                i10++;
            }
        }
        h0.p(arrayList, TopBottomBoundsComparator.INSTANCE);
        ArrayList arrayList2 = new ArrayList();
        Comparator<SemanticsNode> comparator = semanticComparators[c ^ 1];
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            q qVar = (q) arrayList.get(i11);
            h0.p((List) qVar.k, comparator);
            arrayList2.addAll((Collection) qVar.k);
        }
        h0.p(arrayList2, new b(UnmergedConfigComparator, 1));
        while (size <= d0.h(arrayList2)) {
            List<SemanticsNode> list2 = intObjectMap.get(((SemanticsNode) arrayList2.get(size)).getId());
            if (list2 != null) {
                if (((Boolean) cVar.invoke(arrayList2.get(size))).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    public static /* synthetic */ List sortByGeometryGroupings$default(SemanticsNode semanticsNode, List list, c cVar, IntObjectMap intObjectMap, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = AnonymousClass1.INSTANCE;
        }
        if ((i10 & 4) != 0) {
            intObjectMap = IntObjectMapKt.intObjectMapOf();
        }
        return sortByGeometryGroupings(semanticsNode, list, cVar, intObjectMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortByGeometryGroupings$lambda$3(e eVar, Object obj, Object obj2) {
        return ((Number) eVar.invoke(obj, obj2)).intValue();
    }

    public static final List<SemanticsNode> subtreeSortedByGeometryGrouping(SemanticsNode semanticsNode, c cVar, c cVar2, List<SemanticsNode> list) {
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            geometryDepthFirstSearch(list.get(i10), arrayList, cVar, cVar2, mutableIntObjectMapMutableIntObjectMapOf);
        }
        return sortByGeometryGroupings(semanticsNode, arrayList, cVar2, mutableIntObjectMapMutableIntObjectMapOf);
    }
}
