package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LazyGridMeasuredItem implements LazyGridItemInfo, LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final LazyLayoutItemAnimator<LazyGridMeasuredItem> animator;
    private final int beforeContentPadding;
    private int column;
    private final long constraints;
    private final Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private final Object key;
    private final int lane;
    private final LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final List<Placeable> placeables;
    private final boolean reverseLayout;
    private int row;
    private final long size;
    private final int span;
    private final long visualOffset;

    public /* synthetic */ LazyGridMeasuredItem(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, LayoutDirection layoutDirection, int i13, int i14, List list, long j10, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j11, int i15, int i16, k kVar) {
        this(i10, obj, z10, i11, i12, z11, layoutDirection, i13, i14, list, j10, obj2, lazyLayoutItemAnimator, j11, i15, i16);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m835copy4Tuh3kE(long j10, c cVar) {
        int iM6967getXimpl = isVertical() ? IntOffset.m6967getXimpl(j10) : ((Number) cVar.invoke(Integer.valueOf(IntOffset.m6967getXimpl(j10)))).intValue();
        boolean zIsVertical = isVertical();
        int iM6968getYimpl = IntOffset.m6968getYimpl(j10);
        if (zIsVertical) {
            iM6968getYimpl = ((Number) cVar.invoke(Integer.valueOf(iM6968getYimpl))).intValue();
        }
        return IntOffsetKt.IntOffset(iM6967getXimpl, iM6968getYimpl);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m836getMainAxisgyyYBs(long j10) {
        return isVertical() ? IntOffset.m6968getYimpl(j10) : IntOffset.m6967getXimpl(j10);
    }

    public final void applyScrollDelta(int i10) {
        if (getNonScrollableItem()) {
            return;
        }
        long jMo829getOffsetnOccac = mo829getOffsetnOccac();
        int iM6967getXimpl = isVertical() ? IntOffset.m6967getXimpl(jMo829getOffsetnOccac) : IntOffset.m6967getXimpl(jMo829getOffsetnOccac) + i10;
        boolean zIsVertical = isVertical();
        int iM6968getYimpl = IntOffset.m6968getYimpl(jMo829getOffsetnOccac);
        if (zIsVertical) {
            iM6968getYimpl += i10;
        }
        this.offset = IntOffsetKt.IntOffset(iM6967getXimpl, iM6968getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i11 = 0; i11 < placeablesCount; i11++) {
            LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i11);
            if (animation != null) {
                long jM853getRawOffsetnOccac = animation.m853getRawOffsetnOccac();
                int iM6967getXimpl2 = isVertical() ? IntOffset.m6967getXimpl(jM853getRawOffsetnOccac) : Integer.valueOf(IntOffset.m6967getXimpl(jM853getRawOffsetnOccac) + i10).intValue();
                boolean zIsVertical2 = isVertical();
                int iM6968getYimpl2 = IntOffset.m6968getYimpl(jM853getRawOffsetnOccac);
                if (zIsVertical2) {
                    iM6968getYimpl2 += i10;
                }
                animation.m856setRawOffsetgyyYBs(IntOffsetKt.IntOffset(iM6967getXimpl2, iM6968getYimpl2));
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo804getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return this.lane;
    }

    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getOffset-Bjo55l4 */
    public long mo805getOffsetBjo55l4(int i10) {
        return mo829getOffsetnOccac();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo829getOffsetnOccac() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getParentData(int i10) {
        return this.placeables.get(i10).getParentData();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getPlaceablesCount() {
        return this.placeables.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getRow() {
        return this.row;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo830getSizeYbymL2g() {
        return this.size;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getSpan() {
        return this.span;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public boolean isVertical() {
        return this.isVertical;
    }

    public final void place(Placeable.PlacementScope placementScope) {
        GraphicsLayer layer;
        Placeable.PlacementScope placementScope2;
        int iM6967getXimpl;
        int iM6968getYimpl;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int placeablesCount = getPlaceablesCount();
        int i10 = 0;
        while (i10 < placeablesCount) {
            Placeable placeable = this.placeables.get(i10);
            int mainAxisSize = this.minMainAxisOffset - getMainAxisSize(placeable);
            int i11 = this.maxMainAxisOffset;
            long jMo829getOffsetnOccac = mo829getOffsetnOccac();
            LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i10);
            if (animation != null) {
                long jM6971plusqkQi6aY = IntOffset.m6971plusqkQi6aY(jMo829getOffsetnOccac, animation.m852getPlacementDeltanOccac());
                if ((m836getMainAxisgyyYBs(jMo829getOffsetnOccac) <= mainAxisSize && m836getMainAxisgyyYBs(jM6971plusqkQi6aY) <= mainAxisSize) || (m836getMainAxisgyyYBs(jMo829getOffsetnOccac) >= i11 && m836getMainAxisgyyYBs(jM6971plusqkQi6aY) >= i11)) {
                    animation.cancelPlacementAnimation();
                }
                layer = animation.getLayer();
                jMo829getOffsetnOccac = jM6971plusqkQi6aY;
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (isVertical()) {
                    iM6967getXimpl = IntOffset.m6967getXimpl(jMo829getOffsetnOccac);
                } else {
                    iM6967getXimpl = (this.mainAxisLayoutSize - IntOffset.m6967getXimpl(jMo829getOffsetnOccac)) - getMainAxisSize(placeable);
                }
                if (isVertical()) {
                    iM6968getYimpl = (this.mainAxisLayoutSize - IntOffset.m6968getYimpl(jMo829getOffsetnOccac)) - getMainAxisSize(placeable);
                } else {
                    iM6968getYimpl = IntOffset.m6968getYimpl(jMo829getOffsetnOccac);
                }
                jMo829getOffsetnOccac = IntOffsetKt.IntOffset(iM6967getXimpl, iM6968getYimpl);
            }
            long jM6971plusqkQi6aY2 = IntOffset.m6971plusqkQi6aY(jMo829getOffsetnOccac, this.visualOffset);
            if (animation != null) {
                animation.m854setFinalOffsetgyyYBs(jM6971plusqkQi6aY2);
            }
            if (!isVertical()) {
                placementScope2 = placementScope;
                GraphicsLayer graphicsLayer = layer;
                if (graphicsLayer != null) {
                    Placeable.PlacementScope.m5614placeRelativeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, graphicsLayer, 0.0f, 4, (Object) null);
                } else {
                    Placeable.PlacementScope.m5613placeRelativeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, 0.0f, (c) null, 6, (Object) null);
                }
            } else if (layer != null) {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m5616placeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, layer, 0.0f, 4, (Object) null);
            } else {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m5615placeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, 0.0f, (c) null, 6, (Object) null);
            }
            i10++;
            placementScope = placementScope2;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int i10, int i11, int i12, int i13) {
        position(i10, i11, i12, i13, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean z10) {
        this.nonScrollableItem = z10;
    }

    public final void updateMainAxisLayoutSize(int i10) {
        this.mainAxisLayoutSize = i10;
        this.maxMainAxisOffset = i10 + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LazyGridMeasuredItem(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, LayoutDirection layoutDirection, int i13, int i14, List<? extends Placeable> list, long j10, Object obj2, LazyLayoutItemAnimator<LazyGridMeasuredItem> lazyLayoutItemAnimator, long j11, int i15, int i16) {
        this.index = i10;
        this.key = obj;
        this.isVertical = z10;
        this.crossAxisSize = i11;
        this.reverseLayout = z11;
        this.layoutDirection = layoutDirection;
        this.beforeContentPadding = i13;
        this.afterContentPadding = i14;
        this.placeables = list;
        this.visualOffset = j10;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j11;
        this.lane = i15;
        this.span = i16;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i17 = 0; i17 < size; i17++) {
            Placeable placeable = (Placeable) list.get(i17);
            iMax = Math.max(iMax, isVertical() ? placeable.getHeight() : placeable.getWidth());
        }
        this.mainAxisSize = iMax;
        int i18 = i12 + iMax;
        this.mainAxisSizeWithSpacings = i18 >= 0 ? i18 : 0;
        this.size = isVertical() ? IntSizeKt.IntSize(this.crossAxisSize, iMax) : IntSizeKt.IntSize(iMax, this.crossAxisSize);
        this.offset = IntOffset.Companion.m6978getZeronOccac();
        this.row = -1;
        this.column = -1;
    }

    private final int getMainAxisSize(Placeable placeable) {
        return isVertical() ? placeable.getHeight() : placeable.getWidth();
    }

    public final void position(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.mainAxisLayoutSize = isVertical() ? i13 : i12;
        if (!isVertical()) {
            i12 = i13;
        }
        if (isVertical() && this.layoutDirection == LayoutDirection.Rtl) {
            i11 = (i12 - i11) - this.crossAxisSize;
        }
        this.offset = isVertical() ? IntOffsetKt.IntOffset(i11, i10) : IntOffsetKt.IntOffset(i10, i11);
        this.row = i14;
        this.column = i15;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }
}
