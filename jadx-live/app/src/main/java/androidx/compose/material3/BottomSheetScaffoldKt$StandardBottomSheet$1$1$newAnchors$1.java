package androidx.compose.material3;

import androidx.compose.material3.internal.DraggableAnchorsConfig;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BottomSheetScaffoldKt$StandardBottomSheet$1$1$newAnchors$1 extends t implements s9.c {
    final /* synthetic */ float $layoutHeight;
    final /* synthetic */ float $peekHeightPx;
    final /* synthetic */ float $sheetHeight;
    final /* synthetic */ SheetState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetScaffoldKt$StandardBottomSheet$1$1$newAnchors$1(SheetState sheetState, float f, float f8, float f10) {
        super(1);
        this.$state = sheetState;
        this.$layoutHeight = f;
        this.$peekHeightPx = f8;
        this.$sheetHeight = f10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DraggableAnchorsConfig<SheetValue>) obj);
        return r0.f1833a;
    }

    public final void invoke(DraggableAnchorsConfig<SheetValue> draggableAnchorsConfig) {
        if (!this.$state.getSkipPartiallyExpanded$material3_release()) {
            draggableAnchorsConfig.at(SheetValue.PartiallyExpanded, this.$layoutHeight - this.$peekHeightPx);
        }
        float f = this.$sheetHeight;
        if (f != this.$peekHeightPx) {
            draggableAnchorsConfig.at(SheetValue.Expanded, Math.max(this.$layoutHeight - f, 0.0f));
        }
        if (this.$state.getSkipHiddenState$material3_release()) {
            return;
        }
        draggableAnchorsConfig.at(SheetValue.Hidden, this.$layoutHeight);
    }
}
