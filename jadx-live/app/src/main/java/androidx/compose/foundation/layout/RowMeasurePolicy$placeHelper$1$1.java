package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RowMeasurePolicy$placeHelper$1$1 extends t implements c {
    final /* synthetic */ int $beforeCrossAxisAlignmentLine;
    final /* synthetic */ int $crossAxisLayoutSize;
    final /* synthetic */ int[] $mainAxisPositions;
    final /* synthetic */ Placeable[] $placeables;
    final /* synthetic */ RowMeasurePolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RowMeasurePolicy$placeHelper$1$1(Placeable[] placeableArr, RowMeasurePolicy rowMeasurePolicy, int i10, int i11, int[] iArr) {
        super(1);
        this.$placeables = placeableArr;
        this.this$0 = rowMeasurePolicy;
        this.$crossAxisLayoutSize = i10;
        this.$beforeCrossAxisAlignmentLine = i11;
        this.$mainAxisPositions = iArr;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        Placeable[] placeableArr = this.$placeables;
        RowMeasurePolicy rowMeasurePolicy = this.this$0;
        int i10 = this.$crossAxisLayoutSize;
        int i11 = this.$beforeCrossAxisAlignmentLine;
        int[] iArr = this.$mainAxisPositions;
        int length = placeableArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            Placeable placeable = placeableArr[i12];
            s.d(placeable);
            Placeable.PlacementScope.place$default(placementScope, placeable, iArr[i13], rowMeasurePolicy.getCrossAxisPosition(placeable, RowColumnImplKt.getRowColumnParentData(placeable), i10, i11), 0.0f, 4, null);
            i12++;
            i13++;
        }
    }
}
