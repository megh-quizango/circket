package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$requestFocus$1 extends t implements s9.a {
    final /* synthetic */ TextFieldSelectionState $this_with;
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$requestFocus$1(TextFieldSelectionState textFieldSelectionState, TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        super(0);
        this.$this_with = textFieldSelectionState;
        this.this$0 = textFieldDecoratorModifierNode;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1230invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1230invoke() {
        if (this.$this_with.isFocused()) {
            return;
        }
        FocusRequesterModifierNodeKt.requestFocus(this.this$0);
    }
}
