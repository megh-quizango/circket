package androidx.compose.ui.input.key;

import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class InterceptedKeyInputNode extends Modifier.Node implements SoftKeyboardInterceptionModifierNode {
    private c onEvent;
    private c onPreEvent;

    public InterceptedKeyInputNode(c cVar, c cVar2) {
        this.onEvent = cVar;
        this.onPreEvent = cVar2;
    }

    public final c getOnEvent() {
        return this.onEvent;
    }

    public final c getOnPreEvent() {
        return this.onPreEvent;
    }

    @Override // androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
    /* JADX INFO: renamed from: onInterceptKeyBeforeSoftKeyboard-ZmokQxo, reason: not valid java name */
    public boolean mo4956onInterceptKeyBeforeSoftKeyboardZmokQxo(android.view.KeyEvent keyEvent) {
        c cVar = this.onEvent;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(KeyEvent.m5252boximpl(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
    /* JADX INFO: renamed from: onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo, reason: not valid java name */
    public boolean mo4957onPreInterceptKeyBeforeSoftKeyboardZmokQxo(android.view.KeyEvent keyEvent) {
        c cVar = this.onPreEvent;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(KeyEvent.m5252boximpl(keyEvent))).booleanValue();
        }
        return false;
    }

    public final void setOnEvent(c cVar) {
        this.onEvent = cVar;
    }

    public final void setOnPreEvent(c cVar) {
        this.onPreEvent = cVar;
    }
}
