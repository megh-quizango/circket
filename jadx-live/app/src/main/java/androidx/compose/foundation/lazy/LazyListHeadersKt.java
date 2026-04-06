package androidx.compose.foundation.lazy;

import e9.d0;
import e9.m0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListHeadersKt {
    public static final LazyListMeasuredItem findOrComposeLazyListHeader(List<LazyListMeasuredItem> list, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, List<Integer> list2, int i10, int i11, int i12) {
        int index = ((LazyListMeasuredItem) m0.B(list)).getIndex();
        int size = list2.size();
        int iIntValue = -1;
        int iIntValue2 = -1;
        int i13 = 0;
        while (i13 < size && list2.get(i13).intValue() <= index) {
            iIntValue2 = list2.get(i13).intValue();
            i13++;
            iIntValue = ((i13 < 0 || i13 > d0.h(list2)) ? -1 : list2.get(i13)).intValue();
        }
        int size2 = list.size();
        int offset = Integer.MIN_VALUE;
        int offset2 = Integer.MIN_VALUE;
        int i14 = -1;
        for (int i15 = 0; i15 < size2; i15++) {
            LazyListMeasuredItem lazyListMeasuredItem = list.get(i15);
            if (lazyListMeasuredItem.getIndex() == iIntValue2) {
                offset = lazyListMeasuredItem.getOffset();
                i14 = i15;
            } else if (lazyListMeasuredItem.getIndex() == iIntValue) {
                offset2 = lazyListMeasuredItem.getOffset();
            }
        }
        if (iIntValue2 == -1) {
            return null;
        }
        LazyListMeasuredItem lazyListMeasuredItemM806getAndMeasure0kLqBqw$default = LazyListMeasuredItemProvider.m806getAndMeasure0kLqBqw$default(lazyListMeasuredItemProvider, iIntValue2, 0L, 2, null);
        lazyListMeasuredItemM806getAndMeasure0kLqBqw$default.setNonScrollableItem(true);
        int iMax = offset != Integer.MIN_VALUE ? Math.max(-i10, offset) : -i10;
        if (offset2 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, offset2 - lazyListMeasuredItemM806getAndMeasure0kLqBqw$default.getSize());
        }
        lazyListMeasuredItemM806getAndMeasure0kLqBqw$default.position(iMax, i11, i12);
        if (i14 != -1) {
            list.set(i14, lazyListMeasuredItemM806getAndMeasure0kLqBqw$default);
            return lazyListMeasuredItemM806getAndMeasure0kLqBqw$default;
        }
        list.add(0, lazyListMeasuredItemM806getAndMeasure0kLqBqw$default);
        return lazyListMeasuredItemM806getAndMeasure0kLqBqw$default;
    }
}
