package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$stylusHandwritingModifier$1$1 extends t implements s9.a {
    final /* synthetic */ FocusRequester $focusRequester;
    final /* synthetic */ ImeOptions $imeOptions;
    final /* synthetic */ LegacyPlatformTextInputServiceAdapter $legacyTextInputServiceAdapter;
    final /* synthetic */ LegacyTextFieldState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$stylusHandwritingModifier$1$1(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, ImeOptions imeOptions, LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter) {
        super(0);
        this.$state = legacyTextFieldState;
        this.$focusRequester = focusRequester;
        this.$imeOptions = imeOptions;
        this.$legacyTextInputServiceAdapter = legacyPlatformTextInputServiceAdapter;
    }

    @Override // s9.a
    public final Boolean invoke() {
        if (!this.$state.getHasFocus()) {
            this.$focusRequester.requestFocus();
        }
        int iM6502getKeyboardTypePjHm6EE = this.$imeOptions.m6502getKeyboardTypePjHm6EE();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (!KeyboardType.m6525equalsimpl0(iM6502getKeyboardTypePjHm6EE, companion.m6544getPasswordPjHm6EE()) && !KeyboardType.m6525equalsimpl0(this.$imeOptions.m6502getKeyboardTypePjHm6EE(), companion.m6543getNumberPasswordPjHm6EE())) {
            this.$legacyTextInputServiceAdapter.startStylusHandwriting();
        }
        return Boolean.TRUE;
    }
}
