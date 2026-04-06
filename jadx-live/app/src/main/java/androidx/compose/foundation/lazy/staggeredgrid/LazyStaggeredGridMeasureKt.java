package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.graphics.GraphicsContext;
import e9.p0;
import e9.q;
import ea.c0;
import java.util.ArrayList;
import java.util.List;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    @ExperimentalFoundationApi
    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, c cVar, c cVar2, boolean z10) {
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        ArrayList arrayList = null;
        if (z10) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (((Boolean) cVar2.invoke(Integer.valueOf(iIntValue))).booleanValue()) {
                        long jM901getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m901getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m910getAndMeasurejy6DScQ(iIntValue, jM901getSpanRangelOCCd4c);
                        cVar.invoke(lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ);
                        arrayList.add(lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ);
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int iIntValue2 = pinnedItems.get(i11).intValue();
                if (((Boolean) cVar2.invoke(Integer.valueOf(iIntValue2))).booleanValue()) {
                    long jM901getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m901getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m910getAndMeasurejy6DScQ(iIntValue2, jM901getSpanRangelOCCd4c2);
                    cVar.invoke(lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ2);
                    arrayList.add(lazyStaggeredGridMeasuredItemM910getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? p0.f1915j : arrayList;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, q[] qVarArr, int[] iArr, int i10) {
        int size = 0;
        for (q qVar : qVarArr) {
            size += qVar.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (q qVar2 : qVarArr) {
                if (!qVar2.isEmpty()) {
                    int length = qVarArr.length;
                    int i11 = -1;
                    int i12 = Integer.MAX_VALUE;
                    for (int i13 = 0; i13 < length; i13++) {
                        q qVar3 = qVarArr[i13];
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) (qVar3.isEmpty() ? null : qVar3.k[qVar3.f1916j]);
                        int index = lazyStaggeredGridMeasuredItem != null ? lazyStaggeredGridMeasuredItem.getIndex() : Integer.MAX_VALUE;
                        if (i12 > index) {
                            i11 = i13;
                            i12 = index;
                        }
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) qVarArr[i11].removeFirst();
                    if (lazyStaggeredGridMeasuredItem2.getLane() == i11) {
                        long jM916constructorimpl = SpanRange.m916constructorimpl(lazyStaggeredGridMeasuredItem2.getLane(), lazyStaggeredGridMeasuredItem2.getSpan());
                        int iM905maxInRangejy6DScQ = m905maxInRangejy6DScQ(iArr, jM916constructorimpl);
                        lazyStaggeredGridMeasuredItem2.position(iM905maxInRangejy6DScQ, lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i11], i10);
                        arrayList.add(lazyStaggeredGridMeasuredItem2);
                        int i14 = (int) (jM916constructorimpl & 4294967295L);
                        for (int i15 = (int) (jM916constructorimpl >> 32); i15 < i14; i15++) {
                            iArr[i15] = lazyStaggeredGridMeasuredItem2.getMainAxisSizeWithSpacings() + iM905maxInRangejy6DScQ;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final void debugLog(a aVar) {
    }

    private static final String debugRender(q[] qVarArr) {
        return "";
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i10) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            while (true) {
                if (iArr[length] < i10 && lazyStaggeredGridMeasureContext.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !lazyStaggeredGridMeasureContext.isFullSpan(lazyStaggeredGridMeasureContext.getItemProvider(), iArr[length])) {
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[length], length);
            }
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean z10, c cVar) {
        if (!z10) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                cVar.invoke(list.get(i10));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            cVar.invoke(list.get(size2));
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }

    public static /* synthetic */ void fastForEach$default(List list, boolean z10, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if (!z10) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                cVar.invoke(list.get(i11));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i12 = size2 - 1;
            cVar.invoke(list.get(size2));
            if (i12 < 0) {
                return;
            } else {
                size2 = i12;
            }
        }
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i10, int i11) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().findPreviousItemIndex(i10, i11);
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m904forEachnIS5qE8(long j10, c cVar) {
        int i10 = (int) (j10 & 4294967295L);
        for (int i11 = (int) (j10 >> 32); i11 < i10; i11++) {
            cVar.invoke(Integer.valueOf(i11));
        }
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i10 = -1;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i11 < i13) {
                i10 = i12;
                i11 = i13;
            }
        }
        return i10;
    }

    private static final <T> int indexOfMinBy(T[] tArr, c cVar) {
        int length = tArr.length;
        int i10 = -1;
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < length; i12++) {
            int iIntValue = ((Number) cVar.invoke(tArr[i12])).intValue();
            if (i11 > iIntValue) {
                i10 = i12;
                i11 = iIntValue;
            }
        }
        return i10;
    }

    public static final int indexOfMinValue(int[] iArr, int i10) {
        int length = iArr.length;
        int i11 = -1;
        int i12 = Integer.MAX_VALUE;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = i10 + 1;
            int i15 = iArr[i13];
            if (i14 <= i15 && i15 < i12) {
                i11 = i13;
                i12 = i15;
            }
        }
        return i11;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i10);
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m905maxInRangejy6DScQ(int[] iArr, long j10) {
        int i10 = (int) (j10 & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i11 = (int) (j10 >> 32); i11 < i10; i11++) {
            iMax = Math.max(iMax, iArr[i11]);
        }
        return iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x031b, code lost:
    
        r3 = indexOfMinValue$default(r9, 0, 1, null);
        r4 = indexOfMaxValue(r30);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0326, code lost:
    
        if (r3 == r4) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x032c, code lost:
    
        if (r9[r3] != r9[r4]) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x032e, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0330, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0331, code lost:
    
        r4 = r30[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0334, code lost:
    
        if (r4 != (-1)) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0336, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0337, code lost:
    
        r12 = r46;
        r4 = findPreviousItemIndex(r12, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x033d, code lost:
    
        if (r4 >= 0) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x033f, code lost:
    
        r10 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0341, code lost:
    
        if (r0 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0347, code lost:
    
        if (measure$lambda$38$misalignedStart(r10, r12, r9, r3) == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x034a, code lost:
    
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x034d, code lost:
    
        if (r50 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x034f, code lost:
    
        r12.getLaneInfo().reset();
        r0 = r10.length;
        r1 = new int[r0];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x035a, code lost:
    
        if (r2 >= r0) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x035c, code lost:
    
        r1[r2] = -1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0363, code lost:
    
        r0 = r9.length;
        r2 = new int[r0];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0367, code lost:
    
        if (r4 >= r0) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0369, code lost:
    
        r2[r4] = r9[r3];
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0377, code lost:
    
        return measure(r12, r29, r1, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0378, code lost:
    
        r48 = r1;
        r30 = r2;
        r29 = r6;
        r26 = r15;
        r15 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0383, code lost:
    
        r7 = r29;
        r10 = r30;
        r24 = r0;
        r48 = r1;
        r0 = r12.m901getSpanRangelOCCd4c(r12.getItemProvider(), r4, r3);
        r3 = r12.getLaneInfo();
        r26 = r15;
        r14 = (int) (r0 & 4294967295L);
        r15 = r5;
        r29 = r6;
        r5 = (int) (r0 >> 32);
        r6 = r14 - r5;
        r30 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03a7, code lost:
    
        if (r6 == 1) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03a9, code lost:
    
        r2 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03ab, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03ac, code lost:
    
        r3.setLane(r4, r2);
        r2 = r12.getMeasuredItemProvider().m910getAndMeasurejy6DScQ(r4, r0);
        r0 = m905maxInRangejy6DScQ(r9, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03bc, code lost:
    
        if (r6 == 1) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03be, code lost:
    
        r3 = r12.getLaneInfo().getGaps(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03c7, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x03c8, code lost:
    
        if (r5 >= r14) goto L477;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03cc, code lost:
    
        if (r9[r5] == r0) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03ce, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x03d0, code lost:
    
        r26[r5].addFirst(r2);
        r10[r5] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x03d7, code lost:
    
        if (r3 != null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x03d9, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03db, code lost:
    
        r1 = r3[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03dd, code lost:
    
        r9[r5] = (r2.getMainAxisSizeWithSpacings() + r0) + r1;
        r5 = r5 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0789  */
    @androidx.compose.foundation.ExperimentalFoundationApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult measure(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r46, int r47, int[] r48, int[] r49, boolean r50) {
        /*
            Method dump skipped, instruction units count: 2398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt.measure(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext, int, int[], int[], boolean):androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult");
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (iArr2[i10] < Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i11 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i10) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i11], i11) == -1 && iArr2[i11] != iArr2[i10]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i12 = 0; i12 < length2; i12++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i12], i12) != -1 && iArr2[i12] >= iArr2[i10]) {
                return true;
            }
        }
        int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    @ExperimentalFoundationApi
    /* JADX INFO: renamed from: measureStaggeredGrid-XtK8cYQ, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m906measureStaggeredGridXtK8cYQ(LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j10, boolean z10, boolean z11, long j11, int i10, int i11, int i12, int i13, c0 c0Var, GraphicsContext graphicsContext) {
        int iM905maxInRangejy6DScQ;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j10, z10, lazyLayoutMeasureScope, i10, j11, i12, i13, z11, i11, c0Var, graphicsContext, null);
        int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyStaggeredGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition$foundation_release().getIndices());
        int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition$foundation_release().getScrollOffsets();
        if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            lazyStaggeredGridMeasureContext.getLaneInfo().reset();
            int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr = new int[laneCount];
            int i14 = 0;
            while (i14 < laneCount) {
                if (i14 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length || (iM905maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release[i14]) == -1) {
                    iM905maxInRangejy6DScQ = i14 == 0 ? 0 : m905maxInRangejy6DScQ(iArr, SpanRange.m916constructorimpl(0, i14)) + 1;
                }
                iArr[i14] = iM905maxInRangejy6DScQ;
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[i14], i14);
                i14++;
            }
            iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = iArr;
        }
        if (scrollOffsets.length != lazyStaggeredGridMeasureContext.getLaneCount()) {
            int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i15 = 0;
            while (i15 < laneCount2) {
                iArr2[i15] = i15 < scrollOffsets.length ? scrollOffsets[i15] : i15 == 0 ? 0 : iArr2[i15 - 1];
                i15++;
            }
            scrollOffsets = iArr2;
        }
        return measure(lazyStaggeredGridMeasureContext, Math.round(lazyStaggeredGridState.getScrollToBeConsumed$foundation_release()), iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, scrollOffsets, true);
    }

    private static final void offsetBy(int[] iArr, int i10) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = iArr[i11] + i10;
        }
    }

    private static final int[] transform(int[] iArr, c cVar) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = ((Number) cVar.invoke(Integer.valueOf(iArr[i10]))).intValue();
        }
        return iArr;
    }

    @ExperimentalFoundationApi
    private static final <T> T withDebugLogging(LazyLayoutMeasureScope lazyLayoutMeasureScope, c cVar) {
        return (T) cVar.invoke(lazyLayoutMeasureScope);
    }
}
