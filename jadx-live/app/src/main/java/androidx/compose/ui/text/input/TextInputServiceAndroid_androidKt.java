package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextInputServiceAndroid_androidKt {
    private static final String DEBUG_CLASS = "TextInputServiceAndroid";

    public static final Executor asExecutor(Choreographer choreographer) {
        return new b(choreographer, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asExecutor$lambda$2(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.a
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                runnable.run();
            }
        });
    }

    private static final boolean hasFlag(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void update(EditorInfo editorInfo, ImeOptions imeOptions, TextFieldValue textFieldValue) {
        String privateImeOptions;
        int iM6501getImeActioneUduSuo = imeOptions.m6501getImeActioneUduSuo();
        ImeAction.Companion companion = ImeAction.Companion;
        int i10 = 6;
        if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6485getDefaulteUduSuo())) {
            if (!imeOptions.getSingleLine()) {
                i10 = 0;
            }
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6489getNoneeUduSuo())) {
            i10 = 1;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6487getGoeUduSuo())) {
            i10 = 2;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6488getNexteUduSuo())) {
            i10 = 5;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6490getPreviouseUduSuo())) {
            i10 = 7;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6491getSearcheUduSuo())) {
            i10 = 3;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6492getSendeUduSuo())) {
            i10 = 4;
        } else if (!ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6486getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i10;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        int iM6502getKeyboardTypePjHm6EE = imeOptions.m6502getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion2 = KeyboardType.Companion;
        if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6546getTextPjHm6EE())) {
            editorInfo.inputType = 1;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6539getAsciiPjHm6EE())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6542getNumberPjHm6EE())) {
            editorInfo.inputType = 2;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6545getPhonePjHm6EE())) {
            editorInfo.inputType = 3;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6548getUriPjHm6EE())) {
            editorInfo.inputType = 17;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6541getEmailPjHm6EE())) {
            editorInfo.inputType = 33;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6544getPasswordPjHm6EE())) {
            editorInfo.inputType = TsExtractor.TS_STREAM_TYPE_AC3;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6543getNumberPasswordPjHm6EE())) {
            editorInfo.inputType = 18;
        } else {
            if (!KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6540getDecimalPjHm6EE())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!imeOptions.getSingleLine() && hasFlag(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (ImeAction.m6472equalsimpl0(imeOptions.m6501getImeActioneUduSuo(), companion.m6485getDefaulteUduSuo())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (hasFlag(editorInfo.inputType, 1)) {
            int iM6500getCapitalizationIUNYP9k = imeOptions.m6500getCapitalizationIUNYP9k();
            KeyboardCapitalization.Companion companion3 = KeyboardCapitalization.Companion;
            if (KeyboardCapitalization.m6508equalsimpl0(iM6500getCapitalizationIUNYP9k, companion3.m6517getCharactersIUNYP9k())) {
                editorInfo.inputType |= 4096;
            } else if (KeyboardCapitalization.m6508equalsimpl0(iM6500getCapitalizationIUNYP9k, companion3.m6521getWordsIUNYP9k())) {
                editorInfo.inputType |= 8192;
            } else if (KeyboardCapitalization.m6508equalsimpl0(iM6500getCapitalizationIUNYP9k, companion3.m6519getSentencesIUNYP9k())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.m6306getStartimpl(textFieldValue.m6554getSelectiond9O1mEE());
        editorInfo.initialSelEnd = TextRange.m6301getEndimpl(textFieldValue.m6554getSelectiond9O1mEE());
        EditorInfoCompat.setInitialSurroundingText(editorInfo, textFieldValue.getText());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWithEmojiCompat(EditorInfo editorInfo) {
        if (EmojiCompat.isConfigured()) {
            EmojiCompat.get().updateEditorInfo(editorInfo);
        }
    }
}
