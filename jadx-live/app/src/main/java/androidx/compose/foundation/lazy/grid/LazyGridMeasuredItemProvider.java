package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class LazyGridMeasuredItemProvider implements LazyLayoutMeasuredItemProvider<LazyGridMeasuredItem> {
    public static final int $stable = 0;
    private final int defaultMainAxisSpacing;
    private final LazyGridItemProvider itemProvider;
    private final LazyLayoutMeasureScope measureScope;

    @ExperimentalFoundationApi
    public LazyGridMeasuredItemProvider(LazyGridItemProvider lazyGridItemProvider, LazyLayoutMeasureScope lazyLayoutMeasureScope, int i10) {
        this.itemProvider = lazyGridItemProvider;
        this.measureScope = lazyLayoutMeasureScope;
        this.defaultMainAxisSpacing = i10;
    }

    /* JADX INFO: renamed from: createItem-O3s9Psw */
    public abstract LazyGridMeasuredItem mo832createItemO3s9Psw(int i10, Object obj, Object obj2, int i11, int i12, List<? extends Placeable> list, long j10, int i13, int i14);

    /* JADX INFO: renamed from: getAndMeasure-m8Kt_7k, reason: not valid java name */
    public final LazyGridMeasuredItem m837getAndMeasurem8Kt_7k(int i10, long j10, int i11, int i12, int i13) {
        int iM6793getMinHeightimpl;
        Object key = this.itemProvider.getKey(i10);
        Object contentType = this.itemProvider.getContentType(i10);
        List<Placeable> listMo866measure0kLqBqw = this.measureScope.mo866measure0kLqBqw(i10, j10);
        if (Constraints.m6790getHasFixedWidthimpl(j10)) {
            iM6793getMinHeightimpl = Constraints.m6794getMinWidthimpl(j10);
        } else {
            if (!Constraints.m6789getHasFixedHeightimpl(j10)) {
                throw new IllegalArgumentException("does not have fixed height");
            }
            iM6793getMinHeightimpl = Constraints.m6793getMinHeightimpl(j10);
        }
        return mo832createItemO3s9Psw(i10, key, contentType, iM6793getMinHeightimpl, i13, listMo866measure0kLqBqw, j10, i11, i12);
    }

    public final LazyLayoutKeyIndexMap getKeyIndexMap() {
        return this.itemProvider.getKeyIndexMap();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public LazyGridMeasuredItem mo807getAndMeasurehBUhpc(int i10, int i11, int i12, long j10) {
        return m837getAndMeasurem8Kt_7k(i10, j10, i11, i12, this.defaultMainAxisSpacing);
    }
}
