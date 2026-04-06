package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends ModifierNodeElement<UnspecifiedConstraintsNode> {
    private final float minHeight;
    private final float minWidth;

    public /* synthetic */ UnspecifiedConstraintsElement(float f, float f8, k kVar) {
        this(f, f8);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return Dp.m6844equalsimpl0(this.minWidth, unspecifiedConstraintsElement.minWidth) && Dp.m6844equalsimpl0(this.minHeight, unspecifiedConstraintsElement.minHeight);
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m755getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m756getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Dp.m6845hashCodeimpl(this.minHeight) + (Dp.m6845hashCodeimpl(this.minWidth) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("defaultMinSize");
        b.j(this.minWidth, inspectorInfo.getProperties(), "minWidth", inspectorInfo).set("minHeight", Dp.m6837boximpl(this.minHeight));
    }

    public /* synthetic */ UnspecifiedConstraintsElement(float f, float f8, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f, (i10 & 2) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f8, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public UnspecifiedConstraintsNode create() {
        return new UnspecifiedConstraintsNode(this.minWidth, this.minHeight, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(UnspecifiedConstraintsNode unspecifiedConstraintsNode) {
        unspecifiedConstraintsNode.m760setMinWidth0680j_4(this.minWidth);
        unspecifiedConstraintsNode.m759setMinHeight0680j_4(this.minHeight);
    }

    private UnspecifiedConstraintsElement(float f, float f8) {
        this.minWidth = f;
        this.minHeight = f8;
    }
}
