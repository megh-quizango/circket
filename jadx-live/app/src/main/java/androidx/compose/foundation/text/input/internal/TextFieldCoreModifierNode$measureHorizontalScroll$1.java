package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldCoreModifierNode$measureHorizontalScroll$1 extends t implements s9.c {
    final /* synthetic */ Placeable $placeable;
    final /* synthetic */ MeasureScope $this_measureHorizontalScroll;
    final /* synthetic */ int $width;
    final /* synthetic */ TextFieldCoreModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldCoreModifierNode$measureHorizontalScroll$1(TextFieldCoreModifierNode textFieldCoreModifierNode, MeasureScope measureScope, int i10, Placeable placeable) {
        super(1);
        this.this$0 = textFieldCoreModifierNode;
        this.$this_measureHorizontalScroll = measureScope;
        this.$width = i10;
        this.$placeable = placeable;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        this.this$0.m1222updateScrollStatetIlFzwE(this.$this_measureHorizontalScroll, this.$width, this.$placeable.getWidth(), this.this$0.textFieldState.getVisualText().m1135getSelectiond9O1mEE(), this.$this_measureHorizontalScroll.getLayoutDirection());
        Placeable.PlacementScope.placeRelative$default(placementScope, this.$placeable, -this.this$0.scrollState.getValue(), 0, 0.0f, 4, null);
    }
}
