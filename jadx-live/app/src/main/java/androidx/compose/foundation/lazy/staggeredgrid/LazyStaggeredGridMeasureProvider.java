package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class LazyStaggeredGridMeasureProvider implements LazyLayoutMeasuredItemProvider<LazyStaggeredGridMeasuredItem> {
    public static final int $stable = 8;
    private final boolean isVertical;
    private final LazyStaggeredGridItemProvider itemProvider;
    private final LazyLayoutMeasureScope measureScope;
    private final LazyStaggeredGridSlots resolvedSlots;

    public LazyStaggeredGridMeasureProvider(boolean z10, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridSlots lazyStaggeredGridSlots) {
        this.isVertical = z10;
        this.itemProvider = lazyStaggeredGridItemProvider;
        this.measureScope = lazyLayoutMeasureScope;
        this.resolvedSlots = lazyStaggeredGridSlots;
    }

    /* JADX INFO: renamed from: childConstraints-JhjzzOo, reason: not valid java name */
    private final long m909childConstraintsJhjzzOo(int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = this.resolvedSlots.getSizes()[i10];
        } else {
            int i13 = this.resolvedSlots.getPositions()[i10];
            int i14 = (i10 + i11) - 1;
            i12 = (this.resolvedSlots.getPositions()[i14] + this.resolvedSlots.getSizes()[i14]) - i13;
        }
        return this.isVertical ? Constraints.Companion.m6804fixedWidthOenEA2s(i12) : Constraints.Companion.m6803fixedHeightOenEA2s(i12);
    }

    /* JADX INFO: renamed from: createItem-pitSLOA */
    public abstract LazyStaggeredGridMeasuredItem mo903createItempitSLOA(int i10, int i11, int i12, Object obj, Object obj2, List<? extends Placeable> list, long j10);

    /* JADX INFO: renamed from: getAndMeasure-jy6DScQ, reason: not valid java name */
    public final LazyStaggeredGridMeasuredItem m910getAndMeasurejy6DScQ(int i10, long j10) {
        Object key = this.itemProvider.getKey(i10);
        Object contentType = this.itemProvider.getContentType(i10);
        int length = this.resolvedSlots.getSizes().length;
        int i11 = (int) (j10 >> 32);
        int i12 = length - 1;
        int i13 = i11 > i12 ? i12 : i11;
        int i14 = ((int) (j10 & 4294967295L)) - i11;
        int i15 = length - i13;
        int i16 = i14 > i15 ? i15 : i14;
        long jM909childConstraintsJhjzzOo = m909childConstraintsJhjzzOo(i13, i16);
        return mo903createItempitSLOA(i10, i13, i16, key, contentType, this.measureScope.mo866measure0kLqBqw(i10, jM909childConstraintsJhjzzOo), jM909childConstraintsJhjzzOo);
    }

    public final LazyLayoutKeyIndexMap getKeyIndexMap() {
        return this.itemProvider.getKeyIndexMap();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public LazyStaggeredGridMeasuredItem mo807getAndMeasurehBUhpc(int i10, int i11, int i12, long j10) {
        return mo903createItempitSLOA(i10, i11, i12, this.itemProvider.getKey(i10), this.itemProvider.getContentType(i10), this.measureScope.mo866measure0kLqBqw(i10, j10), j10);
    }
}
