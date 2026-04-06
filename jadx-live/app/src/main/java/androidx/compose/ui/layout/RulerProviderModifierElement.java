package androidx.compose.ui.layout;

import android.annotation.SuppressLint;
import androidx.compose.ui.node.ModifierNodeElement;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ModifierNodeInspectableProperties"})
final class RulerProviderModifierElement extends ModifierNodeElement<RulerProviderModifierNode> {
    private final InsetsListener insetsListener;

    public RulerProviderModifierElement(InsetsListener insetsListener) {
        this.insetsListener = insetsListener;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.insetsListener : null) == this.insetsListener;
    }

    public final InsetsListener getInsetsListener() {
        return this.insetsListener;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return this.insetsListener.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public RulerProviderModifierNode create() {
        return new RulerProviderModifierNode(this.insetsListener);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(RulerProviderModifierNode rulerProviderModifierNode) {
        rulerProviderModifierNode.setInsetsListener(this.insetsListener);
    }
}
