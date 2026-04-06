package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.CompositeShaderBrush;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.ShaderKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DropShadowRenderer extends ShadowRenderer {
    private CompositeShaderBrush compositeShader;
    private final Paint paint;
    private final Shadow shadow;
    private ImageBitmap shadowBitmap;

    public DropShadowRenderer(Shadow shadow, Outline outline) {
        super(outline);
        this.shadow = shadow;
        this.paint = AndroidPaint_androidKt.Paint();
    }

    /* JADX INFO: renamed from: createOuterShadowBitmap-Cqks5Fs, reason: not valid java name */
    private final ImageBitmap m4836createOuterShadowBitmapCqks5Fs(long j10, Path path, float f, float f8) {
        float f10 = 2;
        float f11 = (f10 * f8) + (f * f10);
        ImageBitmap imageBitmapM4368ImageBitmapx__hDU$default = ImageBitmapKt.m4368ImageBitmapx__hDU$default((int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)) + f11), (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11), ImageBitmapConfig.Companion.m4362getAlpha8_sVssgQ(), false, null, 24, null);
        Canvas Canvas = CanvasKt.Canvas(imageBitmapM4368ImageBitmapx__hDU$default);
        if (f8 <= 0.0f) {
            BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, 0, 11, null);
            Canvas.translate(f, f);
            Canvas.drawPath(path, this.paint);
            return imageBitmapM4368ImageBitmapx__hDU$default;
        }
        float f12 = f + f8;
        Canvas.translate(f12, f12);
        Canvas.drawPath(path, this.paint);
        Paint paintM4835configureShadowFoewPVk$default = BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, PaintingStyle.Companion.m4411getStrokeTiuSbCo(), 3, null);
        paintM4835configureShadowFoewPVk$default.setStrokeWidth(2.0f * f8);
        Canvas.drawPath(path, paintM4835configureShadowFoewPVk$default);
        return imageBitmapM4368ImageBitmapx__hDU$default;
    }

    /* JADX INFO: renamed from: createOuterShadowBitmap-D_oqF2M, reason: not valid java name */
    private final ImageBitmap m4837createOuterShadowBitmapD_oqF2M(long j10, float f, float f8, long j11) {
        float f10 = 2;
        float f11 = (f10 * f8) + (f * f10);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) + f11;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11;
        ImageBitmap imageBitmapM4368ImageBitmapx__hDU$default = ImageBitmapKt.m4368ImageBitmapx__hDU$default((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), ImageBitmapConfig.Companion.m4362getAlpha8_sVssgQ(), false, null, 24, null);
        CanvasKt.Canvas(imageBitmapM4368ImageBitmapx__hDU$default).drawRoundRect(f, f, fIntBitsToFloat - f, fIntBitsToFloat2 - f, Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, 0, 11, null));
        return imageBitmapM4368ImageBitmapx__hDU$default;
    }

    private final Brush obtainCompositeBrush(ImageBitmap imageBitmap, Brush brush) {
        CompositeShaderBrush compositeShaderBrush = this.compositeShader;
        if (compositeShaderBrush != null && s.b(compositeShaderBrush.getSrcBrush(), brush)) {
            return compositeShaderBrush;
        }
        Brush.Companion companion = Brush.Companion;
        ShaderBrush ShaderBrush = BrushKt.ShaderBrush(ShaderKt.m4460ImageShaderF49vj9s$default(imageBitmap, 0, 0, 6, null));
        if (brush instanceof ShaderBrush) {
            brush = BrushKt.ShaderBrush(((ShaderBrush) brush).mo4101createShaderuvyYCjk(Size.m3948constructorimpl((((long) Float.floatToRawIntBits(imageBitmap.getWidth())) << 32) | (((long) Float.floatToRawIntBits(imageBitmap.getHeight())) & 4294967295L))));
        }
        Brush brushM4090composite7EN7VTw = companion.m4090composite7EN7VTw(ShaderBrush, brush, BlendMode.Companion.m4071getSrcIn0nO6VwU());
        s.e(brushM4090composite7EN7VTw, "null cannot be cast to non-null type androidx.compose.ui.graphics.CompositeShaderBrush");
        CompositeShaderBrush compositeShaderBrush2 = (CompositeShaderBrush) brushM4090composite7EN7VTw;
        this.compositeShader = compositeShaderBrush2;
        return compositeShaderBrush2;
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* JADX INFO: renamed from: buildShadow-_SMYjrA, reason: not valid java name */
    public void mo4838buildShadow_SMYjrA(DrawScope drawScope, long j10, long j11, Path path) {
        DropShadowRenderer dropShadowRenderer;
        ImageBitmap imageBitmapM4837createOuterShadowBitmapD_oqF2M;
        float fMo374toPx0680j_4 = drawScope.mo374toPx0680j_4(this.shadow.m4846getRadiusD9Ej5fM());
        float fMo374toPx0680j_42 = drawScope.mo374toPx0680j_4(this.shadow.m4847getSpreadD9Ej5fM());
        if (path != null) {
            dropShadowRenderer = this;
            imageBitmapM4837createOuterShadowBitmapD_oqF2M = dropShadowRenderer.m4836createOuterShadowBitmapCqks5Fs(j10, path, fMo374toPx0680j_4, fMo374toPx0680j_42);
        } else {
            dropShadowRenderer = this;
            imageBitmapM4837createOuterShadowBitmapD_oqF2M = dropShadowRenderer.m4837createOuterShadowBitmapD_oqF2M(j10, fMo374toPx0680j_4, fMo374toPx0680j_42, j11);
        }
        dropShadowRenderer.shadowBitmap = imageBitmapM4837createOuterShadowBitmapD_oqF2M;
    }

    public final Shadow getShadow() {
        return this.shadow;
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* JADX INFO: renamed from: onDrawShadow-MLmccfk, reason: not valid java name */
    public void mo4839onDrawShadowMLmccfk(DrawScope drawScope, long j10, long j11, Path path, float f, ColorFilter colorFilter, Brush brush, int i10) {
        ImageBitmap imageBitmap = this.shadowBitmap;
        if (imageBitmap != null) {
            float f8 = -(drawScope.mo374toPx0680j_4(this.shadow.m4847getSpreadD9Ej5fM()) + drawScope.mo374toPx0680j_4(this.shadow.m4846getRadiusD9Ej5fM()));
            if (brush == null || colorFilter != null) {
                DrawScope.m4684drawImagegbVJVH8$default(drawScope, imageBitmap, Offset.m3880constructorimpl((4294967295L & ((long) Float.floatToRawIntBits(f8))) | (Float.floatToRawIntBits(f8) << 32)), f, null, colorFilter, i10, 8, null);
                return;
            }
            Brush brushObtainCompositeBrush = obtainCompositeBrush(imageBitmap, brush);
            drawScope.getDrawContext().getTransform().translate(f8, f8);
            try {
                float width = imageBitmap.getWidth();
                DrawScope.m4693drawRectAsUm42w$default(drawScope, brushObtainCompositeBrush, 0L, Size.m3948constructorimpl((((long) Float.floatToRawIntBits(imageBitmap.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)), f, null, null, i10, 50, null);
            } finally {
                float f10 = -f8;
                drawScope.getDrawContext().getTransform().translate(f10, f10);
            }
        }
    }
}
