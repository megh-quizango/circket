package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffsetKt;
import ea.c0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridKt$rememberLazyGridMeasurePolicy$1$1 extends t implements e {
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ GraphicsContext $graphicsContext;
    final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ a $itemProviderLambda;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ LazyGridSlotsProvider $slots;
    final /* synthetic */ LazyGridState $state;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridKt$rememberLazyGridMeasurePolicy$1$1(LazyGridState lazyGridState, boolean z10, PaddingValues paddingValues, boolean z11, a aVar, LazyGridSlotsProvider lazyGridSlotsProvider, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, c0 c0Var, GraphicsContext graphicsContext) {
        super(2);
        this.$state = lazyGridState;
        this.$isVertical = z10;
        this.$contentPadding = paddingValues;
        this.$reverseLayout = z11;
        this.$itemProviderLambda = aVar;
        this.$slots = lazyGridSlotsProvider;
        this.$verticalArrangement = vertical;
        this.$horizontalArrangement = horizontal;
        this.$coroutineScope = c0Var;
        this.$graphicsContext = graphicsContext;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m831invoke0kLqBqw((LazyLayoutMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX WARN: Type inference failed for: r18v1, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider] */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider] */
    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final LazyGridMeasureResult m831invoke0kLqBqw(final LazyLayoutMeasureScope lazyLayoutMeasureScope, long j10) {
        float fMo579getSpacingD9Ej5fM;
        long jIntOffset;
        int lineIndexOfItem;
        boolean z10;
        ObservableScopeInvalidator.m869attachToScopeimpl(this.$state.m839getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        CheckScrollableContainerConstraintsKt.m262checkScrollableContainerConstraintsK40F9xA(j10, this.$isVertical ? Orientation.Vertical : Orientation.Horizontal);
        int iMo368roundToPx0680j_4 = this.$isVertical ? lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo644calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo368roundToPx0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_42 = this.$isVertical ? lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo645calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo368roundToPx0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_43 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo646calculateTopPaddingD9Ej5fM());
        int iMo368roundToPx0680j_44 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo643calculateBottomPaddingD9Ej5fM());
        int i10 = iMo368roundToPx0680j_43 + iMo368roundToPx0680j_44;
        int i11 = iMo368roundToPx0680j_4 + iMo368roundToPx0680j_42;
        boolean z11 = this.$isVertical;
        int i12 = z11 ? i10 : i11;
        final int i13 = (!z11 || this.$reverseLayout) ? (z11 && this.$reverseLayout) ? iMo368roundToPx0680j_44 : (z11 || this.$reverseLayout) ? iMo368roundToPx0680j_42 : iMo368roundToPx0680j_4 : iMo368roundToPx0680j_43;
        final int i14 = i12 - i13;
        long jM6811offsetNN6EwU = ConstraintsKt.m6811offsetNN6EwU(j10, -i11, -i10);
        final LazyGridItemProvider lazyGridItemProvider = (LazyGridItemProvider) this.$itemProviderLambda.invoke();
        final LazyGridSpanLayoutProvider spanLayoutProvider = lazyGridItemProvider.getSpanLayoutProvider();
        final LazyGridSlots lazyGridSlotsMo820invoke0kLqBqw = this.$slots.mo820invoke0kLqBqw(lazyLayoutMeasureScope, j10);
        int length = lazyGridSlotsMo820invoke0kLqBqw.getSizes().length;
        spanLayoutProvider.setSlotsPerLine(length);
        if (this.$isVertical) {
            Arrangement.Vertical vertical = this.$verticalArrangement;
            if (vertical == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
            }
            fMo579getSpacingD9Ej5fM = vertical.mo579getSpacingD9Ej5fM();
        } else {
            Arrangement.Horizontal horizontal = this.$horizontalArrangement;
            if (horizontal == null) {
                throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
            }
            fMo579getSpacingD9Ej5fM = horizontal.mo579getSpacingD9Ej5fM();
        }
        final int iMo368roundToPx0680j_45 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(fMo579getSpacingD9Ej5fM);
        final int itemCount = lazyGridItemProvider.getItemCount();
        int iM6791getMaxHeightimpl = this.$isVertical ? Constraints.m6791getMaxHeightimpl(j10) - i10 : Constraints.m6792getMaxWidthimpl(j10) - i11;
        if (!this.$reverseLayout || iM6791getMaxHeightimpl > 0) {
            jIntOffset = IntOffsetKt.IntOffset(iMo368roundToPx0680j_4, iMo368roundToPx0680j_43);
        } else {
            boolean z12 = this.$isVertical;
            if (!z12) {
                iMo368roundToPx0680j_4 += iM6791getMaxHeightimpl;
            }
            if (z12) {
                iMo368roundToPx0680j_43 += iM6791getMaxHeightimpl;
            }
            jIntOffset = IntOffsetKt.IntOffset(iMo368roundToPx0680j_4, iMo368roundToPx0680j_43);
        }
        final long j11 = jIntOffset;
        final LazyGridState lazyGridState = this.$state;
        final boolean z13 = this.$isVertical;
        final boolean z14 = this.$reverseLayout;
        final ?? r42 = new LazyGridMeasuredItemProvider(lazyGridItemProvider, lazyLayoutMeasureScope, iMo368roundToPx0680j_45, lazyGridState, z13, z14, i13, i14, j11) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1
            final /* synthetic */ int $afterContentPadding;
            final /* synthetic */ int $beforeContentPadding;
            final /* synthetic */ boolean $isVertical;
            final /* synthetic */ boolean $reverseLayout;
            final /* synthetic */ LazyGridState $state;
            final /* synthetic */ LazyLayoutMeasureScope $this_null;
            final /* synthetic */ long $visualItemOffset;

            {
                this.$this_null = lazyLayoutMeasureScope;
                this.$state = lazyGridState;
                this.$isVertical = z13;
                this.$reverseLayout = z14;
                this.$beforeContentPadding = i13;
                this.$afterContentPadding = i14;
                this.$visualItemOffset = j11;
            }

            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider
            /* JADX INFO: renamed from: createItem-O3s9Psw, reason: not valid java name */
            public LazyGridMeasuredItem mo832createItemO3s9Psw(int i15, Object obj, Object obj2, int i16, int i17, List<? extends Placeable> list, long j12, int i18, int i19) {
                return new LazyGridMeasuredItem(i15, obj, this.$isVertical, i16, i17, this.$reverseLayout, this.$this_null.getLayoutDirection(), this.$beforeContentPadding, this.$afterContentPadding, list, this.$visualItemOffset, obj2, this.$state.getItemAnimator$foundation_release(), j12, i18, i19, null);
            }
        };
        final boolean z15 = this.$isVertical;
        ?? r18 = new LazyGridMeasuredLineProvider(z15, lazyGridSlotsMo820invoke0kLqBqw, itemCount, iMo368roundToPx0680j_45, r42, spanLayoutProvider) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1
            final /* synthetic */ boolean $isVertical;
            final /* synthetic */ LazyGridSlots $resolvedSlots;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(z15, lazyGridSlotsMo820invoke0kLqBqw, itemCount, iMo368roundToPx0680j_45, r42, spanLayoutProvider);
                this.$isVertical = z15;
                this.$resolvedSlots = lazyGridSlotsMo820invoke0kLqBqw;
            }

            @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider
            public LazyGridMeasuredLine createLine(int i15, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, List<GridItemSpan> list, int i16) {
                return new LazyGridMeasuredLine(i15, lazyGridMeasuredItemArr, this.$resolvedSlots, list, this.$isVertical, i16);
            }
        };
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1(spanLayoutProvider, r18);
        Snapshot.Companion companion = Snapshot.Companion;
        LazyGridState lazyGridState2 = this.$state;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        c readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        int i15 = i13;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyGridState2.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProvider, lazyGridState2.getFirstVisibleItemIndex());
            int firstVisibleItemScrollOffset = 0;
            if (iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release < itemCount || itemCount <= 0) {
                lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release);
                z10 = false;
                firstVisibleItemScrollOffset = lazyGridState2.getFirstVisibleItemScrollOffset();
            } else {
                lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(itemCount - 1);
                z10 = false;
            }
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            LazyGridMeasureResult lazyGridMeasureResultM834measureLazyGridOZKpZRA = LazyGridMeasureKt.m834measureLazyGridOZKpZRA(itemCount, r18, r42, iM6791getMaxHeightimpl, i15, i14, iMo368roundToPx0680j_45, lineIndexOfItem, firstVisibleItemScrollOffset, this.$state.getScrollToBeConsumed$foundation_release(), jM6811offsetNN6EwU, this.$isVertical, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, lazyLayoutMeasureScope, this.$state.getItemAnimator$foundation_release(), length, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyGridItemProvider, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release()), this.$coroutineScope, this.$state.m840getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.$graphicsContext, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$prefetchInfoRetriever$1, new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measureResult$1(lazyLayoutMeasureScope, j10, i11, i10));
            LazyGridState.applyMeasureResult$foundation_release$default(this.$state, lazyGridMeasureResultM834measureLazyGridOZKpZRA, false, 2, null);
            return lazyGridMeasureResultM834measureLazyGridOZKpZRA;
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
