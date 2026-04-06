package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.unit.Density;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$BasicTextField$2$1 extends t implements s9.a {
    final /* synthetic */ ClipboardManager $currentClipboardManager;
    final /* synthetic */ HapticFeedback $currentHapticFeedback;
    final /* synthetic */ TextToolbar $currentTextToolbar;
    final /* synthetic */ Density $density;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ InputTransformation $inputTransformation;
    final /* synthetic */ boolean $isPassword;
    final /* synthetic */ boolean $readOnly;
    final /* synthetic */ TextFieldSelectionState $textFieldSelectionState;
    final /* synthetic */ TransformedTextFieldState $transformedState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$BasicTextField$2$1(TransformedTextFieldState transformedTextFieldState, InputTransformation inputTransformation, TextFieldSelectionState textFieldSelectionState, HapticFeedback hapticFeedback, ClipboardManager clipboardManager, TextToolbar textToolbar, Density density, boolean z10, boolean z11, boolean z12) {
        super(0);
        this.$transformedState = transformedTextFieldState;
        this.$inputTransformation = inputTransformation;
        this.$textFieldSelectionState = textFieldSelectionState;
        this.$currentHapticFeedback = hapticFeedback;
        this.$currentClipboardManager = clipboardManager;
        this.$currentTextToolbar = textToolbar;
        this.$density = density;
        this.$enabled = z10;
        this.$readOnly = z11;
        this.$isPassword = z12;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m986invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m986invoke() {
        this.$transformedState.update(this.$inputTransformation);
        this.$textFieldSelectionState.update(this.$currentHapticFeedback, this.$currentClipboardManager, this.$currentTextToolbar, this.$density, this.$enabled, this.$readOnly, this.$isPassword);
    }
}
