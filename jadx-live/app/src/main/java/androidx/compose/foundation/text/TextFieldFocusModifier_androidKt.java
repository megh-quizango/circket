package androidx.compose.foundation.text;

import android.view.InputDevice;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.core.view.InputDeviceCompat;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldFocusModifier_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldFocusModifier_androidKt$interceptDPadAndMoveFocus$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ FocusManager $focusManager;
        final /* synthetic */ LegacyTextFieldState $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FocusManager focusManager, LegacyTextFieldState legacyTextFieldState) {
            super(1);
            this.$focusManager = focusManager;
            this.$state = legacyTextFieldState;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m1099invokeZmokQxo(((KeyEvent) obj).m5258unboximpl());
        }

        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m1099invokeZmokQxo(android.view.KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zMo3779moveFocus3ESFkO8 = false;
            if (device != null && device.supportsSource(InputDeviceCompat.SOURCE_DPAD) && !device.isVirtual() && KeyEventType.m5262equalsimpl0(KeyEvent_androidKt.m5270getTypeZmokQxo(keyEvent), KeyEventType.Companion.m5266getKeyDownCS__XNY()) && keyEvent.getSource() != 257) {
                if (TextFieldFocusModifier_androidKt.m1098isKeyCodeYhN2O0w(keyEvent, 19)) {
                    zMo3779moveFocus3ESFkO8 = this.$focusManager.mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3775getUpdhqQ8s());
                } else if (TextFieldFocusModifier_androidKt.m1098isKeyCodeYhN2O0w(keyEvent, 20)) {
                    zMo3779moveFocus3ESFkO8 = this.$focusManager.mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3768getDowndhqQ8s());
                } else if (TextFieldFocusModifier_androidKt.m1098isKeyCodeYhN2O0w(keyEvent, 21)) {
                    zMo3779moveFocus3ESFkO8 = this.$focusManager.mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3771getLeftdhqQ8s());
                } else if (TextFieldFocusModifier_androidKt.m1098isKeyCodeYhN2O0w(keyEvent, 22)) {
                    zMo3779moveFocus3ESFkO8 = this.$focusManager.mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3774getRightdhqQ8s());
                } else if (TextFieldFocusModifier_androidKt.m1098isKeyCodeYhN2O0w(keyEvent, 23)) {
                    SoftwareKeyboardController keyboardController = this.$state.getKeyboardController();
                    if (keyboardController != null) {
                        keyboardController.show();
                    }
                    zMo3779moveFocus3ESFkO8 = true;
                }
            }
            return Boolean.valueOf(zMo3779moveFocus3ESFkO8);
        }
    }

    public static final Modifier interceptDPadAndMoveFocus(Modifier modifier, LegacyTextFieldState legacyTextFieldState, FocusManager focusManager) {
        return KeyInputModifierKt.onPreviewKeyEvent(modifier, new AnonymousClass1(focusManager, legacyTextFieldState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m1098isKeyCodeYhN2O0w(android.view.KeyEvent keyEvent, int i10) {
        return Key_androidKt.m5276getNativeKeyCodeYVgTNJs(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent)) == i10;
    }
}
