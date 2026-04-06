package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LazyStaggeredGridMeasuredItem implements LazyStaggeredGridItemInfo, LazyLayoutMeasuredItem {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final LazyLayoutItemAnimator<LazyStaggeredGridMeasuredItem> animator;
    private final int beforeContentPadding;
    private final long constraints;
    private final Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private boolean isVisible;
    private final Object key;
    private final int lane;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final List<Placeable> placeables;
    private final long size;
    private final int span;

    public /* synthetic */ LazyStaggeredGridMeasuredItem(int i10, Object obj, List list, boolean z10, int i11, int i12, int i13, int i14, int i15, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j10, k kVar) {
        this(i10, obj, list, z10, i11, i12, i13, i14, i15, obj2, lazyLayoutItemAnimator, j10);
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m911copy4Tuh3kE(long j10, c cVar) {
        int iM6967getXimpl = isVertical() ? IntOffset.m6967getXimpl(j10) : ((Number) cVar.invoke(Integer.valueOf(IntOffset.m6967getXimpl(j10)))).intValue();
        boolean zIsVertical = isVertical();
        int iM6968getYimpl = IntOffset.m6968getYimpl(j10);
        if (zIsVertical) {
            iM6968getYimpl = ((Number) cVar.invoke(Integer.valueOf(iM6968getYimpl))).intValue();
        }
        return IntOffsetKt.IntOffset(iM6967getXimpl, iM6968getYimpl);
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m912getMainAxisgyyYBs(long j10) {
        return isVertical() ? IntOffset.m6968getYimpl(j10) : IntOffset.m6967getXimpl(j10);
    }

    public final void applyScrollDelta(int i10) {
        if (getNonScrollableItem()) {
            return;
        }
        long jMo894getOffsetnOccac = mo894getOffsetnOccac();
        int iM6967getXimpl = isVertical() ? IntOffset.m6967getXimpl(jMo894getOffsetnOccac) : IntOffset.m6967getXimpl(jMo894getOffsetnOccac) + i10;
        boolean zIsVertical = isVertical();
        int iM6968getYimpl = IntOffset.m6968getYimpl(jMo894getOffsetnOccac);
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

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    /* JADX INFO: renamed from: getConstraints-msEJaDk */
    public long mo804getConstraintsmsEJaDk() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    public Object getContentType() {
        return this.contentType;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public Object getKey() {
        return this.key;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public int getLane() {
        return this.lane;
    }

    public final int getMainAxisOffset() {
        return !isVertical() ? IntOffset.m6967getXimpl(mo894getOffsetnOccac()) : IntOffset.m6968getYimpl(mo894getOffsetnOccac());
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
        return mo894getOffsetnOccac();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: getOffset-nOcc-ac */
    public long mo894getOffsetnOccac() {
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

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public long mo895getSizeYbymL2g() {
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

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void place(Placeable.PlacementScope placementScope, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        GraphicsLayer layer;
        Placeable.PlacementScope placementScope2;
        int iM6967getXimpl;
        int iM6968getYimpl;
        if (this.mainAxisLayoutSize == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List<Placeable> list = this.placeables;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            Placeable placeable = list.get(i10);
            int height = this.minMainAxisOffset - (isVertical() ? placeable.getHeight() : placeable.getWidth());
            int i11 = this.maxMainAxisOffset;
            long jMo894getOffsetnOccac = mo894getOffsetnOccac();
            LazyLayoutItemAnimation animation = this.animator.getAnimation(getKey(), i10);
            if (animation != null) {
                long jM6971plusqkQi6aY = IntOffset.m6971plusqkQi6aY(jMo894getOffsetnOccac, animation.m852getPlacementDeltanOccac());
                if ((m912getMainAxisgyyYBs(jMo894getOffsetnOccac) <= height && m912getMainAxisgyyYBs(jM6971plusqkQi6aY) <= height) || (m912getMainAxisgyyYBs(jMo894getOffsetnOccac) >= i11 && m912getMainAxisgyyYBs(jM6971plusqkQi6aY) >= i11)) {
                    animation.cancelPlacementAnimation();
                }
                layer = animation.getLayer();
                jMo894getOffsetnOccac = jM6971plusqkQi6aY;
            } else {
                layer = null;
            }
            if (lazyStaggeredGridMeasureContext.getReverseLayout()) {
                if (isVertical()) {
                    iM6967getXimpl = IntOffset.m6967getXimpl(jMo894getOffsetnOccac);
                } else {
                    iM6967getXimpl = (this.mainAxisLayoutSize - IntOffset.m6967getXimpl(jMo894getOffsetnOccac)) - (isVertical() ? placeable.getHeight() : placeable.getWidth());
                }
                if (isVertical()) {
                    iM6968getYimpl = (this.mainAxisLayoutSize - IntOffset.m6968getYimpl(jMo894getOffsetnOccac)) - (isVertical() ? placeable.getHeight() : placeable.getWidth());
                } else {
                    iM6968getYimpl = IntOffset.m6968getYimpl(jMo894getOffsetnOccac);
                }
                jMo894getOffsetnOccac = IntOffsetKt.IntOffset(iM6967getXimpl, iM6968getYimpl);
            }
            long jM6971plusqkQi6aY2 = IntOffset.m6971plusqkQi6aY(jMo894getOffsetnOccac, lazyStaggeredGridMeasureContext.m899getContentOffsetnOccac());
            if (animation != null) {
                animation.m854setFinalOffsetgyyYBs(jM6971plusqkQi6aY2);
            }
            if (layer != null) {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m5614placeRelativeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, layer, 0.0f, 4, (Object) null);
            } else {
                placementScope2 = placementScope;
                Placeable.PlacementScope.m5613placeRelativeWithLayeraW9wM$default(placementScope2, placeable, jM6971plusqkQi6aY2, 0.0f, (c) null, 6, (Object) null);
            }
            i10++;
            placementScope = placementScope2;
        }
    }

    public final void position(int i10, int i11, int i12) {
        this.mainAxisLayoutSize = i12;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = i12 + this.afterContentPadding;
        this.offset = isVertical() ? IntOffsetKt.IntOffset(i11, i10) : IntOffsetKt.IntOffset(i10, i11);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void setNonScrollableItem(boolean z10) {
        this.nonScrollableItem = z10;
    }

    public final void setVisible(boolean z10) {
        this.isVisible = z10;
    }

    public String toString() {
        return super.toString();
    }

    public final void updateMainAxisLayoutSize(int i10) {
        this.mainAxisLayoutSize = i10;
        this.maxMainAxisOffset = i10 + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LazyStaggeredGridMeasuredItem(int i10, Object obj, List<? extends Placeable> list, boolean z10, int i11, int i12, int i13, int i14, int i15, Object obj2, LazyLayoutItemAnimator<LazyStaggeredGridMeasuredItem> lazyLayoutItemAnimator, long j10) {
        Integer numValueOf;
        this.index = i10;
        this.key = obj;
        this.placeables = list;
        this.isVertical = z10;
        this.lane = i12;
        this.span = i13;
        this.beforeContentPadding = i14;
        this.afterContentPadding = i15;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j10;
        int i16 = 1;
        this.isVisible = true;
        Integer num = null;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            Placeable placeable = (Placeable) list.get(0);
            numValueOf = Integer.valueOf(isVertical() ? placeable.getHeight() : placeable.getWidth());
            int iH = d0.h(list);
            if (1 <= iH) {
                int i17 = 1;
                while (true) {
                    Placeable placeable2 = (Placeable) list.get(i17);
                    Integer numValueOf2 = Integer.valueOf(isVertical() ? placeable2.getHeight() : placeable2.getWidth());
                    numValueOf = numValueOf2.compareTo(numValueOf) > 0 ? numValueOf2 : numValueOf;
                    if (i17 == iH) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        this.mainAxisSize = iIntValue;
        int i18 = iIntValue + i11;
        this.mainAxisSizeWithSpacings = i18 < 0 ? 0 : i18;
        List<Placeable> list2 = this.placeables;
        if (!list2.isEmpty()) {
            Placeable placeable3 = list2.get(0);
            Integer numValueOf3 = Integer.valueOf(isVertical() ? placeable3.getWidth() : placeable3.getHeight());
            int iH2 = d0.h(list2);
            if (1 <= iH2) {
                while (true) {
                    Placeable placeable4 = list2.get(i16);
                    Integer numValueOf4 = Integer.valueOf(isVertical() ? placeable4.getWidth() : placeable4.getHeight());
                    numValueOf3 = numValueOf4.compareTo(numValueOf3) > 0 ? numValueOf4 : numValueOf3;
                    if (i16 == iH2) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            num = numValueOf3;
        }
        int iIntValue2 = num != null ? num.intValue() : 0;
        this.crossAxisSize = iIntValue2;
        this.mainAxisLayoutSize = -1;
        this.size = isVertical() ? IntSizeKt.IntSize(iIntValue2, this.mainAxisSize) : IntSizeKt.IntSize(this.mainAxisSize, iIntValue2);
        this.offset = IntOffset.Companion.m6978getZeronOccac();
    }

    private final int getMainAxisSize(Placeable placeable) {
        return isVertical() ? placeable.getHeight() : placeable.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem
    public void position(int i10, int i11, int i12, int i13) {
        if (isVertical()) {
            i12 = i13;
        }
        position(i10, i11, i12);
    }
}
