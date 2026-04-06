package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class FocusEventNode extends Modifier.Node implements FocusEventModifierNode {
    private c onFocusEvent;

    public FocusEventNode(c cVar) {
        this.onFocusEvent = cVar;
    }

    public final c getOnFocusEvent() {
        return this.onFocusEvent;
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(FocusState focusState) {
        this.onFocusEvent.invoke(focusState);
    }

    public final void setOnFocusEvent(c cVar) {
        this.onFocusEvent = cVar;
    }
}
