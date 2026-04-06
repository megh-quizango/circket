package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$BasicTextField$3$1 extends t implements c {
    final /* synthetic */ TextFieldSelectionState $textFieldSelectionState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$3$1(TextFieldSelectionState textFieldSelectionState) {
        super(1);
        this.$textFieldSelectionState = textFieldSelectionState;
    }

    @Override // s9.c
    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
        final TextFieldSelectionState textFieldSelectionState = this.$textFieldSelectionState;
        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1$invoke$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                textFieldSelectionState.dispose();
            }
        };
    }
}
