package androidx.compose.ui.draw;

import a5.a;
import androidx.compose.foundation.b;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class ShadowGraphicsLayerElement extends ModifierNodeElement<BlockGraphicsLayerModifier> {
    public static final int $stable = 0;
    private final long ambientColor;
    private final boolean clip;
    private final float elevation;
    private final Shape shape;
    private final long spotColor;

    /* JADX INFO: renamed from: androidx.compose.ui.draw.ShadowGraphicsLayerElement$createBlock$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GraphicsLayerScope) obj);
            return r0.f1833a;
        }

        public final void invoke(GraphicsLayerScope graphicsLayerScope) {
            graphicsLayerScope.setShadowElevation(graphicsLayerScope.mo374toPx0680j_4(ShadowGraphicsLayerElement.this.m3729getElevationD9Ej5fM()));
            graphicsLayerScope.setShape(ShadowGraphicsLayerElement.this.getShape());
            graphicsLayerScope.setClip(ShadowGraphicsLayerElement.this.getClip());
            graphicsLayerScope.mo4329setAmbientShadowColor8_81llA(ShadowGraphicsLayerElement.this.m3728getAmbientColor0d7_KjU());
            graphicsLayerScope.mo4332setSpotShadowColor8_81llA(ShadowGraphicsLayerElement.this.m3730getSpotColor0d7_KjU());
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f, Shape shape, boolean z10, long j10, long j11, k kVar) {
        this(f, shape, z10, j10, j11);
    }

    /* JADX INFO: renamed from: copy-gNMxBKI$default, reason: not valid java name */
    public static /* synthetic */ ShadowGraphicsLayerElement m3723copygNMxBKI$default(ShadowGraphicsLayerElement shadowGraphicsLayerElement, float f, Shape shape, boolean z10, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = shadowGraphicsLayerElement.elevation;
        }
        if ((i10 & 2) != 0) {
            shape = shadowGraphicsLayerElement.shape;
        }
        if ((i10 & 4) != 0) {
            z10 = shadowGraphicsLayerElement.clip;
        }
        if ((i10 & 8) != 0) {
            j10 = shadowGraphicsLayerElement.ambientColor;
        }
        if ((i10 & 16) != 0) {
            j11 = shadowGraphicsLayerElement.spotColor;
        }
        long j12 = j11;
        boolean z11 = z10;
        return shadowGraphicsLayerElement.m3727copygNMxBKI(f, shape, z11, j10, j12);
    }

    private final c createBlock() {
        return new AnonymousClass1();
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m3724component1D9Ej5fM() {
        return this.elevation;
    }

    public final Shape component2() {
        return this.shape;
    }

    public final boolean component3() {
        return this.clip;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name */
    public final long m3725component40d7_KjU() {
        return this.ambientColor;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    public final long m3726component50d7_KjU() {
        return this.spotColor;
    }

    /* JADX INFO: renamed from: copy-gNMxBKI, reason: not valid java name */
    public final ShadowGraphicsLayerElement m3727copygNMxBKI(float f, Shape shape, boolean z10, long j10, long j11) {
        return new ShadowGraphicsLayerElement(f, shape, z10, j10, j11, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) obj;
        return Dp.m6844equalsimpl0(this.elevation, shadowGraphicsLayerElement.elevation) && s.b(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && Color.m4133equalsimpl0(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && Color.m4133equalsimpl0(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    /* JADX INFO: renamed from: getAmbientColor-0d7_KjU, reason: not valid java name */
    public final long m3728getAmbientColor0d7_KjU() {
        return this.ambientColor;
    }

    public final boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m3729getElevationD9Ej5fM() {
        return this.elevation;
    }

    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: getSpotColor-0d7_KjU, reason: not valid java name */
    public final long m3730getSpotColor0d7_KjU() {
        return this.spotColor;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Color.m4139hashCodeimpl(this.spotColor) + b.e(this.ambientColor, a.d((this.shape.hashCode() + (Dp.m6845hashCodeimpl(this.elevation) * 31)) * 31, 31, this.clip), 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("shadow");
        b.j(this.elevation, inspectorInfo.getProperties(), "elevation", inspectorInfo).set("shape", this.shape);
        a.f(this.clip, inspectorInfo.getProperties(), "clip", inspectorInfo).set("ambientColor", Color.m4122boximpl(this.ambientColor));
        inspectorInfo.getProperties().set("spotColor", Color.m4122boximpl(this.spotColor));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        a.y(sb, ", shape=", this.elevation);
        sb.append(this.shape);
        sb.append(", clip=");
        sb.append(this.clip);
        sb.append(", ambientColor=");
        b.z(this.ambientColor, ", spotColor=", sb);
        sb.append((Object) Color.m4140toStringimpl(this.spotColor));
        sb.append(')');
        return sb.toString();
    }

    private ShadowGraphicsLayerElement(float f, Shape shape, boolean z10, long j10, long j11) {
        this.elevation = f;
        this.shape = shape;
        this.clip = z10;
        this.ambientColor = j10;
        this.spotColor = j11;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public BlockGraphicsLayerModifier create() {
        return new BlockGraphicsLayerModifier(createBlock());
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(BlockGraphicsLayerModifier blockGraphicsLayerModifier) {
        blockGraphicsLayerModifier.setLayerBlock(createBlock());
        blockGraphicsLayerModifier.invalidateLayerBlock();
    }
}
