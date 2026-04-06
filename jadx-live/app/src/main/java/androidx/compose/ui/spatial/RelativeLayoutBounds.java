package androidx.compose.ui.spatial;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import e9.c0;
import e9.p0;
import f9.b;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class RelativeLayoutBounds {
    public static final int $stable = 8;
    private final long bottomRight;
    private final DelegatableNode node;
    private final long screenOffset;
    private final long topLeft;
    private final float[] viewToWindowMatrix;
    private final long windowOffset;
    private final long windowSize;

    public /* synthetic */ RelativeLayoutBounds(long j10, long j11, long j12, long j13, long j14, float[] fArr, DelegatableNode delegatableNode, k kVar) {
        this(j10, j11, j12, j13, j14, fArr, delegatableNode);
    }

    public final List<IntRect> calculateOcclusions() {
        int i10;
        int i11;
        RectManager rectManager = DelegatableNodeKt.requireOwner(this.node).getRectManager();
        int semanticsId = DelegatableNodeKt.requireLayoutNode(this.node).getSemanticsId();
        RectList rects = rectManager.getRects();
        int iIndexOf = rects.indexOf(semanticsId);
        if (iIndexOf < 0) {
            return p0.f1915j;
        }
        b bVarB = c0.b();
        long[] jArr = rects.items;
        int i12 = rects.itemsSize;
        long j10 = jArr[iIndexOf];
        long j11 = jArr[iIndexOf + 1];
        int i13 = 0;
        while (i13 < jArr.length - 2 && i13 < i12) {
            if (i13 == iIndexOf) {
                i13 += 3;
            } else {
                long j12 = jArr[i13];
                long j13 = jArr[i13 + 1];
                if (((((j11 - j12) - InlineClassHelperKt.Uint64Low32) | ((j13 - j10) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                    i10 = i12;
                    i11 = iIndexOf;
                    int i14 = (int) (j12 >> 32);
                    int i15 = (int) j12;
                    int i16 = (int) (j13 >> 32);
                    int i17 = (int) j13;
                    if (rectManager.isTargetDrawnFirst$ui_release(semanticsId, ((int) jArr[i13 + 2]) & RectListKt.Lower26Bits)) {
                        bVarB.add(new IntRect(i14, i15, i16, i17));
                    }
                } else {
                    i10 = i12;
                    i11 = iIndexOf;
                }
                i13 += 3;
                iIndexOf = i11;
                i12 = i10;
            }
        }
        return c0.a(bVarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L65
            java.lang.Class<androidx.compose.ui.spatial.RelativeLayoutBounds> r2 = androidx.compose.ui.spatial.RelativeLayoutBounds.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L10
            goto L65
        L10:
            androidx.compose.ui.spatial.RelativeLayoutBounds r7 = (androidx.compose.ui.spatial.RelativeLayoutBounds) r7
            long r2 = r6.topLeft
            long r4 = r7.topLeft
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1b
            return r1
        L1b:
            long r2 = r6.bottomRight
            long r4 = r7.bottomRight
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L24
            return r1
        L24:
            long r2 = r6.windowSize
            long r4 = r7.windowSize
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2d
            return r1
        L2d:
            long r2 = r6.windowOffset
            long r4 = r7.windowOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m6966equalsimpl0(r2, r4)
            if (r2 != 0) goto L38
            return r1
        L38:
            long r2 = r6.screenOffset
            long r4 = r7.screenOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m6966equalsimpl0(r2, r4)
            if (r2 != 0) goto L43
            return r1
        L43:
            float[] r2 = r6.viewToWindowMatrix
            float[] r3 = r7.viewToWindowMatrix
            if (r2 != 0) goto L4f
            if (r3 != 0) goto L4d
            r2 = r0
            goto L56
        L4d:
            r2 = r1
            goto L56
        L4f:
            if (r3 != 0) goto L52
            goto L4d
        L52:
            boolean r2 = androidx.compose.ui.graphics.Matrix.m4375equalsimpl0(r2, r3)
        L56:
            if (r2 != 0) goto L59
            return r1
        L59:
            androidx.compose.ui.node.DelegatableNode r2 = r6.node
            androidx.compose.ui.node.DelegatableNode r7 = r7.node
            boolean r7 = kotlin.jvm.internal.s.b(r2, r7)
            if (r7 != 0) goto L64
            return r1
        L64:
            return r0
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RelativeLayoutBounds.equals(java.lang.Object):boolean");
    }

    public final float fractionVisibleIn(RelativeLayoutBounds relativeLayoutBounds) {
        long j10 = relativeLayoutBounds.topLeft;
        long j11 = relativeLayoutBounds.bottomRight;
        return fractionVisibleInRect((int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
    }

    public final float fractionVisibleInRect(int i10, int i11, int i12, int i13) {
        int iMin = Math.min(Math.max((int) (this.topLeft >> 32), i10), i12);
        int iMin2 = Math.min(Math.max((int) this.topLeft, i11), i13);
        int iMax = Math.max(Math.min((int) (this.bottomRight >> 32), i12), i10);
        int iMax2 = Math.max(Math.min((int) this.bottomRight, i13), i11);
        return Math.max((iMax2 - iMin2) * (iMax - iMin), 0) / Math.min((i13 - i11) * (i12 - i10), (r6 - r3) * (r2 - r0));
    }

    public final float fractionVisibleInWindow() {
        long j10 = this.windowSize;
        return fractionVisibleInRect(0, 0, (int) (j10 >> 32), (int) j10);
    }

    /* JADX INFO: renamed from: fractionVisibleInWindowWithInsets-E1MhUcY, reason: not valid java name */
    public final float m6105fractionVisibleInWindowWithInsetsE1MhUcY(long j10, long j11) {
        long j12 = this.windowSize;
        int iM6967getXimpl = IntOffset.m6967getXimpl(this.windowOffset);
        int iM6968getYimpl = IntOffset.m6968getYimpl(this.windowOffset);
        return fractionVisibleInRect(IntOffset.m6967getXimpl(j10) + iM6967getXimpl, IntOffset.m6968getYimpl(j10) + iM6968getYimpl, (iM6967getXimpl + ((int) (j12 >> 32))) - IntOffset.m6967getXimpl(j11), (iM6968getYimpl + ((int) j12)) - IntOffset.m6968getYimpl(j11));
    }

    public final IntRect getBoundsInRoot() {
        long j10 = this.topLeft;
        long j11 = this.bottomRight;
        return new IntRect((int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
    }

    public final IntRect getBoundsInScreen() {
        if (this.viewToWindowMatrix == null) {
            long j10 = this.topLeft;
            int i10 = (int) (j10 >> 32);
            long j11 = this.bottomRight;
            int i11 = (int) (j11 >> 32);
            int i12 = (int) j11;
            int iM6967getXimpl = IntOffset.m6967getXimpl(this.screenOffset);
            int iM6968getYimpl = IntOffset.m6968getYimpl(this.screenOffset);
            return new IntRect(i10 + iM6967getXimpl, ((int) j10) + iM6968getYimpl, i11 + iM6967getXimpl, i12 + iM6968getYimpl);
        }
        IntRect boundsInWindow = getBoundsInWindow();
        long j12 = this.windowOffset;
        return new IntRect(IntOffset.m6967getXimpl(j12) + boundsInWindow.getLeft(), IntOffset.m6968getYimpl(j12) + boundsInWindow.getTop(), IntOffset.m6967getXimpl(j12) + boundsInWindow.getRight(), IntOffset.m6968getYimpl(j12) + boundsInWindow.getBottom());
    }

    public final IntRect getBoundsInWindow() {
        long j10 = this.topLeft;
        int i10 = (int) (j10 >> 32);
        int i11 = (int) j10;
        long j11 = this.bottomRight;
        int i12 = (int) (j11 >> 32);
        int i13 = (int) j11;
        float[] fArr = this.viewToWindowMatrix;
        if (fArr != null) {
            return IntRectKt.roundToIntRect(Matrix.m4380mapimpl(fArr, new Rect(i10, i11, i12, i13)));
        }
        int iM6967getXimpl = IntOffset.m6967getXimpl(this.screenOffset) - IntOffset.m6967getXimpl(this.windowOffset);
        int iM6968getYimpl = IntOffset.m6968getYimpl(this.screenOffset) - IntOffset.m6968getYimpl(this.windowOffset);
        return new IntRect(i10 + iM6967getXimpl, i11 + iM6968getYimpl, i12 + iM6967getXimpl, i13 + iM6968getYimpl);
    }

    public final int getHeight() {
        return ((int) this.bottomRight) - ((int) this.topLeft);
    }

    /* JADX INFO: renamed from: getPositionInRoot-nOcc-ac, reason: not valid java name */
    public final long m6106getPositionInRootnOccac() {
        return IntOffset.m6961constructorimpl(this.topLeft);
    }

    /* JADX INFO: renamed from: getPositionInScreen-nOcc-ac, reason: not valid java name */
    public final long m6107getPositionInScreennOccac() {
        int iM6967getXimpl = IntOffset.m6967getXimpl(this.screenOffset);
        int iM6968getYimpl = IntOffset.m6968getYimpl(this.screenOffset);
        long j10 = this.topLeft;
        return IntOffset.m6961constructorimpl((((long) (((int) (j10 >> 32)) + iM6967getXimpl)) << 32) | (((long) (((int) j10) + iM6968getYimpl)) & 4294967295L));
    }

    /* JADX INFO: renamed from: getPositionInWindow-nOcc-ac, reason: not valid java name */
    public final long m6108getPositionInWindownOccac() {
        int iM6967getXimpl = IntOffset.m6967getXimpl(this.screenOffset) - IntOffset.m6967getXimpl(this.windowOffset);
        int iM6968getYimpl = IntOffset.m6968getYimpl(this.screenOffset) - IntOffset.m6968getYimpl(this.windowOffset);
        long j10 = this.topLeft;
        return IntOffset.m6961constructorimpl((((long) (((int) (j10 >> 32)) + iM6967getXimpl)) << 32) | (((long) (((int) j10) + iM6968getYimpl)) & 4294967295L));
    }

    public final int getWidth() {
        return ((int) (this.bottomRight >> 32)) - ((int) (this.topLeft >> 32));
    }

    public int hashCode() {
        int iM6969hashCodeimpl = (IntOffset.m6969hashCodeimpl(this.screenOffset) + ((IntOffset.m6969hashCodeimpl(this.windowOffset) + ((Long.hashCode(this.windowSize) + ((Long.hashCode(this.bottomRight) + (Long.hashCode(this.topLeft) * 31)) * 31)) * 31)) * 31)) * 31;
        float[] fArr = this.viewToWindowMatrix;
        return this.node.hashCode() + ((iM6969hashCodeimpl + (fArr != null ? Matrix.m4377hashCodeimpl(fArr) : 0)) * 31);
    }

    private RelativeLayoutBounds(long j10, long j11, long j12, long j13, long j14, float[] fArr, DelegatableNode delegatableNode) {
        this.topLeft = j10;
        this.bottomRight = j11;
        this.windowOffset = j12;
        this.screenOffset = j13;
        this.windowSize = j14;
        this.viewToWindowMatrix = fArr;
        this.node = delegatableNode;
    }
}
