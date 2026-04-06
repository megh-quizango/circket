package androidx.compose.material.ripple;

import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RippleIndicationInstance$stateLayer$1 extends t implements s9.a {
    final /* synthetic */ State<RippleAlpha> $rippleAlpha;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RippleIndicationInstance$stateLayer$1(State<RippleAlpha> state) {
        super(0);
        this.$rippleAlpha = state;
    }

    @Override // s9.a
    public final RippleAlpha invoke() {
        return this.$rippleAlpha.getValue();
    }
}
