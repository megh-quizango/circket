package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNode_androidKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Clickable_androidKt {
    private static final long TapIndicationDelay = ViewConfiguration.getTapTimeout();

    public static final long getTapIndicationDelay() {
        return TapIndicationDelay;
    }

    /* JADX INFO: renamed from: isClick-ZmokQxo, reason: not valid java name */
    public static final boolean m279isClickZmokQxo(KeyEvent keyEvent) {
        return KeyEventType.m5262equalsimpl0(KeyEvent_androidKt.m5270getTypeZmokQxo(keyEvent), KeyEventType.Companion.m5267getKeyUpCS__XNY()) && m280isEnterZmokQxo(keyEvent);
    }

    public static final boolean isComposeRootInScrollableContainer(DelegatableNode delegatableNode) {
        return isInScrollableViewGroup(DelegatableNode_androidKt.requireView(delegatableNode));
    }

    /* JADX INFO: renamed from: isEnter-ZmokQxo, reason: not valid java name */
    private static final boolean m280isEnterZmokQxo(KeyEvent keyEvent) {
        int iM5276getNativeKeyCodeYVgTNJs = Key_androidKt.m5276getNativeKeyCodeYVgTNJs(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent));
        return iM5276getNativeKeyCodeYVgTNJs == 23 || iM5276getNativeKeyCodeYVgTNJs == 66 || iM5276getNativeKeyCodeYVgTNJs == 160;
    }

    private static final boolean isInScrollableViewGroup(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* JADX INFO: renamed from: isPress-ZmokQxo, reason: not valid java name */
    public static final boolean m281isPressZmokQxo(KeyEvent keyEvent) {
        return KeyEventType.m5262equalsimpl0(KeyEvent_androidKt.m5270getTypeZmokQxo(keyEvent), KeyEventType.Companion.m5266getKeyDownCS__XNY()) && m280isEnterZmokQxo(keyEvent);
    }
}
