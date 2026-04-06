package androidx.compose.foundation.text.input.internal.selection;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1 extends t implements a {
    final /* synthetic */ TextToolbarState $desiredState;
    final /* synthetic */ TextFieldSelectionState this$0;
    final /* synthetic */ TextFieldSelectionState this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1(TextFieldSelectionState textFieldSelectionState, TextToolbarState textToolbarState, TextFieldSelectionState textFieldSelectionState2) {
        super(0);
        this.this$0$inline_fun = textFieldSelectionState;
        this.$desiredState = textToolbarState;
        this.this$0 = textFieldSelectionState2;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1317invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1317invoke() {
        TextFieldSelectionState.copy$default(this.this$0, false, 1, null);
        this.this$0$inline_fun.updateTextToolbarState(this.$desiredState);
    }
}
