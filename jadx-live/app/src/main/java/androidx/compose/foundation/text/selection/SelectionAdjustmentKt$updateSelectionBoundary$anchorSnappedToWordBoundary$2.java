package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import d9.l;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2 extends t implements s9.a {
    final /* synthetic */ l $currentRawLine$delegate;
    final /* synthetic */ int $currentRawOffset;
    final /* synthetic */ SelectableInfo $info;
    final /* synthetic */ int $otherRawOffset;
    final /* synthetic */ SelectionLayout $this_updateSelectionBoundary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2(SelectableInfo selectableInfo, int i10, int i11, SelectionLayout selectionLayout, l lVar) {
        super(0);
        this.$info = selectableInfo;
        this.$currentRawOffset = i10;
        this.$otherRawOffset = i11;
        this.$this_updateSelectionBoundary = selectionLayout;
        this.$currentRawLine$delegate = lVar;
    }

    @Override // s9.a
    public final Selection.AnchorInfo invoke() {
        return SelectionAdjustmentKt.snapToWordBoundary(this.$info, SelectionAdjustmentKt.updateSelectionBoundary$lambda$0(this.$currentRawLine$delegate), this.$currentRawOffset, this.$otherRawOffset, this.$this_updateSelectionBoundary.isStartHandle(), this.$this_updateSelectionBoundary.getCrossStatus() == CrossStatus.CROSSED);
    }
}
