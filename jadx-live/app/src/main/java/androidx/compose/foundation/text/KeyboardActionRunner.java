package androidx.compose.foundation.text;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.input.ImeAction;
import d9.r0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class KeyboardActionRunner implements KeyboardActionScope {
    public static final int $stable = 8;
    public FocusManager focusManager;
    public KeyboardActions keyboardActions;
    private final SoftwareKeyboardController keyboardController;

    public KeyboardActionRunner(SoftwareKeyboardController softwareKeyboardController) {
        this.keyboardController = softwareKeyboardController;
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    /* JADX INFO: renamed from: defaultKeyboardAction-KlQnJC8, reason: not valid java name */
    public void mo1019defaultKeyboardActionKlQnJC8(int i10) {
        ImeAction.Companion companion = ImeAction.Companion;
        if (ImeAction.m6472equalsimpl0(i10, companion.m6488getNexteUduSuo())) {
            getFocusManager().mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3772getNextdhqQ8s());
            return;
        }
        if (ImeAction.m6472equalsimpl0(i10, companion.m6490getPreviouseUduSuo())) {
            getFocusManager().mo3779moveFocus3ESFkO8(FocusDirection.Companion.m3773getPreviousdhqQ8s());
            return;
        }
        if (!ImeAction.m6472equalsimpl0(i10, companion.m6486getDoneeUduSuo())) {
            if (ImeAction.m6472equalsimpl0(i10, companion.m6487getGoeUduSuo()) ? true : ImeAction.m6472equalsimpl0(i10, companion.m6491getSearcheUduSuo()) ? true : ImeAction.m6472equalsimpl0(i10, companion.m6492getSendeUduSuo()) ? true : ImeAction.m6472equalsimpl0(i10, companion.m6485getDefaulteUduSuo())) {
                return;
            }
            ImeAction.m6472equalsimpl0(i10, companion.m6489getNoneeUduSuo());
        } else {
            SoftwareKeyboardController softwareKeyboardController = this.keyboardController;
            if (softwareKeyboardController != null) {
                softwareKeyboardController.hide();
            }
        }
    }

    public final FocusManager getFocusManager() {
        FocusManager focusManager = this.focusManager;
        if (focusManager != null) {
            return focusManager;
        }
        s.o("focusManager");
        throw null;
    }

    public final KeyboardActions getKeyboardActions() {
        KeyboardActions keyboardActions = this.keyboardActions;
        if (keyboardActions != null) {
            return keyboardActions;
        }
        s.o("keyboardActions");
        throw null;
    }

    /* JADX INFO: renamed from: runAction-KlQnJC8, reason: not valid java name */
    public final void m1020runActionKlQnJC8(int i10) {
        c onSend;
        ImeAction.Companion companion = ImeAction.Companion;
        r0 r0Var = null;
        if (ImeAction.m6472equalsimpl0(i10, companion.m6486getDoneeUduSuo())) {
            onSend = getKeyboardActions().getOnDone();
        } else if (ImeAction.m6472equalsimpl0(i10, companion.m6487getGoeUduSuo())) {
            onSend = getKeyboardActions().getOnGo();
        } else if (ImeAction.m6472equalsimpl0(i10, companion.m6488getNexteUduSuo())) {
            onSend = getKeyboardActions().getOnNext();
        } else if (ImeAction.m6472equalsimpl0(i10, companion.m6490getPreviouseUduSuo())) {
            onSend = getKeyboardActions().getOnPrevious();
        } else if (ImeAction.m6472equalsimpl0(i10, companion.m6491getSearcheUduSuo())) {
            onSend = getKeyboardActions().getOnSearch();
        } else if (ImeAction.m6472equalsimpl0(i10, companion.m6492getSendeUduSuo())) {
            onSend = getKeyboardActions().getOnSend();
        } else {
            if (!(ImeAction.m6472equalsimpl0(i10, companion.m6485getDefaulteUduSuo()) ? true : ImeAction.m6472equalsimpl0(i10, companion.m6489getNoneeUduSuo()))) {
                throw new IllegalStateException("invalid ImeAction");
            }
            onSend = null;
        }
        if (onSend != null) {
            onSend.invoke(this);
            r0Var = r0.f1833a;
        }
        if (r0Var == null) {
            mo1019defaultKeyboardActionKlQnJC8(i10);
        }
    }

    public final void setFocusManager(FocusManager focusManager) {
        this.focusManager = focusManager;
    }

    public final void setKeyboardActions(KeyboardActions keyboardActions) {
        this.keyboardActions = keyboardActions;
    }
}
