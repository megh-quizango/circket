package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;
import e9.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LegacyNestedScrollInteropConnection implements NestedScrollConnection {
    public static final int $stable = 8;
    private final int[] consumedScrollCache;
    private final NestedScrollingChildHelper nestedScrollChildHelper;
    private final View view;

    public LegacyNestedScrollInteropConnection(View view) {
        this.view = view;
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(view);
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
        this.nestedScrollChildHelper = nestedScrollingChildHelper;
        this.consumedScrollCache = new int[2];
        ViewCompat.setNestedScrollingEnabled(view, true);
    }

    private final void interruptOngoingScrolls() {
        if (this.nestedScrollChildHelper.hasNestedScrollingParent(0)) {
            this.nestedScrollChildHelper.stopNestedScroll(0);
        }
        if (this.nestedScrollChildHelper.hasNestedScrollingParent(1)) {
            this.nestedScrollChildHelper.stopNestedScroll(1);
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo493onPostFlingRZ2iAVY(long j10, long j11, i9.e<? super Velocity> eVar) {
        if (!this.nestedScrollChildHelper.dispatchNestedFling(NestedScrollInteropConnectionKt.toViewVelocity(Velocity.m7077getXimpl(j11)), NestedScrollInteropConnectionKt.toViewVelocity(Velocity.m7078getYimpl(j11)), true)) {
            j11 = Velocity.Companion.m7088getZero9UxMQ8M();
        }
        interruptOngoingScrolls();
        return Velocity.m7068boximpl(j11);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo494onPostScrollDzOQY0M(long j10, long j11, int i10) {
        if (!this.nestedScrollChildHelper.startNestedScroll(NestedScrollInteropConnectionKt.m6038getScrollAxesk4lQ0M(j11), NestedScrollInteropConnectionKt.m6041toViewTypeGyEprt8(i10))) {
            return Offset.Companion.m3904getZeroF1C5BW0();
        }
        t.s(this.consumedScrollCache, 0, 0, 6);
        this.nestedScrollChildHelper.dispatchNestedScroll(NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j10 >> 32))), NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j10 & 4294967295L))), NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j11 >> 32))), NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j11 & 4294967295L))), null, NestedScrollInteropConnectionKt.m6041toViewTypeGyEprt8(i10), this.consumedScrollCache);
        return NestedScrollInteropConnectionKt.m6040toOffsetUv8p0NA(this.consumedScrollCache, j11);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo768onPreFlingQWom1Mo(long j10, i9.e<? super Velocity> eVar) {
        if (!this.nestedScrollChildHelper.dispatchNestedPreFling(NestedScrollInteropConnectionKt.toViewVelocity(Velocity.m7077getXimpl(j10)), NestedScrollInteropConnectionKt.toViewVelocity(Velocity.m7078getYimpl(j10)))) {
            j10 = Velocity.Companion.m7088getZero9UxMQ8M();
        }
        interruptOngoingScrolls();
        return Velocity.m7068boximpl(j10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo769onPreScrollOzD1aCk(long j10, int i10) {
        if (!this.nestedScrollChildHelper.startNestedScroll(NestedScrollInteropConnectionKt.m6038getScrollAxesk4lQ0M(j10), NestedScrollInteropConnectionKt.m6041toViewTypeGyEprt8(i10))) {
            return Offset.Companion.m3904getZeroF1C5BW0();
        }
        t.s(this.consumedScrollCache, 0, 0, 6);
        this.nestedScrollChildHelper.dispatchNestedPreScroll(NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (j10 >> 32))), NestedScrollInteropConnectionKt.composeToViewOffset(Float.intBitsToFloat((int) (4294967295L & j10))), this.consumedScrollCache, null, NestedScrollInteropConnectionKt.m6041toViewTypeGyEprt8(i10));
        return NestedScrollInteropConnectionKt.m6040toOffsetUv8p0NA(this.consumedScrollCache, j10);
    }
}
