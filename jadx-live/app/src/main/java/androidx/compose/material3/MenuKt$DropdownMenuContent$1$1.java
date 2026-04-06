package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MenuKt$DropdownMenuContent$1$1 extends t implements s9.c {
    final /* synthetic */ State<Float> $alpha$delegate;
    final /* synthetic */ MutableTransitionState<Boolean> $expandedState;
    final /* synthetic */ boolean $isInspecting;
    final /* synthetic */ State<Float> $scale$delegate;
    final /* synthetic */ MutableState<TransformOrigin> $transformOriginState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuKt$DropdownMenuContent$1$1(boolean z10, MutableTransitionState<Boolean> mutableTransitionState, MutableState<TransformOrigin> mutableState, State<Float> state, State<Float> state2) {
        super(1);
        this.$isInspecting = z10;
        this.$expandedState = mutableTransitionState;
        this.$transformOriginState = mutableState;
        this.$scale$delegate = state;
        this.$alpha$delegate = state2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        float fDropdownMenuContent_Qj0Zi0g$lambda$1 = 0.8f;
        float fDropdownMenuContent_Qj0Zi0g$lambda$3 = 1.0f;
        graphicsLayerScope.setScaleX(!this.$isInspecting ? MenuKt.DropdownMenuContent_Qj0Zi0g$lambda$1(this.$scale$delegate) : this.$expandedState.getTargetState().booleanValue() ? 1.0f : 0.8f);
        if (!this.$isInspecting) {
            fDropdownMenuContent_Qj0Zi0g$lambda$1 = MenuKt.DropdownMenuContent_Qj0Zi0g$lambda$1(this.$scale$delegate);
        } else if (this.$expandedState.getTargetState().booleanValue()) {
            fDropdownMenuContent_Qj0Zi0g$lambda$1 = 1.0f;
        }
        graphicsLayerScope.setScaleY(fDropdownMenuContent_Qj0Zi0g$lambda$1);
        if (!this.$isInspecting) {
            fDropdownMenuContent_Qj0Zi0g$lambda$3 = MenuKt.DropdownMenuContent_Qj0Zi0g$lambda$3(this.$alpha$delegate);
        } else if (!this.$expandedState.getTargetState().booleanValue()) {
            fDropdownMenuContent_Qj0Zi0g$lambda$3 = 0.0f;
        }
        graphicsLayerScope.setAlpha(fDropdownMenuContent_Qj0Zi0g$lambda$3);
        graphicsLayerScope.mo4333setTransformOrigin__ExYCQ(this.$transformOriginState.getValue().m4538unboximpl());
    }
}
