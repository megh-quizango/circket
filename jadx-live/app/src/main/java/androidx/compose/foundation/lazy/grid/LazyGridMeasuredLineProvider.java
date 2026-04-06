package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Constraints;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class LazyGridMeasuredLineProvider {
    public static final int $stable = 8;
    private final int gridItemsCount;
    private final boolean isVertical;
    private final LazyGridMeasuredItemProvider measuredItemProvider;
    private final LazyGridSlots slots;
    private final int spaceBetweenLines;
    private final LazyGridSpanLayoutProvider spanLayoutProvider;

    public LazyGridMeasuredLineProvider(boolean z10, LazyGridSlots lazyGridSlots, int i10, int i11, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider) {
        this.isVertical = z10;
        this.slots = lazyGridSlots;
        this.gridItemsCount = i10;
        this.spaceBetweenLines = i11;
        this.measuredItemProvider = lazyGridMeasuredItemProvider;
        this.spanLayoutProvider = lazyGridSpanLayoutProvider;
    }

    /* JADX INFO: renamed from: childConstraints-JhjzzOo$foundation_release, reason: not valid java name */
    public final long m838childConstraintsJhjzzOo$foundation_release(int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = this.slots.getSizes()[i10];
        } else {
            int i13 = (i11 + i10) - 1;
            i12 = (this.slots.getPositions()[i13] + this.slots.getSizes()[i13]) - this.slots.getPositions()[i10];
        }
        if (i12 < 0) {
            i12 = 0;
        }
        return this.isVertical ? Constraints.Companion.m6804fixedWidthOenEA2s(i12) : Constraints.Companion.m6803fixedHeightOenEA2s(i12);
    }

    public abstract LazyGridMeasuredLine createLine(int i10, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, List<GridItemSpan> list, int i11);

    public final LazyGridMeasuredLine getAndMeasure(int i10) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = this.spanLayoutProvider.getLineConfiguration(i10);
        int size = lineConfiguration.getSpans().size();
        int i11 = (size == 0 || lineConfiguration.getFirstItemIndex() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int iM816getCurrentLineSpanimpl = GridItemSpan.m816getCurrentLineSpanimpl(lineConfiguration.getSpans().get(i13).m819unboximpl());
            LazyGridMeasuredItem lazyGridMeasuredItemM837getAndMeasurem8Kt_7k = this.measuredItemProvider.m837getAndMeasurem8Kt_7k(lineConfiguration.getFirstItemIndex() + i13, m838childConstraintsJhjzzOo$foundation_release(i12, iM816getCurrentLineSpanimpl), i12, iM816getCurrentLineSpanimpl, i11);
            i12 += iM816getCurrentLineSpanimpl;
            lazyGridMeasuredItemArr[i13] = lazyGridMeasuredItemM837getAndMeasurem8Kt_7k;
        }
        return createLine(i10, lazyGridMeasuredItemArr, lineConfiguration.getSpans(), i11);
    }

    public final LazyLayoutKeyIndexMap getKeyIndexMap() {
        return this.measuredItemProvider.getKeyIndexMap();
    }

    public final int spanOf(int i10) {
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider = this.spanLayoutProvider;
        return lazyGridSpanLayoutProvider.spanOf(i10, lazyGridSpanLayoutProvider.getSlotsPerLine());
    }
}
