package androidx.compose.foundation.text.input.internal;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$onImeActionPerformed$1 extends t implements s9.a {
    final /* synthetic */ int $imeAction;
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$onImeActionPerformed$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, int i10) {
        super(0);
        this.this$0 = textFieldDecoratorModifierNode;
        this.$imeAction = i10;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1226invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1226invoke() {
        this.this$0.keyboardActionScope.mo1019defaultKeyboardActionKlQnJC8(this.$imeAction);
    }
}
