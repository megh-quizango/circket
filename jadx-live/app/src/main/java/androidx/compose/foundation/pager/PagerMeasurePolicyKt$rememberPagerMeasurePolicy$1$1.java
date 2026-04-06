package androidx.compose.foundation.pager;

import androidx.compose.foundation.CheckScrollableContainerConstraintsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffsetKt;
import ea.c0;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 extends t implements e {
    final /* synthetic */ int $beyondViewportPageCount;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ Alignment.Horizontal $horizontalAlignment;
    final /* synthetic */ a $itemProviderLambda;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ a $pageCount;
    final /* synthetic */ PageSize $pageSize;
    final /* synthetic */ float $pageSpacing;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ SnapPosition $snapPosition;
    final /* synthetic */ PagerState $state;
    final /* synthetic */ Alignment.Vertical $verticalAlignment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1(PagerState pagerState, Orientation orientation, PaddingValues paddingValues, boolean z10, float f, PageSize pageSize, a aVar, a aVar2, Alignment.Vertical vertical, Alignment.Horizontal horizontal, int i10, SnapPosition snapPosition, c0 c0Var) {
        super(2);
        this.$state = pagerState;
        this.$orientation = orientation;
        this.$contentPadding = paddingValues;
        this.$reverseLayout = z10;
        this.$pageSpacing = f;
        this.$pageSize = pageSize;
        this.$itemProviderLambda = aVar;
        this.$pageCount = aVar2;
        this.$verticalAlignment = vertical;
        this.$horizontalAlignment = horizontal;
        this.$beyondViewportPageCount = i10;
        this.$snapPosition = snapPosition;
        this.$coroutineScope = c0Var;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m939invoke0kLqBqw((LazyLayoutMeasureScope) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final PagerMeasureResult m939invoke0kLqBqw(LazyLayoutMeasureScope lazyLayoutMeasureScope, long j10) {
        long jIntOffset;
        ObservableScopeInvalidator.m869attachToScopeimpl(this.$state.m940getMeasurementScopeInvalidatorzYiylxw$foundation_release());
        Orientation orientation = this.$orientation;
        Orientation orientation2 = Orientation.Vertical;
        boolean z10 = orientation == orientation2;
        CheckScrollableContainerConstraintsKt.m262checkScrollableContainerConstraintsK40F9xA(j10, z10 ? orientation2 : Orientation.Horizontal);
        int iMo368roundToPx0680j_4 = z10 ? lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo644calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo368roundToPx0680j_4(PaddingKt.calculateStartPadding(this.$contentPadding, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_42 = z10 ? lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo645calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScope.mo368roundToPx0680j_4(PaddingKt.calculateEndPadding(this.$contentPadding, lazyLayoutMeasureScope.getLayoutDirection()));
        int iMo368roundToPx0680j_43 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo646calculateTopPaddingD9Ej5fM());
        int iMo368roundToPx0680j_44 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$contentPadding.mo643calculateBottomPaddingD9Ej5fM());
        int i10 = iMo368roundToPx0680j_42;
        int i11 = iMo368roundToPx0680j_43 + iMo368roundToPx0680j_44;
        int i12 = iMo368roundToPx0680j_4 + i10;
        int i13 = z10 ? i11 : i12;
        int i14 = (!z10 || this.$reverseLayout) ? (z10 && this.$reverseLayout) ? iMo368roundToPx0680j_44 : (z10 || this.$reverseLayout) ? i10 : iMo368roundToPx0680j_4 : iMo368roundToPx0680j_43;
        int i15 = i13 - i14;
        long jM6811offsetNN6EwU = ConstraintsKt.m6811offsetNN6EwU(j10, -i12, -i11);
        this.$state.setDensity$foundation_release(lazyLayoutMeasureScope);
        int iMo368roundToPx0680j_45 = lazyLayoutMeasureScope.mo368roundToPx0680j_4(this.$pageSpacing);
        int iM6791getMaxHeightimpl = z10 ? Constraints.m6791getMaxHeightimpl(j10) - i11 : Constraints.m6792getMaxWidthimpl(j10) - i12;
        if (!this.$reverseLayout || iM6791getMaxHeightimpl > 0) {
            jIntOffset = IntOffsetKt.IntOffset(iMo368roundToPx0680j_4, iMo368roundToPx0680j_43);
        } else {
            if (!z10) {
                iMo368roundToPx0680j_4 += iM6791getMaxHeightimpl;
            }
            if (z10) {
                iMo368roundToPx0680j_43 += iM6791getMaxHeightimpl;
            }
            jIntOffset = IntOffsetKt.IntOffset(iMo368roundToPx0680j_4, iMo368roundToPx0680j_43);
        }
        long j11 = jIntOffset;
        int iCalculateMainAxisPageSize = this.$pageSize.calculateMainAxisPageSize(lazyLayoutMeasureScope, iM6791getMaxHeightimpl, iMo368roundToPx0680j_45);
        int i16 = iCalculateMainAxisPageSize < 0 ? 0 : iCalculateMainAxisPageSize;
        this.$state.m944setPremeasureConstraintsBRTryo0$foundation_release(ConstraintsKt.Constraints$default(0, this.$orientation == orientation2 ? Constraints.m6792getMaxWidthimpl(jM6811offsetNN6EwU) : i16, 0, this.$orientation != orientation2 ? Constraints.m6791getMaxHeightimpl(jM6811offsetNN6EwU) : i16, 5, null));
        PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = (PagerLazyLayoutItemProvider) this.$itemProviderLambda.invoke();
        Snapshot.Companion companion = Snapshot.Companion;
        PagerState pagerState = this.$state;
        SnapPosition snapPosition = this.$snapPosition;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        c readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            int iMatchScrollPositionWithKey$foundation_release = pagerState.matchScrollPositionWithKey$foundation_release(pagerLazyLayoutItemProvider, pagerState.getCurrentPage());
            int iCurrentPageOffset = PagerKt.currentPageOffset(snapPosition, iM6791getMaxHeightimpl, i16, iMo368roundToPx0680j_45, i14, i15, pagerState.getCurrentPage(), pagerState.getCurrentPageOffsetFraction(), pagerState.getPageCount());
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            PagerMeasureResult pagerMeasureResultM937measurePagerbmk8ZPk = PagerMeasureKt.m937measurePagerbmk8ZPk(lazyLayoutMeasureScope, ((Number) this.$pageCount.invoke()).intValue(), pagerLazyLayoutItemProvider, iM6791getMaxHeightimpl, i14, i15, iMo368roundToPx0680j_45, iMatchScrollPositionWithKey$foundation_release, iCurrentPageOffset, jM6811offsetNN6EwU, this.$orientation, this.$verticalAlignment, this.$horizontalAlignment, this.$reverseLayout, j11, i16, this.$beyondViewportPageCount, LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProvider, this.$state.getPinnedPages$foundation_release(), this.$state.getBeyondBoundsInfo$foundation_release()), this.$snapPosition, this.$state.m941getPlacementScopeInvalidatorzYiylxw$foundation_release(), this.$coroutineScope, new PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1$measureResult$1(lazyLayoutMeasureScope, j10, i12, i11));
            PagerState.applyMeasureResult$foundation_release$default(this.$state, pagerMeasureResultM937measurePagerbmk8ZPk, false, 2, null);
            return pagerMeasureResultM937measurePagerbmk8ZPk;
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
