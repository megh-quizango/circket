package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends ModifierNodeElement<PaddingNode> {
    private float bottom;
    private float end;
    private final c inspectorInfo;
    private boolean rtlAware;
    private float start;
    private float top;

    public /* synthetic */ PaddingElement(float f, float f8, float f10, float f11, boolean z10, c cVar, k kVar) {
        this(f, f8, f10, f11, z10, cVar);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && Dp.m6844equalsimpl0(this.start, paddingElement.start) && Dp.m6844equalsimpl0(this.top, paddingElement.top) && Dp.m6844equalsimpl0(this.end, paddingElement.end) && Dp.m6844equalsimpl0(this.bottom, paddingElement.bottom) && this.rtlAware == paddingElement.rtlAware;
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m678getBottomD9Ej5fM() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m679getEndD9Ej5fM() {
        return this.end;
    }

    public final c getInspectorInfo() {
        return this.inspectorInfo;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m680getStartD9Ej5fM() {
        return this.start;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m681getTopD9Ej5fM() {
        return this.top;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Boolean.hashCode(this.rtlAware) + b.b(this.bottom, b.b(this.end, b.b(this.top, Dp.m6845hashCodeimpl(this.start) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        this.inspectorInfo.invoke(inspectorInfo);
    }

    /* JADX INFO: renamed from: setBottom-0680j_4, reason: not valid java name */
    public final void m682setBottom0680j_4(float f) {
        this.bottom = f;
    }

    /* JADX INFO: renamed from: setEnd-0680j_4, reason: not valid java name */
    public final void m683setEnd0680j_4(float f) {
        this.end = f;
    }

    public final void setRtlAware(boolean z10) {
        this.rtlAware = z10;
    }

    /* JADX INFO: renamed from: setStart-0680j_4, reason: not valid java name */
    public final void m684setStart0680j_4(float f) {
        this.start = f;
    }

    /* JADX INFO: renamed from: setTop-0680j_4, reason: not valid java name */
    public final void m685setTop0680j_4(float f) {
        this.top = f;
    }

    private PaddingElement(float f, float f8, float f10, float f11, boolean z10, c cVar) {
        this.start = f;
        this.top = f8;
        this.end = f10;
        this.bottom = f11;
        this.rtlAware = z10;
        this.inspectorInfo = cVar;
        if (f >= 0.0f || Dp.m6844equalsimpl0(f, Dp.Companion.m6859getUnspecifiedD9Ej5fM())) {
            float f12 = this.top;
            if (f12 >= 0.0f || Dp.m6844equalsimpl0(f12, Dp.Companion.m6859getUnspecifiedD9Ej5fM())) {
                float f13 = this.end;
                if (f13 >= 0.0f || Dp.m6844equalsimpl0(f13, Dp.Companion.m6859getUnspecifiedD9Ej5fM())) {
                    float f14 = this.bottom;
                    if (f14 >= 0.0f || Dp.m6844equalsimpl0(f14, Dp.Companion.m6859getUnspecifiedD9Ej5fM())) {
                        return;
                    }
                }
            }
        }
        throw new IllegalArgumentException("Padding must be non-negative");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public PaddingNode create() {
        return new PaddingNode(this.start, this.top, this.end, this.bottom, this.rtlAware, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(PaddingNode paddingNode) {
        paddingNode.m704setStart0680j_4(this.start);
        paddingNode.m705setTop0680j_4(this.top);
        paddingNode.m703setEnd0680j_4(this.end);
        paddingNode.m702setBottom0680j_4(this.bottom);
        paddingNode.setRtlAware(this.rtlAware);
    }

    public /* synthetic */ PaddingElement(float f, float f8, float f10, float f11, boolean z10, c cVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? Dp.m6839constructorimpl(0) : f, (i10 & 2) != 0 ? Dp.m6839constructorimpl(0) : f8, (i10 & 4) != 0 ? Dp.m6839constructorimpl(0) : f10, (i10 & 8) != 0 ? Dp.m6839constructorimpl(0) : f11, z10, cVar, null);
    }
}
