package androidx.compose.ui.input.indirect;

import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalIndirectTouchTypeApi
final class IndirectTouchInputElement extends ModifierNodeElement<IndirectTouchInputNode> {
    private final c onIndirectTouchEvent;
    private final c onPreIndirectTouchEvent;

    public IndirectTouchInputElement(c cVar, c cVar2) {
        this.onIndirectTouchEvent = cVar;
        this.onPreIndirectTouchEvent = cVar2;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndirectTouchInputElement)) {
            return false;
        }
        IndirectTouchInputElement indirectTouchInputElement = (IndirectTouchInputElement) obj;
        return this.onIndirectTouchEvent == indirectTouchInputElement.onIndirectTouchEvent && this.onPreIndirectTouchEvent == indirectTouchInputElement.onPreIndirectTouchEvent;
    }

    public final c getOnIndirectTouchEvent() {
        return this.onIndirectTouchEvent;
    }

    public final c getOnPreIndirectTouchEvent() {
        return this.onPreIndirectTouchEvent;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        c cVar = this.onIndirectTouchEvent;
        int iHashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        c cVar2 = this.onPreIndirectTouchEvent;
        return iHashCode + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        c cVar = this.onIndirectTouchEvent;
        if (cVar != null) {
            inspectorInfo.setName("onIndirectTouchEvent");
            inspectorInfo.getProperties().set("onIndirectTouchEvent", cVar);
        }
        c cVar2 = this.onPreIndirectTouchEvent;
        if (cVar2 != null) {
            inspectorInfo.setName("onPreIndirectTouchEvent");
            inspectorInfo.getProperties().set("onPreIndirectTouchEvent", cVar2);
        }
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public IndirectTouchInputNode create() {
        return new IndirectTouchInputNode(this.onIndirectTouchEvent, this.onPreIndirectTouchEvent);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(IndirectTouchInputNode indirectTouchInputNode) {
        indirectTouchInputNode.setOnEvent(this.onIndirectTouchEvent);
        indirectTouchInputNode.setOnPreEvent(this.onPreIndirectTouchEvent);
    }
}
