package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListMeasureKt$measureLazyList$8 extends t implements c {
    final /* synthetic */ LazyListMeasuredItem $headerItem;
    final /* synthetic */ boolean $isLookingAhead;
    final /* synthetic */ MutableState<r0> $placementScopeInvalidator;
    final /* synthetic */ List<LazyListMeasuredItem> $positionedItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListMeasureKt$measureLazyList$8(List<LazyListMeasuredItem> list, LazyListMeasuredItem lazyListMeasuredItem, boolean z10, MutableState<r0> mutableState) {
        super(1);
        this.$positionedItems = list;
        this.$headerItem = lazyListMeasuredItem;
        this.$isLookingAhead = z10;
        this.$placementScopeInvalidator = mutableState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        List<LazyListMeasuredItem> list = this.$positionedItems;
        LazyListMeasuredItem lazyListMeasuredItem = this.$headerItem;
        boolean z10 = this.$isLookingAhead;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            LazyListMeasuredItem lazyListMeasuredItem2 = list.get(i10);
            if (lazyListMeasuredItem2 != lazyListMeasuredItem) {
                lazyListMeasuredItem2.place(placementScope, z10);
            }
        }
        LazyListMeasuredItem lazyListMeasuredItem3 = this.$headerItem;
        if (lazyListMeasuredItem3 != null) {
            lazyListMeasuredItem3.place(placementScope, this.$isLookingAhead);
        }
        ObservableScopeInvalidator.m869attachToScopeimpl(this.$placementScopeInvalidator);
    }
}
