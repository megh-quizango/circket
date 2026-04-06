package androidx.compose.material3;

import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
final class RippleNodeFactory implements IndicationNodeFactory {
    private final boolean bounded;
    private final long color;
    private final ColorProducer colorProducer;
    private final float radius;

    public /* synthetic */ RippleNodeFactory(boolean z10, float f, long j10, k kVar) {
        this(z10, f, j10);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public DelegatableNode create(InteractionSource interactionSource) {
        ColorProducer colorProducer = this.colorProducer;
        if (colorProducer == null) {
            colorProducer = new ColorProducer() { // from class: androidx.compose.material3.RippleNodeFactory$create$colorProducer$1
                @Override // androidx.compose.ui.graphics.ColorProducer
                /* JADX INFO: renamed from: invoke-0d7_KjU */
                public final long mo1806invoke0d7_KjU() {
                    return this.this$0.color;
                }
            };
        }
        return new DelegatingThemeAwareRippleNode(interactionSource, this.bounded, this.radius, colorProducer, null);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleNodeFactory)) {
            return false;
        }
        RippleNodeFactory rippleNodeFactory = (RippleNodeFactory) obj;
        if (this.bounded == rippleNodeFactory.bounded && Dp.m6844equalsimpl0(this.radius, rippleNodeFactory.radius) && s.b(this.colorProducer, rippleNodeFactory.colorProducer)) {
            return Color.m4133equalsimpl0(this.color, rippleNodeFactory.color);
        }
        return false;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public int hashCode() {
        int iB = androidx.compose.foundation.b.b(this.radius, Boolean.hashCode(this.bounded) * 31, 31);
        ColorProducer colorProducer = this.colorProducer;
        return Color.m4139hashCodeimpl(this.color) + ((iB + (colorProducer != null ? colorProducer.hashCode() : 0)) * 31);
    }

    public /* synthetic */ RippleNodeFactory(boolean z10, float f, ColorProducer colorProducer, k kVar) {
        this(z10, f, colorProducer);
    }

    private RippleNodeFactory(boolean z10, float f, ColorProducer colorProducer, long j10) {
        this.bounded = z10;
        this.radius = f;
        this.colorProducer = colorProducer;
        this.color = j10;
    }

    private RippleNodeFactory(boolean z10, float f, ColorProducer colorProducer) {
        this(z10, f, colorProducer, Color.Companion.m4168getUnspecified0d7_KjU());
    }

    private RippleNodeFactory(boolean z10, float f, long j10) {
        this(z10, f, (ColorProducer) null, j10);
    }
}
