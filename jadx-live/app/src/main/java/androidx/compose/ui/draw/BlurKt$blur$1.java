package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BlurKt$blur$1 extends t implements c {
    final /* synthetic */ boolean $clip;
    final /* synthetic */ Shape $edgeTreatment;
    final /* synthetic */ float $radiusX;
    final /* synthetic */ float $radiusY;
    final /* synthetic */ int $tileMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurKt$blur$1(float f, float f8, int i10, Shape shape, boolean z10) {
        super(1);
        this.$radiusX = f;
        this.$radiusY = f8;
        this.$tileMode = i10;
        this.$edgeTreatment = shape;
        this.$clip = z10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        float fMo374toPx0680j_4 = graphicsLayerScope.mo374toPx0680j_4(this.$radiusX);
        float fMo374toPx0680j_42 = graphicsLayerScope.mo374toPx0680j_4(this.$radiusY);
        graphicsLayerScope.setRenderEffect((fMo374toPx0680j_4 <= 0.0f || fMo374toPx0680j_42 <= 0.0f) ? null : RenderEffectKt.m4451BlurEffect3YTHUZs(fMo374toPx0680j_4, fMo374toPx0680j_42, this.$tileMode));
        Shape rectangleShape = this.$edgeTreatment;
        if (rectangleShape == null) {
            rectangleShape = RectangleShapeKt.getRectangleShape();
        }
        graphicsLayerScope.setShape(rectangleShape);
        graphicsLayerScope.setClip(this.$clip);
    }
}
