package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class OffsetNode extends Modifier.Node implements LayoutModifierNode {
    private boolean rtlAware;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f239y;

    public /* synthetic */ OffsetNode(float f, float f8, boolean z10, k kVar) {
        this(f, f8, z10);
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m655getXD9Ej5fM() {
        return this.f238x;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m656getYD9Ej5fM() {
        return this.f239y;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new OffsetNode$measure$1(this, placeableMo5543measureBRTryo0, measureScope), 4, null);
    }

    public final void setRtlAware(boolean z10) {
        this.rtlAware = z10;
    }

    /* JADX INFO: renamed from: setX-0680j_4, reason: not valid java name */
    public final void m657setX0680j_4(float f) {
        this.f238x = f;
    }

    /* JADX INFO: renamed from: setY-0680j_4, reason: not valid java name */
    public final void m658setY0680j_4(float f) {
        this.f239y = f;
    }

    private OffsetNode(float f, float f8, boolean z10) {
        this.f238x = f;
        this.f239y = f8;
        this.rtlAware = z10;
    }
}
