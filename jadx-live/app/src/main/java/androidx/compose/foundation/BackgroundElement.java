package androidx.compose.foundation;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends ModifierNodeElement<BackgroundNode> {
    private final float alpha;
    private final Brush brush;
    private final long color;
    private final c inspectorInfo;
    private final Shape shape;

    public /* synthetic */ BackgroundElement(long j10, Brush brush, float f, Shape shape, c cVar, k kVar) {
        this(j10, brush, f, shape, cVar);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && Color.m4133equalsimpl0(this.color, backgroundElement.color) && s.b(this.brush, backgroundElement.brush) && this.alpha == backgroundElement.alpha && s.b(this.shape, backgroundElement.shape);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        int iM4139hashCodeimpl = Color.m4139hashCodeimpl(this.color) * 31;
        Brush brush = this.brush;
        return this.shape.hashCode() + a5.a.b(this.alpha, (iM4139hashCodeimpl + (brush != null ? brush.hashCode() : 0)) * 31, 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        this.inspectorInfo.invoke(inspectorInfo);
    }

    public /* synthetic */ BackgroundElement(long j10, Brush brush, float f, Shape shape, c cVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10, (i10 & 2) != 0 ? null : brush, f, shape, cVar, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public BackgroundNode create() {
        return new BackgroundNode(this.color, this.brush, this.alpha, this.shape, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(BackgroundNode backgroundNode) {
        backgroundNode.m234setColor8_81llA(this.color);
        backgroundNode.setBrush(this.brush);
        backgroundNode.setAlpha(this.alpha);
        backgroundNode.setShape(this.shape);
    }

    private BackgroundElement(long j10, Brush brush, float f, Shape shape, c cVar) {
        this.color = j10;
        this.brush = brush;
        this.alpha = f;
        this.shape = shape;
        this.inspectorInfo = cVar;
    }
}
