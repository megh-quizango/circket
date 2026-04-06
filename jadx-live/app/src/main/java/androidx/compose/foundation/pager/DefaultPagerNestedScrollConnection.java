package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import i9.e;
import java.util.concurrent.CancellationException;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {
    private final Orientation orientation;
    private final PagerState state;

    public DefaultPagerNestedScrollConnection(PagerState pagerState, Orientation orientation) {
        this.state = pagerState;
        this.orientation = orientation;
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    private final float m926mainAxisk4lQ0M(long j10) {
        return this.orientation == Orientation.Horizontal ? Offset.m3888getXimpl(j10) : Offset.m3889getYimpl(j10);
    }

    /* JADX INFO: renamed from: consumeOnOrientation-QWom1Mo, reason: not valid java name */
    public final long m927consumeOnOrientationQWom1Mo(long j10, Orientation orientation) {
        return orientation == Orientation.Vertical ? Velocity.m7073copyOhffZ5M$default(j10, 0.0f, 0.0f, 2, null) : Velocity.m7073copyOhffZ5M$default(j10, 0.0f, 0.0f, 1, null);
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final PagerState getState() {
        return this.state;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo493onPostFlingRZ2iAVY(long j10, long j11, e<? super Velocity> eVar) {
        return Velocity.m7068boximpl(m927consumeOnOrientationQWom1Mo(j11, this.orientation));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo494onPostScrollDzOQY0M(long j10, long j11, int i10) {
        if (!NestedScrollSource.m5294equalsimpl0(i10, NestedScrollSource.Companion.m5305getSideEffectWNlRxjI()) || m926mainAxisk4lQ0M(j11) == 0.0f) {
            return Offset.Companion.m3904getZeroF1C5BW0();
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo769onPreScrollOzD1aCk(long j10, int i10) {
        if (!NestedScrollSource.m5294equalsimpl0(i10, NestedScrollSource.Companion.m5306getUserInputWNlRxjI()) || Math.abs(this.state.getCurrentPageOffsetFraction()) <= 1.0E-6d) {
            return Offset.Companion.m3904getZeroF1C5BW0();
        }
        float currentPageOffsetFraction = this.state.getCurrentPageOffsetFraction() * this.state.getPageSize$foundation_release();
        float pageSpacing = ((this.state.getLayoutInfo().getPageSpacing() + this.state.getLayoutInfo().getPageSize()) * (-Math.signum(this.state.getCurrentPageOffsetFraction()))) + currentPageOffsetFraction;
        if (this.state.getCurrentPageOffsetFraction() > 0.0f) {
            pageSpacing = currentPageOffsetFraction;
            currentPageOffsetFraction = pageSpacing;
        }
        Orientation orientation = this.orientation;
        Orientation orientation2 = Orientation.Horizontal;
        float fM3889getYimpl = -this.state.dispatchRawDelta(-h.b(orientation == orientation2 ? Offset.m3888getXimpl(j10) : Offset.m3889getYimpl(j10), currentPageOffsetFraction, pageSpacing));
        float fM3888getXimpl = this.orientation == orientation2 ? fM3889getYimpl : Offset.m3888getXimpl(j10);
        if (this.orientation != Orientation.Vertical) {
            fM3889getYimpl = Offset.m3889getYimpl(j10);
        }
        return Offset.m3881copydBAh8RU(j10, fM3888getXimpl, fM3889getYimpl);
    }
}
