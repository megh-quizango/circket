package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.foundation.layout.FlowLayoutOverflow;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class FlowLayoutBuildingBlocks {
    public static final int $stable = 8;
    private final long constraints;
    private final int crossAxisSpacing;
    private final int mainAxisSpacing;
    private final int maxItemsInMainAxis;
    private final int maxLines;
    private final FlowLayoutOverflowState overflow;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 0)
    public static final class WrapEllipsisInfo {
        public static final int $stable = 8;
        private final Measurable ellipsis;
        private final long ellipsisSize;
        private boolean placeEllipsisOnLastContentLine;
        private final Placeable placeable;

        public /* synthetic */ WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j10, boolean z10, k kVar) {
            this(measurable, placeable, j10, z10);
        }

        public final Measurable getEllipsis() {
            return this.ellipsis;
        }

        /* JADX INFO: renamed from: getEllipsisSize-OO21N7I, reason: not valid java name */
        public final long m617getEllipsisSizeOO21N7I() {
            return this.ellipsisSize;
        }

        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.placeEllipsisOnLastContentLine;
        }

        public final Placeable getPlaceable() {
            return this.placeable;
        }

        public final void setPlaceEllipsisOnLastContentLine(boolean z10) {
            this.placeEllipsisOnLastContentLine = z10;
        }

        private WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j10, boolean z10) {
            this.ellipsis = measurable;
            this.placeable = placeable;
            this.ellipsisSize = j10;
            this.placeEllipsisOnLastContentLine = z10;
        }

        public /* synthetic */ WrapEllipsisInfo(Measurable measurable, Placeable placeable, long j10, boolean z10, int i10, k kVar) {
            this(measurable, placeable, j10, (i10 & 8) != 0 ? true : z10, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    public static final class WrapInfo {
        public static final int $stable = 0;
        private final boolean isLastItemInContainer;
        private final boolean isLastItemInLine;

        /* JADX WARN: Illegal instructions before constructor call */
        public WrapInfo() {
            boolean z10 = false;
            this(z10, z10, 3, null);
        }

        public final boolean isLastItemInContainer() {
            return this.isLastItemInContainer;
        }

        public final boolean isLastItemInLine() {
            return this.isLastItemInLine;
        }

        public WrapInfo(boolean z10, boolean z11) {
            this.isLastItemInLine = z10;
            this.isLastItemInContainer = z11;
        }

        public /* synthetic */ WrapInfo(boolean z10, boolean z11, int i10, k kVar) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
        }
    }

    public /* synthetic */ FlowLayoutBuildingBlocks(int i10, FlowLayoutOverflowState flowLayoutOverflowState, long j10, int i11, int i12, int i13, k kVar) {
        this(i10, flowLayoutOverflowState, j10, i11, i12, i13);
    }

    public final WrapEllipsisInfo getWrapEllipsisInfo(WrapInfo wrapInfo, boolean z10, int i10, int i11, int i12, int i13) {
        WrapEllipsisInfo wrapEllipsisInfoEllipsisInfo$foundation_layout_release;
        if (!wrapInfo.isLastItemInContainer() || (wrapEllipsisInfoEllipsisInfo$foundation_layout_release = this.overflow.ellipsisInfo$foundation_layout_release(z10, i10, i11)) == null) {
            return null;
        }
        wrapEllipsisInfoEllipsisInfo$foundation_layout_release.setPlaceEllipsisOnLastContentLine(i10 >= 0 && (i13 == 0 || (i12 - IntIntPair.m20getFirstimpl(wrapEllipsisInfoEllipsisInfo$foundation_layout_release.m617getEllipsisSizeOO21N7I()) >= 0 && i13 < this.maxItemsInMainAxis)));
        return wrapEllipsisInfoEllipsisInfo$foundation_layout_release;
    }

    /* JADX INFO: renamed from: getWrapInfo-OpUlnko, reason: not valid java name */
    public final WrapInfo m616getWrapInfoOpUlnko(boolean z10, int i10, long j10, IntIntPair intIntPair, int i11, int i12, int i13, boolean z11, boolean z12) {
        int i14 = i12 + i13;
        if (intIntPair == null) {
            return new WrapInfo(true, true);
        }
        if (this.overflow.getType$foundation_layout_release() != FlowLayoutOverflow.OverflowType.Visible && (i11 >= this.maxLines || IntIntPair.m21getSecondimpl(j10) - IntIntPair.m21getSecondimpl(intIntPair.m24unboximpl()) < 0)) {
            return new WrapInfo(true, true);
        }
        if (i10 != 0 && (i10 >= this.maxItemsInMainAxis || IntIntPair.m20getFirstimpl(j10) - IntIntPair.m20getFirstimpl(intIntPair.m24unboximpl()) < 0)) {
            return z11 ? new WrapInfo(true, true) : new WrapInfo(true, m616getWrapInfoOpUlnko(z10, 0, IntIntPair.m16constructorimpl(Constraints.m6792getMaxWidthimpl(this.constraints), (IntIntPair.m21getSecondimpl(j10) - this.crossAxisSpacing) - i13), IntIntPair.m13boximpl(IntIntPair.m16constructorimpl(IntIntPair.m20getFirstimpl(intIntPair.m24unboximpl()) - this.mainAxisSpacing, IntIntPair.m21getSecondimpl(intIntPair.m24unboximpl()))), i11 + 1, i14, 0, true, false).isLastItemInContainer());
        }
        int iMax = Math.max(i13, IntIntPair.m21getSecondimpl(intIntPair.m24unboximpl())) + i12;
        IntIntPair intIntPairM621ellipsisSizeF35zmw$foundation_layout_release = z12 ? null : this.overflow.m621ellipsisSizeF35zmw$foundation_layout_release(z10, i11, iMax);
        if (intIntPairM621ellipsisSizeF35zmw$foundation_layout_release != null) {
            intIntPairM621ellipsisSizeF35zmw$foundation_layout_release.m24unboximpl();
            if (i10 + 1 >= this.maxItemsInMainAxis || ((IntIntPair.m20getFirstimpl(j10) - IntIntPair.m20getFirstimpl(intIntPair.m24unboximpl())) - this.mainAxisSpacing) - IntIntPair.m20getFirstimpl(intIntPairM621ellipsisSizeF35zmw$foundation_layout_release.m24unboximpl()) < 0) {
                if (z12) {
                    return new WrapInfo(true, true);
                }
                WrapInfo wrapInfoM616getWrapInfoOpUlnko = m616getWrapInfoOpUlnko(false, 0, IntIntPair.m16constructorimpl(Constraints.m6792getMaxWidthimpl(this.constraints), (IntIntPair.m21getSecondimpl(j10) - this.crossAxisSpacing) - Math.max(i13, IntIntPair.m21getSecondimpl(intIntPair.m24unboximpl()))), intIntPairM621ellipsisSizeF35zmw$foundation_layout_release, i11 + 1, iMax, 0, true, true);
                return new WrapInfo(wrapInfoM616getWrapInfoOpUlnko.isLastItemInContainer(), wrapInfoM616getWrapInfoOpUlnko.isLastItemInContainer());
            }
        }
        return new WrapInfo(false, false);
    }

    private FlowLayoutBuildingBlocks(int i10, FlowLayoutOverflowState flowLayoutOverflowState, long j10, int i11, int i12, int i13) {
        this.maxItemsInMainAxis = i10;
        this.overflow = flowLayoutOverflowState;
        this.constraints = j10;
        this.maxLines = i11;
        this.mainAxisSpacing = i12;
        this.crossAxisSpacing = i13;
    }
}
