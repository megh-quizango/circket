package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffsetKt;
import ea.c0;
import kotlin.jvm.internal.t;
import s9.a;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1 extends t implements e {
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ GraphicsContext $graphicsContext;
    final /* synthetic */ a $itemProviderLambda;
    final /* synthetic */ float $mainAxisSpacing;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ LazyGridStaggeredGridSlotsProvider $slots;
    final /* synthetic */ LazyStaggeredGridState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1(LazyStaggeredGridState lazyStaggeredGridState, Orientation orientation, LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider, a aVar, PaddingValues paddingValues, boolean z10, float f, c0 c0Var, GraphicsContext graphicsContext) {
        super(2);
        this.$state = lazyStaggeredGridState;
        this.$orientation = orientation;
        this.$slots = lazyGridStaggeredGridSlotsProvider;
        this.$itemProviderLambda = aVar;
        this.$contentPadding = paddingValues;
        this.$reverseLayout = z10;
        this.$mainAxisSpacing = f;
        this.$coroutineScope = c0Var;
        this.$graphicsContext = graphicsContext;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m908invoke0kLqBqw((LazyLayoutMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final LazyStaggeredGridMeasureResult m908invoke0kLqBqw(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j10) {
        ObservableScopeInvalidator.m869attachToScopeimpl(this.$state.m913getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        CheckScrollableContainerConstraintsKt.m262checkScrollableContainerConstraintsK40F9xA(j10, this.$orientation);
        LazyStaggeredGridSlots lazyStaggeredGridSlotsMo889invoke0kLqBqw = this.$slots.mo889invoke0kLqBqw(lazyLayoutMeasureScope, j10);
        boolean z10 = this.$orientation == Orientation.Vertical;
        LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider = (LazyStaggeredGridItemProvider) this.$itemProviderLambda.invoke();
        int iMo368roundToPx0680j_4 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.beforePadding(this.$contentPadding, this.$orientation, this.$reverseLayout, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_42 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.afterPadding(this.$contentPadding, this.$orientation, this.$reverseLayout, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_43 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(LazyStaggeredGridMeasurePolicyKt.startPadding(this.$contentPadding, this.$orientation, lazyLayoutMeasureScope.getLayoutDirection()));
        int iM6791getMaxHeightimpl = ((z10 ? Constraints.m6791getMaxHeightimpl(j10) : Constraints.m6792getMaxWidthimpl(j10)) - iMo368roundToPx0680j_4) - iMo368roundToPx0680j_42;
        long jIntOffset = z10 ? IntOffsetKt.IntOffset(iMo368roundToPx0680j_43, iMo368roundToPx0680j_4) : IntOffsetKt.IntOffset(iMo368roundToPx0680j_4, iMo368roundToPx0680j_43);
        PaddingValues paddingValues = this.$contentPadding;
        int iMo368roundToPx0680j_44 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()) + PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection())));
        PaddingValues paddingValues2 = this.$contentPadding;
        boolean z11 = z10;
        LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResultM906measureStaggeredGridXtK8cYQ = LazyStaggeredGridMeasureKt.m906measureStaggeredGridXtK8cYQ(lazyLayoutMeasureScope, this.$state, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyStaggeredGridItemProvider, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release()), lazyStaggeredGridItemProvider, lazyStaggeredGridSlotsMo889invoke0kLqBqw, Constraints.m6782copyZbe2FdA$default(j10, ConstraintsKt.m6809constrainWidthK40F9xA(j10, iMo368roundToPx0680j_44), 0, ConstraintsKt.m6808constrainHeightK40F9xA(j10, lazyLayoutMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(paddingValues2.mo643calculateBottomPaddingD9Ej5fM() + paddingValues2.mo646calculateTopPaddingD9Ej5fM()))), 0, 10, null), z11, this.$reverseLayout, jIntOffset, iM6791getMaxHeightimpl, lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$mainAxisSpacing), iMo368roundToPx0680j_4, iMo368roundToPx0680j_42, this.$coroutineScope, this.$graphicsContext);
        LazyStaggeredGridState.applyMeasureResult$foundation_release$default(this.$state, lazyStaggeredGridMeasureResultM906measureStaggeredGridXtK8cYQ, false, 2, null);
        return lazyStaggeredGridMeasureResultM906measureStaggeredGridXtK8cYQ;
    }
}
