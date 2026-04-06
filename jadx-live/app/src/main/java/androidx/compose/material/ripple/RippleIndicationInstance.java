package androidx.compose.material.ripple;

import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import d9.e;
import ea.c0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@e
public abstract class RippleIndicationInstance implements IndicationInstance {
    public static final int $stable = 8;
    private final boolean bounded;
    private final StateLayer stateLayer;

    public RippleIndicationInstance(boolean z10, State<RippleAlpha> state) {
        this.bounded = z10;
        this.stateLayer = new StateLayer(z10, new RippleIndicationInstance$stateLayer$1(state));
    }

    public abstract void addRipple(PressInteraction.Press press, c0 c0Var);

    /* JADX INFO: renamed from: drawStateLayer-H2RKhps, reason: not valid java name */
    public final void m1479drawStateLayerH2RKhps(DrawScope drawScope, float f, long j10) {
        this.stateLayer.m1487drawStateLayermxwnekA(drawScope, Float.isNaN(f) ? RippleAnimationKt.m1475getRippleEndRadiuscSwnlzA(drawScope, this.bounded, drawScope.mo4700getSizeNHjbRc()) : drawScope.mo374toPx0680j_4(f), j10);
    }

    public abstract void removeRipple(PressInteraction.Press press);

    public final void updateStateLayer$material_ripple_release(Interaction interaction, c0 c0Var) {
        this.stateLayer.handleInteraction$material_ripple_release(interaction, c0Var);
    }
}
