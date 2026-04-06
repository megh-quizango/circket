package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends ModifierNodeElement<SizeNode> {
    private final boolean enforceIncoming;
    private final c inspectorInfo;
    private final float maxHeight;
    private final float maxWidth;
    private final float minHeight;
    private final float minWidth;

    public /* synthetic */ SizeElement(float f, float f8, float f10, float f11, boolean z10, c cVar, k kVar) {
        this(f, f8, f10, f11, z10, cVar);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return Dp.m6844equalsimpl0(this.minWidth, sizeElement.minWidth) && Dp.m6844equalsimpl0(this.minHeight, sizeElement.minHeight) && Dp.m6844equalsimpl0(this.maxWidth, sizeElement.maxWidth) && Dp.m6844equalsimpl0(this.maxHeight, sizeElement.maxHeight) && this.enforceIncoming == sizeElement.enforceIncoming;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Boolean.hashCode(this.enforceIncoming) + b.b(this.maxHeight, b.b(this.maxWidth, b.b(this.minHeight, Dp.m6845hashCodeimpl(this.minWidth) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        this.inspectorInfo.invoke(inspectorInfo);
    }

    public /* synthetic */ SizeElement(float f, float f8, float f10, float f11, boolean z10, c cVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f, (i10 & 2) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f8, (i10 & 4) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f10, (i10 & 8) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f11, z10, cVar, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public SizeNode create() {
        return new SizeNode(this.minWidth, this.minHeight, this.maxWidth, this.maxHeight, this.enforceIncoming, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(SizeNode sizeNode) {
        sizeNode.m754setMinWidth0680j_4(this.minWidth);
        sizeNode.m753setMinHeight0680j_4(this.minHeight);
        sizeNode.m752setMaxWidth0680j_4(this.maxWidth);
        sizeNode.m751setMaxHeight0680j_4(this.maxHeight);
        sizeNode.setEnforceIncoming(this.enforceIncoming);
    }

    private SizeElement(float f, float f8, float f10, float f11, boolean z10, c cVar) {
        this.minWidth = f;
        this.minHeight = f8;
        this.maxWidth = f10;
        this.maxHeight = f11;
        this.enforceIncoming = z10;
        this.inspectorInfo = cVar;
    }
}
