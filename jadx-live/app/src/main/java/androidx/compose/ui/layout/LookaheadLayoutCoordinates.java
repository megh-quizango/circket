package androidx.compose.ui.layout;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import java.util.Set;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {
    public static final int $stable = 0;
    private final LookaheadDelegate lookaheadDelegate;

    public LookaheadLayoutCoordinates(LookaheadDelegate lookaheadDelegate) {
        this.lookaheadDelegate = lookaheadDelegate;
    }

    /* JADX INFO: renamed from: getLookaheadOffset-F1C5BW0, reason: not valid java name */
    private final long m5572getLookaheadOffsetF1C5BW0() {
        LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
        LayoutCoordinates coordinates = rootLookaheadDelegate.getCoordinates();
        Offset.Companion companion = Offset.Companion;
        return Offset.m3892minusMKHz9U(mo5552localPositionOfR5De75A(coordinates, companion.m3904getZeroF1C5BW0()), getCoordinator().mo5552localPositionOfR5De75A(rootLookaheadDelegate.getCoordinator(), companion.m3904getZeroF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public int get(AlignmentLine alignmentLine) {
        return this.lookaheadDelegate.get(alignmentLine);
    }

    public final NodeCoordinator getCoordinator() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean getIntroducesMotionFrameOfReference() {
        return this.lookaheadDelegate.isPlacedUnderMotionFrameOfReference();
    }

    public final LookaheadDelegate getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public LayoutCoordinates getParentCoordinates() {
        LookaheadDelegate lookaheadDelegate;
        if (!isAttached()) {
            InlineClassHelperKt.throwIllegalStateException(NodeCoordinator.ExpectAttachedLayoutCoordinates);
        }
        NodeCoordinator wrappedBy$ui_release = getCoordinator().getWrappedBy$ui_release();
        if (wrappedBy$ui_release == null || (lookaheadDelegate = wrappedBy$ui_release.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public LayoutCoordinates getParentLayoutCoordinates() {
        LookaheadDelegate lookaheadDelegate;
        if (!isAttached()) {
            InlineClassHelperKt.throwIllegalStateException(NodeCoordinator.ExpectAttachedLayoutCoordinates);
        }
        NodeCoordinator wrappedBy$ui_release = getCoordinator().getLayoutNode().getOuterCoordinator$ui_release().getWrappedBy$ui_release();
        if (wrappedBy$ui_release == null || (lookaheadDelegate = wrappedBy$ui_release.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.getCoordinates();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Set<AlignmentLine> getProvidedAlignmentLines() {
        return getCoordinator().getProvidedAlignmentLines();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo5551getSizeYbymL2g() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        return IntSize.m7005constructorimpl((((long) lookaheadDelegate.getWidth()) << 32) | (((long) lookaheadDelegate.getHeight()) & 4294967295L));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean isAttached() {
        return getCoordinator().isAttached();
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z10) {
        return getCoordinator().localBoundingBoxOf(layoutCoordinates, z10);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    public long mo5552localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j10) {
        return mo5553localPositionOfS_NoaFU(layoutCoordinates, j10, true);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-S_NoaFU */
    public long mo5553localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j10, boolean z10) {
        if (!(layoutCoordinates instanceof LookaheadLayoutCoordinates)) {
            LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
            long jMo5553localPositionOfS_NoaFU = mo5553localPositionOfS_NoaFU(rootLookaheadDelegate.getLookaheadLayoutCoordinates(), j10, z10);
            long jMo5773getPositionnOccac = rootLookaheadDelegate.mo5773getPositionnOccac();
            float fM6967getXimpl = IntOffset.m6967getXimpl(jMo5773getPositionnOccac);
            long jM3892minusMKHz9U = Offset.m3892minusMKHz9U(jMo5553localPositionOfS_NoaFU, Offset.m3880constructorimpl((4294967295L & ((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(jMo5773getPositionnOccac)))) | (Float.floatToRawIntBits(fM6967getXimpl) << 32)));
            LayoutCoordinates parentCoordinates = rootLookaheadDelegate.getCoordinator().getParentCoordinates();
            if (parentCoordinates == null) {
                parentCoordinates = rootLookaheadDelegate.getCoordinator().getCoordinates();
            }
            return Offset.m3893plusMKHz9U(jM3892minusMKHz9U, parentCoordinates.mo5553localPositionOfS_NoaFU(layoutCoordinates, Offset.Companion.m3904getZeroF1C5BW0(), z10));
        }
        LookaheadDelegate lookaheadDelegate = ((LookaheadLayoutCoordinates) layoutCoordinates).lookaheadDelegate;
        lookaheadDelegate.getCoordinator().onCoordinatesUsed$ui_release();
        LookaheadDelegate lookaheadDelegate2 = getCoordinator().findCommonAncestor$ui_release(lookaheadDelegate.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate2 != null) {
            long jM6970minusqkQi6aY = IntOffset.m6970minusqkQi6aY(IntOffset.m6971plusqkQi6aY(lookaheadDelegate.m5785positionIniSbpLlY$ui_release(lookaheadDelegate2, !z10), IntOffsetKt.m6984roundk4lQ0M(j10)), this.lookaheadDelegate.m5785positionIniSbpLlY$ui_release(lookaheadDelegate2, !z10));
            return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6967getXimpl(jM6970minusqkQi6aY))) << 32) | (((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(jM6970minusqkQi6aY))) & 4294967295L));
        }
        LookaheadDelegate rootLookaheadDelegate2 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate);
        long jM6971plusqkQi6aY = IntOffset.m6971plusqkQi6aY(IntOffset.m6971plusqkQi6aY(lookaheadDelegate.m5785positionIniSbpLlY$ui_release(rootLookaheadDelegate2, !z10), rootLookaheadDelegate2.mo5773getPositionnOccac()), IntOffsetKt.m6984roundk4lQ0M(j10));
        LookaheadDelegate rootLookaheadDelegate3 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(this.lookaheadDelegate);
        long jM6970minusqkQi6aY2 = IntOffset.m6970minusqkQi6aY(jM6971plusqkQi6aY, IntOffset.m6971plusqkQi6aY(this.lookaheadDelegate.m5785positionIniSbpLlY$ui_release(rootLookaheadDelegate3, !z10), rootLookaheadDelegate3.mo5773getPositionnOccac()));
        float fM6967getXimpl2 = IntOffset.m6967getXimpl(jM6970minusqkQi6aY2);
        long jM3880constructorimpl = Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(jM6970minusqkQi6aY2))) & 4294967295L) | (Float.floatToRawIntBits(fM6967getXimpl2) << 32));
        NodeCoordinator wrappedBy$ui_release = rootLookaheadDelegate3.getCoordinator().getWrappedBy$ui_release();
        s.d(wrappedBy$ui_release);
        NodeCoordinator wrappedBy$ui_release2 = rootLookaheadDelegate2.getCoordinator().getWrappedBy$ui_release();
        s.d(wrappedBy$ui_release2);
        return wrappedBy$ui_release.mo5553localPositionOfS_NoaFU(wrappedBy$ui_release2, jM3880constructorimpl, z10);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    public long mo5554localToRootMKHz9U(long j10) {
        return getCoordinator().mo5554localToRootMKHz9U(Offset.m3893plusMKHz9U(j10, m5572getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U */
    public long mo5555localToScreenMKHz9U(long j10) {
        return getCoordinator().mo5555localToScreenMKHz9U(Offset.m3893plusMKHz9U(j10, m5572getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    public long mo5556localToWindowMKHz9U(long j10) {
        return getCoordinator().mo5556localToWindowMKHz9U(Offset.m3893plusMKHz9U(j10, m5572getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U */
    public long mo5557screenToLocalMKHz9U(long j10) {
        return Offset.m3893plusMKHz9U(getCoordinator().mo5557screenToLocalMKHz9U(j10), m5572getLookaheadOffsetF1C5BW0());
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    public void mo5558transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        getCoordinator().mo5558transformFromEL8BTi8(layoutCoordinates, fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformToScreen-58bKbWc */
    public void mo5559transformToScreen58bKbWc(float[] fArr) {
        getCoordinator().mo5559transformToScreen58bKbWc(fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    public long mo5560windowToLocalMKHz9U(long j10) {
        return Offset.m3893plusMKHz9U(getCoordinator().mo5560windowToLocalMKHz9U(j10), m5572getLookaheadOffsetF1C5BW0());
    }
}
