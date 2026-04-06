package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransformedTextFieldState$codepointTransformedText$1$1 extends t implements s9.a {
    final /* synthetic */ CodepointTransformation $transformation;
    final /* synthetic */ TransformedTextFieldState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformedTextFieldState$codepointTransformedText$1$1(TransformedTextFieldState transformedTextFieldState, CodepointTransformation codepointTransformation) {
        super(0);
        this.this$0 = transformedTextFieldState;
        this.$transformation = codepointTransformation;
    }

    @Override // s9.a
    public final TransformedTextFieldState.TransformedText invoke() {
        TextFieldCharSequence value$foundation_release;
        TransformedTextFieldState.TransformedText transformedText;
        TransformedTextFieldState.Companion companion = TransformedTextFieldState.Companion;
        State state = this.this$0.outputTransformedText;
        if (state == null || (transformedText = (TransformedTextFieldState.TransformedText) state.getValue()) == null || (value$foundation_release = transformedText.getText()) == null) {
            value$foundation_release = this.this$0.textFieldState.getValue$foundation_release();
        }
        return companion.calculateTransformedText(value$foundation_release, this.$transformation, this.this$0.getSelectionWedgeAffinity());
    }
}
