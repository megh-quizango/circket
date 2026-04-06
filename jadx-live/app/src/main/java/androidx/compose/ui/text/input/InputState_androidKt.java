package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.TextRange;
import ba.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class InputState_androidKt {
    public static final ExtractedText toExtractedText(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.getText();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.getText().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.m6304getMinimpl(textFieldValue.m6554getSelectiond9O1mEE());
        extractedText.selectionEnd = TextRange.m6303getMaximpl(textFieldValue.m6554getSelectiond9O1mEE());
        extractedText.flags = !a0.u(textFieldValue.getText(), '\n') ? 1 : 0;
        return extractedText;
    }
}
