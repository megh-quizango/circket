package androidx.compose.ui.spatial;

import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Actual_androidKt;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.MatrixKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.spatial.ThrottledCallbacks;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.p0;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class RectManager {
    public static final int $stable = 8;
    private final MutableRect cachedRect;
    private final MutableObjectList<a> callbacks;
    private final a dispatchLambda;
    private Object dispatchToken;
    private boolean isDirty;
    private boolean isFragmented;
    private boolean isScreenOrWindowDirty;
    private final IntObjectMap<LayoutNode> layoutNodes;
    private final RectList rects;
    private long scheduledDispatchDeadline;
    private final ThrottledCallbacks throttledCallbacks;

    /* JADX WARN: Multi-variable type inference failed */
    public RectManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: applyLayerTransformation-2IdBmHc, reason: not valid java name */
    private final long m6097applyLayerTransformation2IdBmHc(NodeCoordinator nodeCoordinator, long j10) {
        OwnedLayer layer = nodeCoordinator.getLayer();
        if (layer == null) {
            return j10;
        }
        float[] fArrMo5909getUnderlyingMatrixsQKQjiQ = layer.mo5909getUnderlyingMatrixsQKQjiQ();
        int iM6103analyzeComponents58bKbWc = RectManagerKt.m6103analyzeComponents58bKbWc(fArrMo5909getUnderlyingMatrixsQKQjiQ);
        if (iM6103analyzeComponents58bKbWc == 3) {
            return j10;
        }
        if ((iM6103analyzeComponents58bKbWc & 2) == 0) {
            return IntOffset.Companion.m6977getMaxnOccac();
        }
        float fM6967getXimpl = IntOffset.m6967getXimpl(j10);
        return IntOffsetKt.m6984roundk4lQ0M(Matrix.m4379mapMKHz9U(fArrMo5909getUnderlyingMatrixsQKQjiQ, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(j10))) & 4294967295L) | (Float.floatToRawIntBits(fM6967getXimpl) << 32))));
    }

    private final void boundingRectInRoot(NodeCoordinator nodeCoordinator, MutableRect mutableRect) {
        while (nodeCoordinator != null) {
            OwnedLayer layer = nodeCoordinator.getLayer();
            if (layer != null) {
                float[] fArrMo5909getUnderlyingMatrixsQKQjiQ = layer.mo5909getUnderlyingMatrixsQKQjiQ();
                if (!MatrixKt.m4398isIdentity58bKbWc(fArrMo5909getUnderlyingMatrixsQKQjiQ)) {
                    Matrix.m4381mapimpl(fArrMo5909getUnderlyingMatrixsQKQjiQ, mutableRect);
                }
            }
            long jMo5773getPositionnOccac = nodeCoordinator.mo5773getPositionnOccac();
            mutableRect.m3873translatek4lQ0M(Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(IntOffset.m6967getXimpl(jMo5773getPositionnOccac))) << 32) | (((long) Float.floatToRawIntBits(IntOffset.m6968getYimpl(jMo5773getPositionnOccac))) & 4294967295L)));
            nodeCoordinator = nodeCoordinator.getWrappedBy$ui_release();
        }
    }

    private final void insertOrUpdate(LayoutNode layoutNode, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int semanticsId = layoutNode.getSemanticsId();
        if (!z10) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            if (!this.rects.move(semanticsId, i14, i15, i16, i17)) {
            }
            invalidate();
        }
        i14 = i10;
        i15 = i11;
        i16 = i12;
        i17 = i13;
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        this.rects.insert(semanticsId, i14, i15, i16, i17, parent$ui_release != null ? parent$ui_release.getSemanticsId() : -1, layoutNode.getNodes$ui_release().m5812hasH91voCI$ui_release(NodeKind.m5856constructorimpl(1024)), layoutNode.getNodes$ui_release().m5812hasH91voCI$ui_release(NodeKind.m5856constructorimpl(16)));
        invalidate();
    }

    private final void insertOrUpdateTransformedNode(LayoutNode layoutNode, boolean z10) {
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        MeasurePassDelegate measurePassDelegate$ui_release = layoutNode.getMeasurePassDelegate$ui_release();
        int measuredWidth = measurePassDelegate$ui_release.getMeasuredWidth();
        int measuredHeight = measurePassDelegate$ui_release.getMeasuredHeight();
        MutableRect mutableRect = this.cachedRect;
        mutableRect.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        boundingRectInRoot(outerCoordinator$ui_release, mutableRect);
        int left = (int) mutableRect.getLeft();
        int top = (int) mutableRect.getTop();
        int right = (int) mutableRect.getRight();
        int bottom = (int) mutableRect.getBottom();
        int semanticsId = layoutNode.getSemanticsId();
        if (z10 || !this.rects.update(semanticsId, left, top, right, bottom)) {
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            this.rects.insert(semanticsId, left, top, right, bottom, parent$ui_release != null ? parent$ui_release.getSemanticsId() : -1, layoutNode.getNodes$ui_release().m5812hasH91voCI$ui_release(NodeKind.m5856constructorimpl(1024)), layoutNode.getNodes$ui_release().m5812hasH91voCI$ui_release(NodeKind.m5856constructorimpl(16)));
        }
        invalidate();
    }

    private final void insertOrUpdateTransformedNodeSubhierarchy(LayoutNode layoutNode) {
        MutableVector<LayoutNode> mutableVector = layoutNode.get_children$ui_release();
        LayoutNode[] layoutNodeArr = mutableVector.content;
        int size = mutableVector.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            LayoutNode layoutNode2 = layoutNodeArr[i10];
            insertOrUpdateTransformedNode(layoutNode2, false);
            insertOrUpdateTransformedNodeSubhierarchy(layoutNode2);
        }
    }

    /* JADX INFO: renamed from: outerToInnerOffset-Bjo55l4, reason: not valid java name */
    private final long m6098outerToInnerOffsetBjo55l4(LayoutNode layoutNode) {
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        long jM6978getZeronOccac = IntOffset.Companion.m6978getZeronOccac();
        for (NodeCoordinator innerCoordinator$ui_release = layoutNode.getInnerCoordinator$ui_release(); innerCoordinator$ui_release != null && innerCoordinator$ui_release != outerCoordinator$ui_release; innerCoordinator$ui_release = innerCoordinator$ui_release.getWrappedBy$ui_release()) {
            long jM6097applyLayerTransformation2IdBmHc = m6097applyLayerTransformation2IdBmHc(innerCoordinator$ui_release, jM6978getZeronOccac);
            IntOffset.Companion companion = IntOffset.Companion;
            if (IntOffset.m6966equalsimpl0(jM6097applyLayerTransformation2IdBmHc, companion.m6977getMaxnOccac())) {
                return companion.m6977getMaxnOccac();
            }
            jM6978getZeronOccac = IntOffset.m6971plusqkQi6aY(jM6097applyLayerTransformation2IdBmHc, innerCoordinator$ui_release.mo5773getPositionnOccac());
        }
        return jM6978getZeronOccac;
    }

    private final void recalculateOffsetFromRoot(LayoutNode layoutNode) {
        long jM5750getOuterToInnerOffsetnOccac$ui_release;
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        IntOffset.Companion companion = IntOffset.Companion;
        long jM6097applyLayerTransformation2IdBmHc = m6097applyLayerTransformation2IdBmHc(outerCoordinator$ui_release, companion.m6978getZeronOccac());
        if (!RectManagerKt.m6104isSetgyyYBs(jM6097applyLayerTransformation2IdBmHc)) {
            layoutNode.m5756setOffsetFromRootgyyYBs$ui_release(companion.m6977getMaxnOccac());
            return;
        }
        long jM6971plusqkQi6aY = IntOffset.m6971plusqkQi6aY(jM6097applyLayerTransformation2IdBmHc, outerCoordinator$ui_release.mo5773getPositionnOccac());
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        if (parent$ui_release != null) {
            if (!RectManagerKt.m6104isSetgyyYBs(parent$ui_release.m5749getOffsetFromRootnOccac$ui_release())) {
                recalculateOffsetFromRoot(parent$ui_release);
            }
            long jM5749getOffsetFromRootnOccac$ui_release = parent$ui_release.m5749getOffsetFromRootnOccac$ui_release();
            if (RectManagerKt.m6104isSetgyyYBs(jM5749getOffsetFromRootnOccac$ui_release)) {
                if (parent$ui_release.getOuterToInnerOffsetDirty$ui_release()) {
                    jM5750getOuterToInnerOffsetnOccac$ui_release = m6098outerToInnerOffsetBjo55l4(parent$ui_release);
                    parent$ui_release.m5757setOuterToInnerOffsetgyyYBs$ui_release(jM5750getOuterToInnerOffsetnOccac$ui_release);
                    parent$ui_release.setOuterToInnerOffsetDirty$ui_release(false);
                } else {
                    jM5750getOuterToInnerOffsetnOccac$ui_release = parent$ui_release.m5750getOuterToInnerOffsetnOccac$ui_release();
                }
                jM6971plusqkQi6aY = !RectManagerKt.m6104isSetgyyYBs(jM5750getOuterToInnerOffsetnOccac$ui_release) ? companion.m6977getMaxnOccac() : IntOffset.m6971plusqkQi6aY(IntOffset.m6971plusqkQi6aY(jM5749getOffsetFromRootnOccac$ui_release, jM5750getOuterToInnerOffsetnOccac$ui_release), jM6971plusqkQi6aY);
            } else {
                jM6971plusqkQi6aY = companion.m6977getMaxnOccac();
            }
        }
        layoutNode.m5756setOffsetFromRootgyyYBs$ui_release(jM6971plusqkQi6aY);
    }

    public final void dispatchCallbacks() {
        long[] jArr;
        long[] jArr2;
        int i10;
        long jCurrentTimeMillis = Actual_androidKt.currentTimeMillis();
        boolean z10 = this.isDirty;
        int i11 = 0;
        boolean z11 = z10 || this.isScreenOrWindowDirty;
        if (z10) {
            this.isDirty = false;
            MutableObjectList<a> mutableObjectList = this.callbacks;
            Object[] objArr = mutableObjectList.content;
            int i12 = mutableObjectList._size;
            for (int i13 = 0; i13 < i12; i13++) {
                ((a) objArr[i13]).invoke();
            }
            RectList rectList = this.rects;
            long[] jArr3 = rectList.items;
            int i14 = rectList.itemsSize;
            for (int i15 = 0; i15 < jArr3.length - 2 && i15 < i14; i15 += 3) {
                long j10 = jArr3[i15 + 2];
                if ((((int) (j10 >> 61)) & 1) != 0) {
                    this.throttledCallbacks.fireOnUpdatedRect(67108863 & ((int) j10), jArr3[i15], jArr3[i15 + 1], jCurrentTimeMillis);
                }
            }
            MutableIntObjectMap<ThrottledCallbacks.Entry> rectChangedMap = this.throttledCallbacks.getRectChangedMap();
            Object[] objArr2 = rectChangedMap.values;
            long[] jArr4 = rectChangedMap.metadata;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i16 = 0;
                while (true) {
                    long j11 = jArr4[i16];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i17 = 8;
                        int i18 = 8 - ((~(i16 - length)) >>> 31);
                        int i19 = i11;
                        while (i19 < i18) {
                            if ((255 & j11) < 128) {
                                ThrottledCallbacks.Entry entry = (ThrottledCallbacks.Entry) objArr2[(i16 << 3) + i19];
                                ThrottledCallbacks.Entry next = entry;
                                while (next != null) {
                                    if (entry.getLastInvokeMillis() == Long.MIN_VALUE) {
                                        i10 = i17;
                                        jArr2 = jArr4;
                                        this.rects.withTopLeftBottomRight(entry.getId(), new RectManager$dispatchCallbacks$3$1(this, entry, jCurrentTimeMillis));
                                    } else {
                                        jArr2 = jArr4;
                                        i10 = i17;
                                    }
                                    next = next.getNext();
                                    i17 = i10;
                                    jArr4 = jArr2;
                                }
                            }
                            int i20 = i17;
                            j11 >>= i20;
                            i19++;
                            i17 = i20;
                            jArr4 = jArr4;
                        }
                        jArr = jArr4;
                        if (i18 != i17) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                    }
                    if (i16 == length) {
                        break;
                    }
                    i16++;
                    jArr4 = jArr;
                    i11 = 0;
                }
            }
            this.rects.clearUpdated();
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            this.throttledCallbacks.fireOnRectChangedEntries(jCurrentTimeMillis);
        }
        if (z11) {
            this.throttledCallbacks.fireGlobalChangeEntries(jCurrentTimeMillis);
        }
        if (this.isFragmented) {
            this.isFragmented = false;
            this.rects.defragment();
        }
        this.throttledCallbacks.triggerDebounced(jCurrentTimeMillis);
    }

    public final RectList getRects() {
        return this.rects;
    }

    public final void invalidate() {
        this.isDirty = true;
    }

    public final void invalidateCallbacksFor(LayoutNode layoutNode) {
        this.isDirty = true;
        this.rects.markUpdated(layoutNode.getSemanticsId());
        scheduleDebounceCallback(true);
    }

    public final boolean isTargetDrawnFirst$ui_release(int i10, int i11) {
        LayoutNode parent$ui_release;
        LayoutNode parent$ui_release2;
        LayoutNode parent$ui_release3 = this.layoutNodes.get(i10);
        if (parent$ui_release3 != null && (parent$ui_release = this.layoutNodes.get(i11)) != null && parent$ui_release3.getDepth$ui_release() != 0 && parent$ui_release.getDepth$ui_release() != 0) {
            while (parent$ui_release3.getDepth$ui_release() > parent$ui_release.getDepth$ui_release()) {
                parent$ui_release3 = parent$ui_release3.getParent$ui_release();
                if (parent$ui_release3 == null) {
                    return false;
                }
            }
            if (parent$ui_release3 == parent$ui_release) {
                return false;
            }
            while (parent$ui_release.getDepth$ui_release() > parent$ui_release3.getDepth$ui_release()) {
                parent$ui_release = parent$ui_release.getParent$ui_release();
                if (parent$ui_release == null) {
                    return false;
                }
            }
            if (parent$ui_release3 == parent$ui_release) {
                return false;
            }
            LayoutNode layoutNode = parent$ui_release;
            LayoutNode layoutNode2 = layoutNode;
            LayoutNode layoutNode3 = parent$ui_release3;
            while (parent$ui_release3 != layoutNode) {
                LayoutNode parent$ui_release4 = parent$ui_release3.getParent$ui_release();
                if (parent$ui_release4 == null || (parent$ui_release2 = layoutNode.getParent$ui_release()) == null) {
                    return false;
                }
                layoutNode3 = parent$ui_release3;
                parent$ui_release3 = parent$ui_release4;
                layoutNode2 = layoutNode;
                layoutNode = parent$ui_release2;
            }
            if (layoutNode3.getMeasurePassDelegate$ui_release().getZIndex$ui_release() == layoutNode2.getMeasurePassDelegate$ui_release().getZIndex$ui_release()) {
                return layoutNode3.getPlaceOrder$ui_release() < layoutNode2.getPlaceOrder$ui_release();
            }
            if (layoutNode3.getMeasurePassDelegate$ui_release().getZIndex$ui_release() < layoutNode2.getMeasurePassDelegate$ui_release().getZIndex$ui_release()) {
                return true;
            }
        }
        return false;
    }

    public final void onLayoutLayerPositionalPropertiesChanged(LayoutNode layoutNode) {
        if (ComposeUiFlags.isRectTrackingEnabled) {
            long jM6098outerToInnerOffsetBjo55l4 = m6098outerToInnerOffsetBjo55l4(layoutNode);
            if (!RectManagerKt.m6104isSetgyyYBs(jM6098outerToInnerOffsetBjo55l4)) {
                insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
                return;
            }
            layoutNode.m5757setOuterToInnerOffsetgyyYBs$ui_release(jM6098outerToInnerOffsetBjo55l4);
            layoutNode.setOuterToInnerOffsetDirty$ui_release(false);
            MutableVector<LayoutNode> mutableVector = layoutNode.get_children$ui_release();
            LayoutNode[] layoutNodeArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i10 = 0; i10 < size; i10++) {
                onLayoutPositionChanged(layoutNodeArr[i10], false);
            }
            invalidateCallbacksFor(layoutNode);
        }
    }

    public final void onLayoutPositionChanged(LayoutNode layoutNode, boolean z10) {
        if (ComposeUiFlags.isRectTrackingEnabled) {
            MeasurePassDelegate measurePassDelegate$ui_release = layoutNode.getMeasurePassDelegate$ui_release();
            int measuredWidth = measurePassDelegate$ui_release.getMeasuredWidth();
            int measuredHeight = measurePassDelegate$ui_release.getMeasuredHeight();
            long jM5749getOffsetFromRootnOccac$ui_release = layoutNode.m5749getOffsetFromRootnOccac$ui_release();
            long jM5748getLastSizeYbymL2g$ui_release = layoutNode.m5748getLastSizeYbymL2g$ui_release();
            int i10 = (int) (jM5748getLastSizeYbymL2g$ui_release >> 32);
            int i11 = (int) (jM5748getLastSizeYbymL2g$ui_release & 4294967295L);
            recalculateOffsetFromRoot(layoutNode);
            long jM5749getOffsetFromRootnOccac$ui_release2 = layoutNode.m5749getOffsetFromRootnOccac$ui_release();
            if (!RectManagerKt.m6104isSetgyyYBs(jM5749getOffsetFromRootnOccac$ui_release2)) {
                insertOrUpdateTransformedNode(layoutNode, z10);
                return;
            }
            layoutNode.m5755setLastSizeozmzZPI$ui_release(IntSize.m7005constructorimpl((((long) measuredWidth) << 32) | (4294967295L & ((long) measuredHeight))));
            int iM6967getXimpl = IntOffset.m6967getXimpl(jM5749getOffsetFromRootnOccac$ui_release2);
            int iM6968getYimpl = IntOffset.m6968getYimpl(jM5749getOffsetFromRootnOccac$ui_release2);
            int i12 = iM6967getXimpl + measuredWidth;
            int i13 = iM6968getYimpl + measuredHeight;
            if (!z10 && IntOffset.m6966equalsimpl0(jM5749getOffsetFromRootnOccac$ui_release2, jM5749getOffsetFromRootnOccac$ui_release) && i10 == measuredWidth && i11 == measuredHeight) {
                return;
            }
            insertOrUpdate(layoutNode, z10, iM6967getXimpl, iM6968getYimpl, i12, i13);
        }
    }

    public final Object registerOnChangedCallback(a aVar) {
        this.callbacks.add(aVar);
        return aVar;
    }

    public final DelegatableNode.RegistrationHandle registerOnGlobalLayoutCallback(int i10, long j10, long j11, DelegatableNode delegatableNode, c cVar) {
        return this.throttledCallbacks.registerOnGlobalChange(i10, j10, j11, delegatableNode, cVar);
    }

    public final DelegatableNode.RegistrationHandle registerOnRectChangedCallback(int i10, long j10, long j11, DelegatableNode delegatableNode, c cVar) {
        DelegatableNode.RegistrationHandle registrationHandleRegisterOnRectChanged = this.throttledCallbacks.registerOnRectChanged(i10, j10, j11, delegatableNode, cVar);
        invalidate();
        scheduleDebounceCallback(true);
        return registrationHandleRegisterOnRectChanged;
    }

    public final void remove(LayoutNode layoutNode) {
        this.rects.remove(layoutNode.getSemanticsId());
        invalidate();
        this.isFragmented = true;
    }

    public final void scheduleDebounceCallback(boolean z10) {
        boolean z11 = (z10 && this.dispatchToken == null) ? false : true;
        long minDebounceDeadline = this.throttledCallbacks.getMinDebounceDeadline();
        if (minDebounceDeadline >= 0 || !z11) {
            if (this.scheduledDispatchDeadline == minDebounceDeadline && z11) {
                return;
            }
            Object obj = this.dispatchToken;
            if (obj != null) {
                Actual_androidKt.removePost(obj);
            }
            long jCurrentTimeMillis = Actual_androidKt.currentTimeMillis();
            long jMax = Math.max(minDebounceDeadline, ((long) 16) + jCurrentTimeMillis);
            this.scheduledDispatchDeadline = jMax;
            this.dispatchToken = Actual_androidKt.postDelayed(jMax - jCurrentTimeMillis, this.dispatchLambda);
        }
    }

    public final void unregisterOnChangedCallback(Object obj) {
        if ((p0.e(0, obj) ? (a) obj : null) == null) {
            return;
        }
        this.callbacks.remove(obj);
    }

    public final void updateFlagsFor(LayoutNode layoutNode, boolean z10, boolean z11) {
        if (layoutNode.isAttached()) {
            this.rects.updateFlagsFor(layoutNode.getSemanticsId(), z10, z11);
        }
    }

    /* JADX INFO: renamed from: updateOffsets-gTq6Wqs, reason: not valid java name */
    public final void m6099updateOffsetsgTq6Wqs(long j10, long j11, float[] fArr, int i10, int i11) {
        int iM6103analyzeComponents58bKbWc = RectManagerKt.m6103analyzeComponents58bKbWc(fArr);
        ThrottledCallbacks throttledCallbacks = this.throttledCallbacks;
        if ((iM6103analyzeComponents58bKbWc & 2) != 0) {
            fArr = null;
        }
        this.isScreenOrWindowDirty = throttledCallbacks.m6117updateOffsetsLDcG7Xg(j10, j11, fArr, i10, i11) || this.isScreenOrWindowDirty;
    }

    public RectManager(IntObjectMap<LayoutNode> intObjectMap) {
        this.layoutNodes = intObjectMap;
        this.rects = new RectList();
        this.throttledCallbacks = new ThrottledCallbacks();
        this.callbacks = new MutableObjectList<>(0, 1, null);
        this.scheduledDispatchDeadline = -1L;
        this.dispatchLambda = new RectManager$dispatchLambda$1(this);
        this.cachedRect = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public /* synthetic */ RectManager(IntObjectMap intObjectMap, int i10, k kVar) {
        this((i10 & 1) != 0 ? IntObjectMapKt.intObjectMapOf() : intObjectMap);
    }
}
