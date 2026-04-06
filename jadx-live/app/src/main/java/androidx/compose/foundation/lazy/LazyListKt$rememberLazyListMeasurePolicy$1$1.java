package androidx.compose.foundation.lazy;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffsetKt;
import e9.p0;
import ea.c0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListKt$rememberLazyListMeasurePolicy$1$1 extends t implements e {
    final /* synthetic */ int $beyondBoundsItemCount;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ GraphicsContext $graphicsContext;
    final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ a $itemProviderLambda;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ LazyListState $state;
    final /* synthetic */ boolean $stickyHeadersEnabled;
    final /* synthetic */ Alignment.Vertical $verticalAlignment;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListKt$rememberLazyListMeasurePolicy$1$1(LazyListState lazyListState, boolean z10, PaddingValues paddingValues, boolean z11, a aVar, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z12, int i10, c0 c0Var, GraphicsContext graphicsContext, Alignment.Horizontal horizontal2, Alignment.Vertical vertical2) {
        super(2);
        this.$state = lazyListState;
        this.$isVertical = z10;
        this.$contentPadding = paddingValues;
        this.$reverseLayout = z11;
        this.$itemProviderLambda = aVar;
        this.$verticalArrangement = vertical;
        this.$horizontalArrangement = horizontal;
        this.$stickyHeadersEnabled = z12;
        this.$beyondBoundsItemCount = i10;
        this.$coroutineScope = c0Var;
        this.$graphicsContext = graphicsContext;
        this.$horizontalAlignment = horizontal2;
        this.$verticalAlignment = vertical2;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m795invoke0kLqBqw((LazyLayoutMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final LazyListMeasureResult m795invoke0kLqBqw(final LazyLayoutMeasureScope lazyLayoutMeasureScope, long j10) {
        float fMo579getSpacingD9Ej5fM;
        final long jIntOffset;
        ObservableScopeInvalidator.m869attachToScopeimpl(this.$state.m810getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        boolean z10 = this.$state.getHasLookaheadPassOccurred$foundation_release() || lazyLayoutMeasureScope.isLookingAhead();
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
        final long jM6811offsetNN6EwU = ConstraintsKt.m6811offsetNN6EwU(j10, -i11, -i10);
        final LazyListItemProvider lazyListItemProvider = (LazyListItemProvider) this.$itemProviderLambda.invoke();
        lazyListItemProvider.getItemScope().setMaxSize(Constraints.m6792getMaxWidthimpl(jM6811offsetNN6EwU), Constraints.m6791getMaxHeightimpl(jM6811offsetNN6EwU));
        if (this.$isVertical) {
            Arrangement.Vertical vertical = this.$verticalArrangement;
            if (vertical == null) {
                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
            }
            fMo579getSpacingD9Ej5fM = vertical.mo579getSpacingD9Ej5fM();
        } else {
            Arrangement.Horizontal horizontal = this.$horizontalArrangement;
            if (horizontal == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
            }
            fMo579getSpacingD9Ej5fM = horizontal.mo579getSpacingD9Ej5fM();
        }
        final int iMo368roundToPx0680j_45 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(fMo579getSpacingD9Ej5fM);
        final int itemCount = lazyListItemProvider.getItemCount();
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
        final boolean z13 = this.$isVertical;
        final Alignment.Horizontal horizontal2 = this.$horizontalAlignment;
        final Alignment.Vertical vertical2 = this.$verticalAlignment;
        final boolean z14 = this.$reverseLayout;
        final LazyListState lazyListState = this.$state;
        LazyListMeasuredItemProvider lazyListMeasuredItemProvider = new LazyListMeasuredItemProvider(jM6811offsetNN6EwU, z13, lazyListItemProvider, lazyLayoutMeasureScope, itemCount, iMo368roundToPx0680j_45, horizontal2, vertical2, z14, i13, i14, jIntOffset, lazyListState) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
            final /* synthetic */ int $afterContentPadding;
            final /* synthetic */ int $beforeContentPadding;
            final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
            final /* synthetic */ boolean $isVertical;
            final /* synthetic */ int $itemsCount;
            final /* synthetic */ boolean $reverseLayout;
            final /* synthetic */ int $spaceBetweenItems;
            final /* synthetic */ LazyListState $state;
            final /* synthetic */ LazyLayoutMeasureScope $this_null;
            final /* synthetic */ Alignment.Vertical $verticalAlignment;
            final /* synthetic */ long $visualItemOffset;

            {
                this.$isVertical = z13;
                this.$this_null = lazyLayoutMeasureScope;
                this.$itemsCount = itemCount;
                this.$spaceBetweenItems = iMo368roundToPx0680j_45;
                this.$horizontalAlignment = horizontal2;
                this.$verticalAlignment = vertical2;
                this.$reverseLayout = z14;
                this.$beforeContentPadding = i13;
                this.$afterContentPadding = i14;
                this.$visualItemOffset = jIntOffset;
                this.$state = lazyListState;
            }

            @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
            /* JADX INFO: renamed from: createItem-X9ElhV4, reason: not valid java name */
            public LazyListMeasuredItem mo796createItemX9ElhV4(int i15, Object obj, Object obj2, List<? extends Placeable> list, long j11) {
                return new LazyListMeasuredItem(i15, list, this.$isVertical, this.$horizontalAlignment, this.$verticalAlignment, this.$this_null.getLayoutDirection(), this.$reverseLayout, this.$beforeContentPadding, this.$afterContentPadding, i15 == this.$itemsCount + (-1) ? 0 : this.$spaceBetweenItems, this.$visualItemOffset, obj, obj2, this.$state.getItemAnimator$foundation_release(), j11, null);
            }
        };
        Snapshot.Companion companion = Snapshot.Companion;
        LazyListState lazyListState2 = this.$state;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        c readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyListState2.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyListItemProvider, lazyListState2.getFirstVisibleItemIndex());
            int firstVisibleItemScrollOffset = lazyListState2.getFirstVisibleItemScrollOffset();
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            LazyListMeasureResult lazyListMeasureResultM800measureLazyListx0Ok8Vo = LazyListMeasureKt.m800measureLazyListx0Ok8Vo(itemCount, lazyListMeasuredItemProvider, iM6791getMaxHeightimpl, i13, i14, iMo368roundToPx0680j_45, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, firstVisibleItemScrollOffset, (lazyLayoutMeasureScope.isLookingAhead() || !z10) ? this.$state.getScrollToBeConsumed$foundation_release() : this.$state.getScrollDeltaBetweenPasses$foundation_release(), jM6811offsetNN6EwU, this.$isVertical, this.$stickyHeadersEnabled ? lazyListItemProvider.getHeaderIndexes() : p0.f1915j, this.$verticalArrangement, this.$horizontalArrangement, this.$reverseLayout, lazyLayoutMeasureScope, this.$state.getItemAnimator$foundation_release(), this.$beyondBoundsItemCount, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyListItemProvider, this.$state.getPinnedItems$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release()), z10, lazyLayoutMeasureScope.isLookingAhead(), this.$state.getPostLookaheadLayoutInfo$foundation_release(), this.$coroutineScope, this.$state.m811getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.$graphicsContext, new LazyListKt$rememberLazyListMeasurePolicy$1$1$measureResult$1(lazyLayoutMeasureScope, j10, i11, i10));
            LazyListState.applyMeasureResult$foundation_release$default(this.$state, lazyListMeasureResultM800measureLazyListx0Ok8Vo, lazyLayoutMeasureScope.isLookingAhead(), false, 4, null);
            return lazyListMeasureResultM800measureLazyListx0Ok8Vo;
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
