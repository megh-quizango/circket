package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLineMeasurePolicy$placeHelper$1$1 extends t implements c {
    final /* synthetic */ int $beforeCrossAxisAlignmentLine;
    final /* synthetic */ int $crossAxisLayoutSize;
    final /* synthetic */ int[] $crossAxisOffset;
    final /* synthetic */ int $currentLineIndex;
    final /* synthetic */ int $endIndex;
    final /* synthetic */ int[] $mainAxisPositions;
    final /* synthetic */ Placeable[] $placeables;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ MeasureScope $this_with;
    final /* synthetic */ FlowLineMeasurePolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLineMeasurePolicy$placeHelper$1$1(int[] iArr, int i10, int i11, int i12, Placeable[] placeableArr, FlowLineMeasurePolicy flowLineMeasurePolicy, int i13, MeasureScope measureScope, int i14, int[] iArr2) {
        super(1);
        this.$crossAxisOffset = iArr;
        this.$currentLineIndex = i10;
        this.$startIndex = i11;
        this.$endIndex = i12;
        this.$placeables = placeableArr;
        this.this$0 = flowLineMeasurePolicy;
        this.$crossAxisLayoutSize = i13;
        this.$this_with = measureScope;
        this.$beforeCrossAxisAlignmentLine = i14;
        this.$mainAxisPositions = iArr2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope placementScope2;
        int[] iArr = this.$crossAxisOffset;
        int i10 = iArr != null ? iArr[this.$currentLineIndex] : 0;
        int i11 = this.$startIndex;
        while (i11 < this.$endIndex) {
            Placeable placeable = this.$placeables[i11];
            s.d(placeable);
            int crossAxisPosition = this.this$0.getCrossAxisPosition(placeable, RowColumnImplKt.getRowColumnParentData(placeable), this.$crossAxisLayoutSize, this.$this_with.getLayoutDirection(), this.$beforeCrossAxisAlignmentLine) + i10;
            if (this.this$0.isHorizontal()) {
                placementScope2 = placementScope;
                Placeable.PlacementScope.place$default(placementScope2, placeable, this.$mainAxisPositions[i11 - this.$startIndex], crossAxisPosition, 0.0f, 4, null);
            } else {
                placementScope2 = placementScope;
                Placeable.PlacementScope.place$default(placementScope2, placeable, crossAxisPosition, this.$mainAxisPositions[i11 - this.$startIndex], 0.0f, 4, null);
            }
            i11++;
            placementScope = placementScope2;
        }
    }
}
