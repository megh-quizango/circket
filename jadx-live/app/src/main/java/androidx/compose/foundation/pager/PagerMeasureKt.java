package androidx.compose.foundation.pager;

import a5.a;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.gestures.snapping.SnapPositionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import e9.a0;
import e9.d0;
import e9.p0;
import e9.q;
import ea.c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;
import s9.c;
import y9.d;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerMeasureKt {
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    private static final MeasuredPage calculateNewCurrentPage(int i10, List<MeasuredPage> list, int i11, int i12, int i13, SnapPosition snapPosition, int i14) {
        MeasuredPage measuredPage;
        if (list.isEmpty()) {
            measuredPage = null;
        } else {
            MeasuredPage measuredPage2 = list.get(0);
            MeasuredPage measuredPage3 = measuredPage2;
            float f = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(i10, i11, i12, i13, measuredPage3.getOffset(), measuredPage3.getIndex(), snapPosition, i14));
            int iH = d0.h(list);
            if (1 <= iH) {
                int i15 = 1;
                while (true) {
                    MeasuredPage measuredPage4 = list.get(i15);
                    MeasuredPage measuredPage5 = measuredPage4;
                    float f8 = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(i10, i11, i12, i13, measuredPage5.getOffset(), measuredPage5.getIndex(), snapPosition, i14));
                    if (Float.compare(f, f8) < 0) {
                        f = f8;
                        measuredPage2 = measuredPage4;
                    }
                    if (i15 == iH) {
                        break;
                    }
                    i15++;
                }
            }
            measuredPage = measuredPage2;
        }
        return measuredPage;
    }

    private static final List<MeasuredPage> calculatePagesOffsets(LazyLayoutMeasureScope lazyLayoutMeasureScope, List<MeasuredPage> list, List<MeasuredPage> list2, List<MeasuredPage> list3, int i10, int i11, int i12, int i13, int i14, Orientation orientation, boolean z10, Density density, int i15, int i16) {
        int i17 = i14;
        int i18 = i16 + i15;
        int i19 = orientation == Orientation.Vertical ? i11 : i10;
        boolean z11 = i12 < Math.min(i19, i13);
        if (z11 && i17 != 0) {
            throw new IllegalStateException(a.h(i17, "non-zero pagesScrollOffset=").toString());
        }
        ArrayList arrayList = new ArrayList(list3.size() + list2.size() + list.size());
        if (!z11) {
            int size = list2.size();
            int i20 = i17;
            for (int i21 = 0; i21 < size; i21++) {
                MeasuredPage measuredPage = list2.get(i21);
                i20 -= i18;
                measuredPage.position(i20, i10, i11);
                arrayList.add(measuredPage);
            }
            int size2 = list.size();
            for (int i22 = 0; i22 < size2; i22++) {
                MeasuredPage measuredPage2 = list.get(i22);
                measuredPage2.position(i17, i10, i11);
                arrayList.add(measuredPage2);
                i17 += i18;
            }
            int size3 = list3.size();
            for (int i23 = 0; i23 < size3; i23++) {
                MeasuredPage measuredPage3 = list3.get(i23);
                measuredPage3.position(i17, i10, i11);
                arrayList.add(measuredPage3);
                i17 += i18;
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i24 = 0; i24 < size4; i24++) {
                iArr[i24] = i16;
            }
            int[] iArr2 = new int[size4];
            for (int i25 = 0; i25 < size4; i25++) {
                iArr2[i25] = 0;
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM576spacedBy0680j_4 = Arrangement.Absolute.INSTANCE.m576spacedBy0680j_4(lazyLayoutMeasureScope.mo371toDpu2uoSUM(i15));
            if (orientation == Orientation.Vertical) {
                horizontalOrVerticalM576spacedBy0680j_4.arrange(density, i19, iArr, iArr2);
            } else {
                horizontalOrVerticalM576spacedBy0680j_4.arrange(density, i19, iArr, LayoutDirection.Ltr, iArr2);
            }
            f fVarB = a0.B(iArr2);
            d dVarF = fVarB;
            if (z10) {
                dVarF = h.f(fVarB);
            }
            int i26 = dVarF.f4030j;
            int i27 = dVarF.k;
            int i28 = dVarF.l;
            if ((i28 > 0 && i26 <= i27) || (i28 < 0 && i27 <= i26)) {
                while (true) {
                    int size5 = iArr2[i26];
                    MeasuredPage measuredPage4 = list.get(calculatePagesOffsets$reverseAware(i26, z10, size4));
                    if (z10) {
                        size5 = (i19 - size5) - measuredPage4.getSize();
                    }
                    measuredPage4.position(size5, i10, i11);
                    arrayList.add(measuredPage4);
                    if (i26 == i27) {
                        break;
                    }
                    i26 += i28;
                }
            }
        }
        return arrayList;
    }

    private static final int calculatePagesOffsets$reverseAware(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    private static final List<MeasuredPage> createPagesAfterList(int i10, int i11, int i12, List<Integer> list, c cVar) {
        int iMin = Math.min(i12 + i10, i11 - 1);
        int i13 = i10 + 1;
        ArrayList arrayList = null;
        if (i13 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVar.invoke(Integer.valueOf(i13)));
                if (i13 == iMin) {
                    break;
                }
                i13++;
            }
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iIntValue = list.get(i14).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i11) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVar.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? p0.f1915j : arrayList;
    }

    private static final List<MeasuredPage> createPagesBeforeList(int i10, int i11, List<Integer> list, c cVar) {
        int iMax = Math.max(0, i10 - i11);
        int i12 = i10 - 1;
        ArrayList arrayList = null;
        if (iMax <= i12) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVar.invoke(Integer.valueOf(i12)));
                if (i12 == iMax) {
                    break;
                }
                i12--;
            }
        }
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            int iIntValue = list.get(i13).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cVar.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? p0.f1915j : arrayList;
    }

    private static final void debugLog(s9.a aVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAndMeasure-SGf7dI0, reason: not valid java name */
    public static final MeasuredPage m936getAndMeasureSGf7dI0(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i10, long j10, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j11, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z10, int i11) {
        return new MeasuredPage(i10, i11, lazyLayoutMeasureScope.mo866measure0kLqBqw(i10, j10), j11, pagerLazyLayoutItemProvider.getKey(i10), orientation, horizontal, vertical, layoutDirection, z10, null);
    }

    /* JADX INFO: renamed from: measurePager-bmk8ZPk, reason: not valid java name */
    public static final PagerMeasureResult m937measurePagerbmk8ZPk(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i10, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i11, int i12, int i13, int i14, int i15, int i16, long j10, Orientation orientation, Alignment.Vertical vertical, Alignment.Horizontal horizontal, boolean z10, long j11, int i17, int i18, List<Integer> list, SnapPosition snapPosition, MutableState<r0> mutableState, c0 c0Var, s9.f fVar) {
        int i19;
        int i20;
        int i21;
        int i22;
        List<MeasuredPage> arrayList;
        List list2;
        List list3;
        int index;
        int i23;
        int i24;
        int i25;
        int i26;
        SnapPosition snapPosition2;
        int i27;
        int i28;
        if (i12 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int i29 = i17 + i14;
        if (i29 < 0) {
            i29 = 0;
        }
        p0 p0Var = p0.f1915j;
        if (i10 <= 0) {
            return new PagerMeasureResult(p0Var, i17, i14, i13, orientation, -i12, i11 + i13, false, i18, null, null, 0.0f, 0, false, snapPosition, (MeasureResult) fVar.invoke(Integer.valueOf(Constraints.m6794getMinWidthimpl(j10)), Integer.valueOf(Constraints.m6793getMinHeightimpl(j10)), PagerMeasureKt$measurePager$4.INSTANCE), false, null, null, c0Var, 393216, null);
        }
        Orientation orientation2 = Orientation.Vertical;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, orientation == orientation2 ? Constraints.m6792getMaxWidthimpl(j10) : i17, 0, orientation != orientation2 ? Constraints.m6791getMaxHeightimpl(j10) : i17, 5, null);
        int i30 = i15;
        int i31 = i16;
        while (i30 > 0 && i31 > 0) {
            i30--;
            i31 -= i29;
        }
        int i32 = i31 * (-1);
        if (i30 >= i10) {
            i30 = i10 - 1;
            i32 = 0;
        }
        q qVar = new q();
        int i33 = -i12;
        int i34 = i33 + (i14 < 0 ? i14 : 0);
        int i35 = i32 + i34;
        int iMax = 0;
        while (i35 < 0 && i30 > 0) {
            int i36 = i30 - 1;
            MeasuredPage measuredPageM936getAndMeasureSGf7dI0 = m936getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i36, jConstraints$default, pagerLazyLayoutItemProvider, j11, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z10, i17);
            qVar.add(0, measuredPageM936getAndMeasureSGf7dI0);
            iMax = Math.max(iMax, measuredPageM936getAndMeasureSGf7dI0.getCrossAxisSize());
            i35 += i29;
            i30 = i36;
            i33 = i33;
        }
        int i37 = i33;
        if (i35 < i34) {
            i35 = i34;
        }
        int i38 = i35 - i34;
        int i39 = i11 + i13;
        int i40 = i39 < 0 ? 0 : i39;
        int i41 = iMax;
        int i42 = -i38;
        int i43 = i30;
        int i44 = 0;
        boolean z11 = false;
        while (i44 < qVar.size()) {
            if (i42 >= i40) {
                qVar.remove(i44);
                z11 = true;
            } else {
                i43++;
                i42 += i29;
                i44++;
            }
        }
        int iMax2 = i41;
        boolean z12 = z11;
        int i45 = i43;
        while (i45 < i10 && (i42 < i40 || i42 <= 0 || qVar.isEmpty())) {
            int i46 = i45;
            int i47 = i40;
            MeasuredPage measuredPageM936getAndMeasureSGf7dI02 = m936getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i46, jConstraints$default, pagerLazyLayoutItemProvider, j11, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z10, i17);
            int i48 = i30;
            int i49 = i10 - 1;
            i42 += i46 == i49 ? i17 : i29;
            if (i42 > i34 || i46 == i49) {
                iMax2 = Math.max(iMax2, measuredPageM936getAndMeasureSGf7dI02.getCrossAxisSize());
                qVar.addLast(measuredPageM936getAndMeasureSGf7dI02);
                i30 = i48;
            } else {
                i38 -= i29;
                i30 = i46 + 1;
                z12 = true;
            }
            i45 = i46 + 1;
            i40 = i47;
        }
        int i50 = i45;
        int i51 = i30;
        if (i42 < i11) {
            int i52 = i11 - i42;
            i38 -= i52;
            i42 += i52;
            i20 = i51;
            while (i38 < i12 && i20 > 0) {
                int i53 = i20 - 1;
                MeasuredPage measuredPageM936getAndMeasureSGf7dI03 = m936getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i53, jConstraints$default, pagerLazyLayoutItemProvider, j11, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z10, i17);
                qVar.add(0, measuredPageM936getAndMeasureSGf7dI03);
                iMax2 = Math.max(iMax2, measuredPageM936getAndMeasureSGf7dI03.getCrossAxisSize());
                i38 += i29;
                i50 = i50;
                i20 = i53;
            }
            i19 = i50;
            if (i38 < 0) {
                i42 += i38;
                i38 = 0;
            }
        } else {
            i19 = i50;
            i20 = i51;
        }
        if (i38 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i54 = -i38;
        MeasuredPage measuredPage = (MeasuredPage) qVar.first();
        if (i12 > 0 || i14 < 0) {
            int size = qVar.size();
            i21 = i42;
            int i55 = 0;
            while (i55 < size && i38 != 0 && i29 <= i38) {
                i22 = iMax2;
                if (i55 == d0.h(qVar)) {
                    break;
                }
                i38 -= i29;
                i55++;
                measuredPage = (MeasuredPage) qVar.get(i55);
                iMax2 = i22;
            }
        } else {
            i21 = i42;
        }
        i22 = iMax2;
        int i56 = i38;
        MeasuredPage measuredPage2 = measuredPage;
        List<MeasuredPage> listCreatePagesBeforeList = createPagesBeforeList(i20, i18, list, new PagerMeasureKt$measurePager$extraPagesBefore$1(lazyLayoutMeasureScope, jConstraints$default, pagerLazyLayoutItemProvider, j11, orientation, horizontal, vertical, z10, i17));
        int size2 = listCreatePagesBeforeList.size();
        int iMax3 = i22;
        int i57 = 0;
        while (i57 < size2) {
            iMax3 = Math.max(iMax3, listCreatePagesBeforeList.get(i57).getCrossAxisSize());
            i57++;
            listCreatePagesBeforeList = listCreatePagesBeforeList;
        }
        List<MeasuredPage> list4 = listCreatePagesBeforeList;
        List<MeasuredPage> listCreatePagesAfterList = createPagesAfterList(((MeasuredPage) qVar.last()).getIndex(), i10, i18, list, new PagerMeasureKt$measurePager$extraPagesAfter$1(lazyLayoutMeasureScope, jConstraints$default, pagerLazyLayoutItemProvider, j11, orientation, horizontal, vertical, z10, i17));
        int size3 = listCreatePagesAfterList.size();
        int i58 = 0;
        while (i58 < size3) {
            iMax3 = Math.max(iMax3, listCreatePagesAfterList.get(i58).getCrossAxisSize());
            i58++;
            listCreatePagesAfterList = listCreatePagesAfterList;
        }
        List<MeasuredPage> list5 = listCreatePagesAfterList;
        boolean z13 = s.b(measuredPage2, qVar.first()) && list4.isEmpty() && list5.isEmpty();
        Orientation orientation3 = Orientation.Vertical;
        int iM6809constrainWidthK40F9xA = ConstraintsKt.m6809constrainWidthK40F9xA(j10, orientation == orientation3 ? iMax3 : i21);
        if (orientation == orientation3) {
            iMax3 = i21;
        }
        int iM6808constrainHeightK40F9xA = ConstraintsKt.m6808constrainHeightK40F9xA(j10, iMax3);
        int i59 = i21;
        List<MeasuredPage> listCalculatePagesOffsets = calculatePagesOffsets(lazyLayoutMeasureScope, qVar, list4, list5, iM6809constrainWidthK40F9xA, iM6808constrainHeightK40F9xA, i59, i11, i54, orientation, z10, lazyLayoutMeasureScope, i14, i17);
        q qVar2 = qVar;
        if (z13) {
            arrayList = listCalculatePagesOffsets;
        } else {
            arrayList = new ArrayList<>(listCalculatePagesOffsets.size());
            int size4 = listCalculatePagesOffsets.size();
            int i60 = 0;
            while (i60 < size4) {
                MeasuredPage measuredPage3 = measuredPage2;
                MeasuredPage measuredPage4 = listCalculatePagesOffsets.get(i60);
                MeasuredPage measuredPage5 = measuredPage4;
                q qVar3 = qVar2;
                if (measuredPage5.getIndex() >= ((MeasuredPage) qVar2.first()).getIndex() && measuredPage5.getIndex() <= ((MeasuredPage) qVar3.last()).getIndex()) {
                    arrayList.add(measuredPage4);
                }
                i60++;
                qVar2 = qVar3;
                measuredPage2 = measuredPage3;
            }
        }
        MeasuredPage measuredPage6 = measuredPage2;
        q qVar4 = qVar2;
        if (list4.isEmpty()) {
            list2 = p0Var;
        } else {
            ArrayList arrayList2 = new ArrayList(listCalculatePagesOffsets.size());
            int size5 = listCalculatePagesOffsets.size();
            for (int i61 = 0; i61 < size5; i61++) {
                MeasuredPage measuredPage7 = listCalculatePagesOffsets.get(i61);
                if (measuredPage7.getIndex() < ((MeasuredPage) qVar4.first()).getIndex()) {
                    arrayList2.add(measuredPage7);
                }
            }
            list2 = arrayList2;
        }
        if (list5.isEmpty()) {
            list3 = p0Var;
        } else {
            ArrayList arrayList3 = new ArrayList(listCalculatePagesOffsets.size());
            int size6 = listCalculatePagesOffsets.size();
            for (int i62 = 0; i62 < size6; i62++) {
                MeasuredPage measuredPage8 = listCalculatePagesOffsets.get(i62);
                if (measuredPage8.getIndex() > ((MeasuredPage) qVar4.last()).getIndex()) {
                    arrayList3.add(measuredPage8);
                }
            }
            list3 = arrayList3;
        }
        int i63 = orientation == Orientation.Vertical ? iM6808constrainHeightK40F9xA : iM6809constrainWidthK40F9xA;
        int i64 = i19;
        int i65 = i29;
        MeasuredPage measuredPageCalculateNewCurrentPage = calculateNewCurrentPage(i63, arrayList, i12, i13, i65, snapPosition, i10);
        List<MeasuredPage> list6 = arrayList;
        if (measuredPageCalculateNewCurrentPage != null) {
            index = measuredPageCalculateNewCurrentPage.getIndex();
            i23 = i10;
            i24 = i11;
            i25 = i12;
            i26 = i17;
            i27 = i65;
            i28 = i13;
            snapPosition2 = snapPosition;
        } else {
            index = 0;
            i23 = i10;
            i24 = i11;
            i25 = i12;
            i26 = i17;
            snapPosition2 = snapPosition;
            i27 = i65;
            i28 = i13;
        }
        return new PagerMeasureResult(list6, i17, i14, i13, orientation, i37, i39, z10, i18, measuredPage6, measuredPageCalculateNewCurrentPage, i27 == 0 ? 0.0f : h.b((snapPosition2.position(i24, i26, i25, i28, index, i23) - (measuredPageCalculateNewCurrentPage != null ? measuredPageCalculateNewCurrentPage.getOffset() : 0)) / i27, -0.5f, 0.5f), i56, i64 < i23 || i59 > i24, snapPosition, (MeasureResult) fVar.invoke(Integer.valueOf(iM6809constrainWidthK40F9xA), Integer.valueOf(iM6808constrainHeightK40F9xA), new PagerMeasureKt$measurePager$14(listCalculatePagesOffsets, mutableState)), z12, list2, list3, c0Var);
    }
}
