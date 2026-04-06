package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextFieldValueKt {
    public static final AnnotatedString getSelectedText(TextFieldValue textFieldValue) {
        return textFieldValue.getAnnotatedString().m6141subSequence5zctL8(textFieldValue.m6554getSelectiond9O1mEE());
    }

    public static final AnnotatedString getTextAfterSelection(TextFieldValue textFieldValue, int i10) {
        return textFieldValue.getAnnotatedString().subSequence(TextRange.m6303getMaximpl(textFieldValue.m6554getSelectiond9O1mEE()), Math.min(TextRange.m6303getMaximpl(textFieldValue.m6554getSelectiond9O1mEE()) + i10, textFieldValue.getText().length()));
    }

    public static final AnnotatedString getTextBeforeSelection(TextFieldValue textFieldValue, int i10) {
        return textFieldValue.getAnnotatedString().subSequence(Math.max(0, TextRange.m6304getMinimpl(textFieldValue.m6554getSelectiond9O1mEE()) - i10), TextRange.m6304getMinimpl(textFieldValue.m6554getSelectiond9O1mEE()));
    }
}
