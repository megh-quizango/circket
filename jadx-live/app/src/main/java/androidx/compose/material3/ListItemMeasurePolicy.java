package androidx.compose.material3;

import androidx.compose.material3.ListItemType;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import e9.m0;
import java.util.List;
import kotlin.jvm.internal.p;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ListItemMeasurePolicy implements MultiContentMeasurePolicy {

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicHeight$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class AnonymousClass1 extends p implements e {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, IntrinsicMeasurable.class, "maxIntrinsicHeight", "maxIntrinsicHeight(I)I", 0);
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10) {
            return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i10));
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class C05321 extends p implements e {
        public static final C05321 INSTANCE = new C05321();

        public C05321() {
            super(2, IntrinsicMeasurable.class, "maxIntrinsicWidth", "maxIntrinsicWidth(I)I", 0);
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10) {
            return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i10));
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class C05331 extends p implements e {
        public static final C05331 INSTANCE = new C05331();

        public C05331() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10) {
            return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i10));
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class C05341 extends p implements e {
        public static final C05341 INSTANCE = new C05341();

        public C05341() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicWidth", "minIntrinsicWidth(I)I", 0);
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i10) {
            return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i10));
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
        }
    }

    private final int calculateIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10, e eVar) {
        int iIntValue;
        int iIntValue2;
        List<? extends IntrinsicMeasurable> list2 = list.get(0);
        List<? extends IntrinsicMeasurable> list3 = list.get(1);
        List<? extends IntrinsicMeasurable> list4 = list.get(2);
        List<? extends IntrinsicMeasurable> list5 = list.get(3);
        List<? extends IntrinsicMeasurable> list6 = list.get(4);
        int iSubtractConstraintSafely = ListItemKt.subtractConstraintSafely(i10, intrinsicMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding())));
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) m0.C(list5);
        if (intrinsicMeasurable != null) {
            iIntValue = ((Number) eVar.invoke(intrinsicMeasurable, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = ListItemKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) m0.C(list6);
        if (intrinsicMeasurable2 != null) {
            iIntValue2 = ((Number) eVar.invoke(intrinsicMeasurable2, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = ListItemKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        Object obj = (IntrinsicMeasurable) m0.C(list3);
        int iIntValue3 = obj != null ? ((Number) eVar.invoke(obj, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        Object obj2 = (IntrinsicMeasurable) m0.C(list4);
        int iIntValue4 = obj2 != null ? ((Number) eVar.invoke(obj2, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        int iM1968invokeZLSjz4$material3_release = ListItemType.Companion.m1968invokeZLSjz4$material3_release(iIntValue3 > 0, iIntValue4 > 0, ListItemKt.isSupportingMultilineHeuristic(intrinsicMeasureScope, iIntValue4));
        Object obj3 = (IntrinsicMeasurable) m0.C(list2);
        return ListItemKt.m1953calculateHeightN4Jib3Y(intrinsicMeasureScope, iIntValue, iIntValue2, obj3 != null ? ((Number) eVar.invoke(obj3, Integer.valueOf(i10))).intValue() : 0, iIntValue3, iIntValue4, iM1968invokeZLSjz4$material3_release, intrinsicMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(ListItemKt.m1955verticalPaddingyh95HIg(iM1968invokeZLSjz4$material3_release) * 2)), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
    }

    private final int calculateIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10, e eVar) {
        List<? extends IntrinsicMeasurable> list2 = list.get(0);
        List<? extends IntrinsicMeasurable> list3 = list.get(1);
        List<? extends IntrinsicMeasurable> list4 = list.get(2);
        List<? extends IntrinsicMeasurable> list5 = list.get(3);
        List<? extends IntrinsicMeasurable> list6 = list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) m0.C(list5);
        int iIntValue = intrinsicMeasurable != null ? ((Number) eVar.invoke(intrinsicMeasurable, Integer.valueOf(i10))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) m0.C(list6);
        int iIntValue2 = intrinsicMeasurable2 != null ? ((Number) eVar.invoke(intrinsicMeasurable2, Integer.valueOf(i10))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) m0.C(list2);
        int iIntValue3 = intrinsicMeasurable3 != null ? ((Number) eVar.invoke(intrinsicMeasurable3, Integer.valueOf(i10))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) m0.C(list3);
        int iIntValue4 = intrinsicMeasurable4 != null ? ((Number) eVar.invoke(intrinsicMeasurable4, Integer.valueOf(i10))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) m0.C(list4);
        return ListItemKt.m1954calculateWidthyeHjK3Y(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue3, iIntValue4, intrinsicMeasurable5 != null ? ((Number) eVar.invoke(intrinsicMeasurable5, Integer.valueOf(i10))).intValue() : 0, intrinsicMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding())), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10) {
        return calculateIntrinsicHeight(intrinsicMeasureScope, list, i10, AnonymousClass1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10) {
        return calculateIntrinsicWidth(intrinsicMeasureScope, list, i10, C05321.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo641measure3p2s80s(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j10) {
        long j11;
        Placeable placeableMo5543measureBRTryo0;
        float f;
        List<? extends Measurable> list2;
        long j12;
        Placeable placeableMo5543measureBRTryo02;
        float f8;
        Placeable placeableMo5543measureBRTryo03;
        List<? extends Measurable> list3 = list.get(0);
        List<? extends Measurable> list4 = list.get(1);
        List<? extends Measurable> list5 = list.get(2);
        List<? extends Measurable> list6 = list.get(3);
        List<? extends Measurable> list7 = list.get(4);
        long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null);
        float listItemStartPadding = ListItemKt.getListItemStartPadding();
        float listItemEndPadding = ListItemKt.getListItemEndPadding();
        int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(listItemStartPadding + listItemEndPadding));
        Measurable measurable = (Measurable) m0.C(list6);
        int iMinIntrinsicWidth = measurable != null ? measurable.minIntrinsicWidth(Constraints.m6791getMaxHeightimpl(j10)) : 0;
        Measurable measurable2 = (Measurable) m0.C(list7);
        int iSubtractConstraintSafely = ListItemKt.subtractConstraintSafely(Constraints.m6792getMaxWidthimpl(jM6782copyZbe2FdA$default), iMinIntrinsicWidth + (measurable2 != null ? measurable2.minIntrinsicWidth(Constraints.m6791getMaxHeightimpl(j10)) : 0) + iMo368roundToPx0680j_4);
        Measurable measurable3 = (Measurable) m0.C(list5);
        boolean zIsSupportingMultilineHeuristic = ListItemKt.isSupportingMultilineHeuristic(measureScope, measurable3 != null ? measurable3.minIntrinsicHeight(iSubtractConstraintSafely) : 0);
        ListItemType.Companion companion = ListItemType.Companion;
        float f10 = 2;
        long jM6811offsetNN6EwU = ConstraintsKt.m6811offsetNN6EwU(jM6782copyZbe2FdA$default, -iMo368roundToPx0680j_4, -measureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(ListItemKt.m1955verticalPaddingyh95HIg(companion.m1968invokeZLSjz4$material3_release(m0.C(list4) != null, m0.C(list5) != null, zIsSupportingMultilineHeuristic)) * f10)));
        Measurable measurable4 = (Measurable) m0.C(list6);
        Placeable placeableMo5543measureBRTryo04 = measurable4 != null ? measurable4.mo5543measureBRTryo0(jM6811offsetNN6EwU) : null;
        int iWidthOrZero = TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo04);
        Measurable measurable5 = (Measurable) m0.C(list7);
        if (measurable5 != null) {
            j11 = jM6811offsetNN6EwU;
            placeableMo5543measureBRTryo0 = measurable5.mo5543measureBRTryo0(ConstraintsKt.m6812offsetNN6EwU$default(j11, -iWidthOrZero, 0, 2, null));
        } else {
            j11 = jM6811offsetNN6EwU;
            placeableMo5543measureBRTryo0 = null;
        }
        int iWidthOrZero2 = TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo0) + iWidthOrZero;
        Measurable measurable6 = (Measurable) m0.C(list3);
        if (measurable6 != null) {
            list2 = list5;
            f = f10;
            j12 = j11;
            placeableMo5543measureBRTryo02 = measurable6.mo5543measureBRTryo0(ConstraintsKt.m6812offsetNN6EwU$default(j11, -iWidthOrZero2, 0, 2, null));
        } else {
            f = f10;
            list2 = list5;
            j12 = j11;
            placeableMo5543measureBRTryo02 = null;
        }
        int iHeightOrZero = TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo02);
        Measurable measurable7 = (Measurable) m0.C(list2);
        if (measurable7 != null) {
            f8 = f;
            placeableMo5543measureBRTryo03 = measurable7.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j12, -iWidthOrZero2, -iHeightOrZero));
        } else {
            f8 = f;
            placeableMo5543measureBRTryo03 = null;
        }
        int iHeightOrZero2 = TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo03) + iHeightOrZero;
        boolean z10 = (placeableMo5543measureBRTryo03 == null || placeableMo5543measureBRTryo03.get(AlignmentLineKt.getFirstBaseline()) == placeableMo5543measureBRTryo03.get(AlignmentLineKt.getLastBaseline())) ? false : true;
        Measurable measurable8 = (Measurable) m0.C(list4);
        Placeable placeableMo5543measureBRTryo05 = measurable8 != null ? measurable8.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j12, -iWidthOrZero2, -iHeightOrZero2)) : null;
        int iM1968invokeZLSjz4$material3_release = companion.m1968invokeZLSjz4$material3_release(placeableMo5543measureBRTryo05 != null, placeableMo5543measureBRTryo03 != null, z10);
        float fM1955verticalPaddingyh95HIg = ListItemKt.m1955verticalPaddingyh95HIg(iM1968invokeZLSjz4$material3_release);
        return ListItemKt.place(measureScope, ListItemKt.m1954calculateWidthyeHjK3Y(measureScope, TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo04), TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo0), TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo02), TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo05), TextFieldImplKt.widthOrZero(placeableMo5543measureBRTryo03), iMo368roundToPx0680j_4, j10), ListItemKt.m1953calculateHeightN4Jib3Y(measureScope, TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo04), TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo0), TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo02), TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo05), TextFieldImplKt.heightOrZero(placeableMo5543measureBRTryo03), iM1968invokeZLSjz4$material3_release, measureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(fM1955verticalPaddingyh95HIg * f8)), j10), placeableMo5543measureBRTryo04, placeableMo5543measureBRTryo0, placeableMo5543measureBRTryo02, placeableMo5543measureBRTryo05, placeableMo5543measureBRTryo03, ListItemType.m1960equalsimpl0(iM1968invokeZLSjz4$material3_release, companion.m1966getThreeLineAlXitO8()), measureScope.mo368roundToPx0680j_4(listItemStartPadding), measureScope.mo368roundToPx0680j_4(listItemEndPadding), measureScope.mo368roundToPx0680j_4(fM1955verticalPaddingyh95HIg));
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10) {
        return calculateIntrinsicHeight(intrinsicMeasureScope, list, i10, C05331.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i10) {
        return calculateIntrinsicWidth(intrinsicMeasureScope, list, i10, C05341.INSTANCE);
    }
}
