package androidx.compose.ui.input.indirect;

import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;
import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalIndirectTouchTypeApi
final class IndirectTouchInputNode extends Modifier.Node implements IndirectTouchInputModifierNode {
    private c onEvent;
    private c onPreEvent;

    public IndirectTouchInputNode(c cVar, c cVar2) {
        this.onEvent = cVar;
        this.onPreEvent = cVar2;
    }

    public final c getOnEvent() {
        return this.onEvent;
    }

    public final c getOnPreEvent() {
        return this.onPreEvent;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode
    public boolean onIndirectTouchEvent(IndirectTouchEvent indirectTouchEvent) {
        c cVar = this.onEvent;
        return cVar != null && ((Boolean) cVar.invoke(indirectTouchEvent)).booleanValue();
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode
    public boolean onPreIndirectTouchEvent(IndirectTouchEvent indirectTouchEvent) {
        c cVar = this.onPreEvent;
        return cVar != null && ((Boolean) cVar.invoke(indirectTouchEvent)).booleanValue();
    }

    public final void setOnEvent(c cVar) {
        this.onEvent = cVar;
    }

    public final void setOnPreEvent(c cVar) {
        this.onPreEvent = cVar;
    }
}
