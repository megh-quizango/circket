package androidx.compose.foundation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class MagnifierElement extends ModifierNodeElement<MagnifierNode> {
    public static final int $stable = 0;
    private final boolean clippingEnabled;
    private final float cornerRadius;
    private final float elevation;
    private final c magnifierCenter;
    private final c onSizeChanged;
    private final PlatformMagnifierFactory platformMagnifierFactory;
    private final long size;
    private final c sourceCenter;
    private final boolean useTextDefault;
    private final float zoom;

    public /* synthetic */ MagnifierElement(c cVar, c cVar2, c cVar3, float f, boolean z10, long j10, float f8, float f10, boolean z11, PlatformMagnifierFactory platformMagnifierFactory, k kVar) {
        this(cVar, cVar2, cVar3, f, z10, j10, f8, f10, z11, platformMagnifierFactory);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.sourceCenter == magnifierElement.sourceCenter && this.magnifierCenter == magnifierElement.magnifierCenter && this.zoom == magnifierElement.zoom && this.useTextDefault == magnifierElement.useTextDefault && DpSize.m6934equalsimpl0(this.size, magnifierElement.size) && Dp.m6844equalsimpl0(this.cornerRadius, magnifierElement.cornerRadius) && Dp.m6844equalsimpl0(this.elevation, magnifierElement.elevation) && this.clippingEnabled == magnifierElement.clippingEnabled && this.onSizeChanged == magnifierElement.onSizeChanged && s.b(this.platformMagnifierFactory, magnifierElement.platformMagnifierFactory);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = this.sourceCenter.hashCode() * 31;
        c cVar = this.magnifierCenter;
        int iD = a5.a.d(b.b(this.elevation, b.b(this.cornerRadius, (DpSize.m6939hashCodeimpl(this.size) + a5.a.d(a5.a.b(this.zoom, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.useTextDefault)) * 31, 31), 31), 31, this.clippingEnabled);
        c cVar2 = this.onSizeChanged;
        return this.platformMagnifierFactory.hashCode() + ((iD + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("magnifier");
        inspectorInfo.getProperties().set("sourceCenter", this.sourceCenter);
        inspectorInfo.getProperties().set("magnifierCenter", this.magnifierCenter);
        inspectorInfo.getProperties().set("zoom", Float.valueOf(this.zoom));
        inspectorInfo.getProperties().set("size", DpSize.m6925boximpl(this.size));
        b.j(this.elevation, b.j(this.cornerRadius, inspectorInfo.getProperties(), "cornerRadius", inspectorInfo), "elevation", inspectorInfo).set("clippingEnabled", Boolean.valueOf(this.clippingEnabled));
    }

    public /* synthetic */ MagnifierElement(c cVar, c cVar2, c cVar3, float f, boolean z10, long j10, float f8, float f10, boolean z11, PlatformMagnifierFactory platformMagnifierFactory, int i10, k kVar) {
        this(cVar, (i10 & 2) != 0 ? null : cVar2, (i10 & 4) != 0 ? null : cVar3, (i10 & 8) != 0 ? Float.NaN : f, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? DpSize.Companion.m6946getUnspecifiedMYxV2XQ() : j10, (i10 & 64) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f8, (i10 & 128) != 0 ? Dp.Companion.m6859getUnspecifiedD9Ej5fM() : f10, (i10 & 256) != 0 ? true : z11, platformMagnifierFactory, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public MagnifierNode create() {
        return new MagnifierNode(this.sourceCenter, this.magnifierCenter, this.onSizeChanged, this.zoom, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, this.platformMagnifierFactory, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(MagnifierNode magnifierNode) {
        magnifierNode.m299update5F03MCQ(this.sourceCenter, this.magnifierCenter, this.zoom, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, this.onSizeChanged, this.platformMagnifierFactory);
    }

    private MagnifierElement(c cVar, c cVar2, c cVar3, float f, boolean z10, long j10, float f8, float f10, boolean z11, PlatformMagnifierFactory platformMagnifierFactory) {
        this.sourceCenter = cVar;
        this.magnifierCenter = cVar2;
        this.onSizeChanged = cVar3;
        this.zoom = f;
        this.useTextDefault = z10;
        this.size = j10;
        this.cornerRadius = f8;
        this.elevation = f10;
        this.clippingEnabled = z11;
        this.platformMagnifierFactory = platformMagnifierFactory;
    }
}
