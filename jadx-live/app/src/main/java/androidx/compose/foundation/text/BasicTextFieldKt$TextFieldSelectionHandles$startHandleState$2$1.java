package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$TextFieldSelectionHandles$startHandleState$2$1 extends t implements s9.a {
    final /* synthetic */ TextFieldSelectionState $selectionState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$TextFieldSelectionHandles$startHandleState$2$1(TextFieldSelectionState textFieldSelectionState) {
        super(0);
        this.$selectionState = textFieldSelectionState;
    }

    @Override // s9.a
    public final TextFieldHandleState invoke() {
        return this.$selectionState.getSelectionHandleState$foundation_release(true, false);
    }
}
