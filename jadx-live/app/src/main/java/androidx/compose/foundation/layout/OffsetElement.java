package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends ModifierNodeElement<OffsetNode> {
    private final c inspectorInfo;
    private final boolean rtlAware;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f236x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f237y;

    public /* synthetic */ OffsetElement(float f, float f8, boolean z10, c cVar, k kVar) {
        this(f, f8, z10, cVar);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        return offsetElement != null && Dp.m6844equalsimpl0(this.f236x, offsetElement.f236x) && Dp.m6844equalsimpl0(this.f237y, offsetElement.f237y) && this.rtlAware == offsetElement.rtlAware;
    }

    public final c getInspectorInfo() {
        return this.inspectorInfo;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m649getXD9Ej5fM() {
        return this.f236x;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m650getYD9Ej5fM() {
        return this.f237y;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Boolean.hashCode(this.rtlAware) + b.b(this.f237y, Dp.m6845hashCodeimpl(this.f236x) * 31, 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        this.inspectorInfo.invoke(inspectorInfo);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OffsetModifierElement(x=");
        a5.a.y(sb, ", y=", this.f236x);
        a5.a.y(sb, ", rtlAware=", this.f237y);
        return a5.a.n(sb, this.rtlAware, ')');
    }

    private OffsetElement(float f, float f8, boolean z10, c cVar) {
        this.f236x = f;
        this.f237y = f8;
        this.rtlAware = z10;
        this.inspectorInfo = cVar;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public OffsetNode create() {
        return new OffsetNode(this.f236x, this.f237y, this.rtlAware, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(OffsetNode offsetNode) {
        offsetNode.m657setX0680j_4(this.f236x);
        offsetNode.m658setY0680j_4(this.f237y);
        offsetNode.setRtlAware(this.rtlAware);
    }
}
