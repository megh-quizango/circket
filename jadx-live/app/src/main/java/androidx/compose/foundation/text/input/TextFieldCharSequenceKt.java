package androidx.compose.foundation.text.input;

import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldCharSequenceKt {
    public static final CharSequence getSelectedText(TextFieldCharSequence textFieldCharSequence) {
        return textFieldCharSequence.subSequence(TextRange.m6304getMinimpl(textFieldCharSequence.m1135getSelectiond9O1mEE()), TextRange.m6303getMaximpl(textFieldCharSequence.m1135getSelectiond9O1mEE()));
    }

    public static final CharSequence getTextAfterSelection(TextFieldCharSequence textFieldCharSequence, int i10) {
        return textFieldCharSequence.subSequence(TextRange.m6303getMaximpl(textFieldCharSequence.m1135getSelectiond9O1mEE()), Math.min(TextRange.m6303getMaximpl(textFieldCharSequence.m1135getSelectiond9O1mEE()) + i10, textFieldCharSequence.length()));
    }

    public static final CharSequence getTextBeforeSelection(TextFieldCharSequence textFieldCharSequence, int i10) {
        return textFieldCharSequence.subSequence(Math.max(0, TextRange.m6304getMinimpl(textFieldCharSequence.m1135getSelectiond9O1mEE()) - i10), TextRange.m6304getMinimpl(textFieldCharSequence.m1135getSelectiond9O1mEE()));
    }
}
