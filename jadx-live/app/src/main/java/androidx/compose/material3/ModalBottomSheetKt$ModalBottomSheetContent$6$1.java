package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheetContent$6$1 extends t implements s9.c {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $predictiveBackProgress;
    final /* synthetic */ SheetState $sheetState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetContent$6$1(SheetState sheetState, Animatable<Float, AnimationVector1D> animatable) {
        super(1);
        this.$sheetState = sheetState;
        this.$predictiveBackProgress = animatable;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        float offset = this.$sheetState.getAnchoredDraggableState$material3_release().getOffset();
        float fM3954getHeightimpl = Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc());
        if (Float.isNaN(offset) || Float.isNaN(fM3954getHeightimpl) || fM3954getHeightimpl == 0.0f) {
            return;
        }
        float fFloatValue = this.$predictiveBackProgress.getValue().floatValue();
        graphicsLayerScope.setScaleX(ModalBottomSheetKt.calculatePredictiveBackScaleX(graphicsLayerScope, fFloatValue));
        graphicsLayerScope.setScaleY(ModalBottomSheetKt.calculatePredictiveBackScaleY(graphicsLayerScope, fFloatValue));
        graphicsLayerScope.mo4333setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, (offset + fM3954getHeightimpl) / fM3954getHeightimpl));
    }
}
