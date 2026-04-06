package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EditorInfo_androidKt {
    private static final boolean hasFlag(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    /* JADX INFO: renamed from: update-pLxbY9I, reason: not valid java name */
    public static final void m1169updatepLxbY9I(EditorInfo editorInfo, CharSequence charSequence, long j10, ImeOptions imeOptions, String[] strArr) {
        String privateImeOptions;
        int iM6501getImeActioneUduSuo = imeOptions.m6501getImeActioneUduSuo();
        ImeAction.Companion companion = ImeAction.Companion;
        int i10 = 3;
        int i11 = 6;
        if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6485getDefaulteUduSuo())) {
            if (!imeOptions.getSingleLine()) {
                i11 = 0;
            }
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6489getNoneeUduSuo())) {
            i11 = 1;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6487getGoeUduSuo())) {
            i11 = 2;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6488getNexteUduSuo())) {
            i11 = 5;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6490getPreviouseUduSuo())) {
            i11 = 7;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6491getSearcheUduSuo())) {
            i11 = 3;
        } else if (ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6492getSendeUduSuo())) {
            i11 = 4;
        } else if (!ImeAction.m6472equalsimpl0(iM6501getImeActioneUduSuo, companion.m6486getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i11;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        LocaleListHelper.INSTANCE.setHintLocales(editorInfo, imeOptions.getHintLocales());
        int iM6502getKeyboardTypePjHm6EE = imeOptions.m6502getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion2 = KeyboardType.Companion;
        if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6546getTextPjHm6EE())) {
            i10 = 1;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6539getAsciiPjHm6EE())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i10 = 1;
        } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6542getNumberPjHm6EE())) {
            i10 = 2;
        } else if (!KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6545getPhonePjHm6EE())) {
            if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6548getUriPjHm6EE())) {
                i10 = 17;
            } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6541getEmailPjHm6EE())) {
                i10 = 33;
            } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6544getPasswordPjHm6EE())) {
                i10 = TsExtractor.TS_STREAM_TYPE_AC3;
            } else if (KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6543getNumberPasswordPjHm6EE())) {
                i10 = 18;
            } else {
                if (!KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion2.m6540getDecimalPjHm6EE())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i10 = 8194;
            }
        }
        editorInfo.inputType = i10;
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
        editorInfo.initialSelStart = TextRange.m6306getStartimpl(j10);
        editorInfo.initialSelEnd = TextRange.m6301getEndimpl(j10);
        EditorInfoCompat.setInitialSurroundingText(editorInfo, charSequence);
        if (strArr != null) {
            EditorInfoCompat.setContentMimeTypes(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!StylusHandwriting_androidKt.isStylusHandwritingSupported() || KeyboardType.m6525equalsimpl0(imeOptions.m6502getKeyboardTypePjHm6EE(), companion2.m6544getPasswordPjHm6EE()) || KeyboardType.m6525equalsimpl0(imeOptions.m6502getKeyboardTypePjHm6EE(), companion2.m6543getNumberPasswordPjHm6EE())) {
            EditorInfoCompat.setStylusHandwritingEnabled(editorInfo, false);
        } else {
            EditorInfoCompat.setStylusHandwritingEnabled(editorInfo, true);
            EditorInfoApi34.INSTANCE.setHandwritingGestures(editorInfo);
        }
    }

    /* JADX INFO: renamed from: update-pLxbY9I$default, reason: not valid java name */
    public static /* synthetic */ void m1170updatepLxbY9I$default(EditorInfo editorInfo, CharSequence charSequence, long j10, ImeOptions imeOptions, String[] strArr, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            strArr = null;
        }
        m1169updatepLxbY9I(editorInfo, charSequence, j10, imeOptions, strArr);
    }
}
