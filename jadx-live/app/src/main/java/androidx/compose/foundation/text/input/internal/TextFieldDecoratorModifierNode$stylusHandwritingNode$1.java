package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.ui.text.input.KeyboardType;
import d9.r0;
import ha.u0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$stylusHandwritingNode$1 extends t implements s9.a {
    final /* synthetic */ KeyboardOptions $keyboardOptions;
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$stylusHandwritingNode$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, KeyboardOptions keyboardOptions) {
        super(0);
        this.this$0 = textFieldDecoratorModifierNode;
        this.$keyboardOptions = keyboardOptions;
    }

    @Override // s9.a
    public final Boolean invoke() {
        u0 stylusHandwritingTrigger;
        if (!this.this$0.isFocused()) {
            FocusRequesterModifierNodeKt.requestFocus(this.this$0);
        }
        int iM1034getKeyboardTypePjHm6EE = this.$keyboardOptions.m1034getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (!KeyboardType.m6525equalsimpl0(iM1034getKeyboardTypePjHm6EE, companion.m6544getPasswordPjHm6EE()) && !KeyboardType.m6525equalsimpl0(this.$keyboardOptions.m1034getKeyboardTypePjHm6EE(), companion.m6543getNumberPasswordPjHm6EE()) && (stylusHandwritingTrigger = this.this$0.getStylusHandwritingTrigger()) != null) {
            stylusHandwritingTrigger.a(r0.f1833a);
        }
        return Boolean.TRUE;
    }
}
