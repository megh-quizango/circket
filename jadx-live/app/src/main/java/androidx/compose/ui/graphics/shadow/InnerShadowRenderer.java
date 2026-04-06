package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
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
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.ShaderKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.DpOffset;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InnerShadowRenderer extends ShadowRenderer {
    private CompositeShaderBrush compositeShader;
    private float[] matrix;
    private final Paint paint;
    private final Shadow shadow;
    private ShaderBrush shadowMask;

    public InnerShadowRenderer(Shadow shadow, Outline outline) {
        super(outline);
        this.shadow = shadow;
        this.paint = AndroidPaint_androidKt.Paint();
    }

    /* JADX INFO: renamed from: createInnerPathShadowBrush-LjSzlW0, reason: not valid java name */
    private final ShaderBrush m4840createInnerPathShadowBrushLjSzlW0(long j10, Path path, float f, float f8, float f10, float f11) {
        ImageBitmap imageBitmapM4368ImageBitmapx__hDU$default;
        int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j10 >> 32)));
        int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        if (f8 > 0.0f) {
            Rect bounds = path.getBounds();
            float right = bounds.getRight() - bounds.getLeft();
            float bottom = bounds.getBottom() - bounds.getTop();
            imageBitmapM4368ImageBitmapx__hDU$default = ImageBitmapKt.m4368ImageBitmapx__hDU$default((int) Math.ceil(right), (int) Math.ceil(bottom), ImageBitmapConfig.Companion.m4362getAlpha8_sVssgQ(), false, null, 24, null);
            Canvas Canvas = CanvasKt.Canvas(imageBitmapM4368ImageBitmapx__hDU$default);
            Canvas.drawPath(path, this.paint);
            Canvas.m4104clipRectN_I0leg$default(Canvas, 0.0f, 0.0f, right, bottom, 0, 16, null);
            Paint paintM4835configureShadowFoewPVk$default = BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, BlendMode.Companion.m4046getClear0nO6VwU(), null, PaintingStyle.Companion.m4411getStrokeTiuSbCo(), 5, null);
            paintM4835configureShadowFoewPVk$default.setStrokeWidth(2.0f * f8);
            Canvas.drawPath(path, paintM4835configureShadowFoewPVk$default);
        } else {
            imageBitmapM4368ImageBitmapx__hDU$default = null;
        }
        int iCeil3 = ((int) Math.ceil(f)) * 2;
        ImageBitmap imageBitmapM4368ImageBitmapx__hDU$default2 = ImageBitmapKt.m4368ImageBitmapx__hDU$default(iCeil + iCeil3, iCeil2 + iCeil3, ImageBitmapConfig.Companion.m4362getAlpha8_sVssgQ(), false, null, 24, null);
        Canvas Canvas2 = CanvasKt.Canvas(imageBitmapM4368ImageBitmapx__hDU$default2);
        if (imageBitmapM4368ImageBitmapx__hDU$default != null) {
            Canvas2.drawRect(0.0f, 0.0f, imageBitmapM4368ImageBitmapx__hDU$default2.getWidth(), imageBitmapM4368ImageBitmapx__hDU$default2.getHeight(), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, null, 0, 15, null));
            Canvas2.mo3986drawImaged4ec7I(imageBitmapM4368ImageBitmapx__hDU$default, Offset.m3880constructorimpl((4294967295L & ((long) Float.floatToRawIntBits(f11))) | (((long) Float.floatToRawIntBits(f10)) << 32)), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, BlendMode.Companion.m4074getXor0nO6VwU(), f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, 0, 9, null));
            return BrushKt.ShaderBrush(ShaderKt.m4460ImageShaderF49vj9s$default(imageBitmapM4368ImageBitmapx__hDU$default2, 0, 0, 6, null));
        }
        Canvas2.save();
        Canvas2.translate(f10, f11);
        Canvas2.drawPath(path, BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, 0, 11, null));
        Canvas2.restore();
        Canvas2.drawRect(0.0f, 0.0f, imageBitmapM4368ImageBitmapx__hDU$default2.getWidth(), imageBitmapM4368ImageBitmapx__hDU$default2.getHeight(), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, BlendMode.Companion.m4074getXor0nO6VwU(), null, 0, 13, null));
        return BrushKt.ShaderBrush(ShaderKt.m4460ImageShaderF49vj9s$default(imageBitmapM4368ImageBitmapx__hDU$default2, 0, 0, 6, null));
    }

    /* JADX INFO: renamed from: createInnerShadowBrush-u1Psq-8, reason: not valid java name */
    private final ShaderBrush m4841createInnerShadowBrushu1Psq8(long j10, float f, float f8, float f10, float f11, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        ImageBitmap imageBitmapM4368ImageBitmapx__hDU$default = ImageBitmapKt.m4368ImageBitmapx__hDU$default((int) Math.ceil(Float.intBitsToFloat(i10)), (int) Math.ceil(Float.intBitsToFloat(i11)), ImageBitmapConfig.Companion.m4362getAlpha8_sVssgQ(), false, null, 24, null);
        Canvas Canvas = CanvasKt.Canvas(imageBitmapM4368ImageBitmapx__hDU$default);
        float f12 = f10 + f8;
        float f13 = f11 + f8;
        Canvas.drawRoundRect(f12, f13, Math.max(f12, (Float.intBitsToFloat(i10) + f10) - f8), Math.max(f13, (Float.intBitsToFloat(i11) + f11) - f8), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, 0, f > 0.0f ? Blur_androidKt.BlurFilter(f) : null, 0, 11, null));
        Canvas.drawRect(0.0f, 0.0f, imageBitmapM4368ImageBitmapx__hDU$default.getWidth(), imageBitmapM4368ImageBitmapx__hDU$default.getHeight(), BlurKt.m4835configureShadowFoewPVk$default(this.paint, 0L, BlendMode.Companion.m4074getXor0nO6VwU(), null, 0, 13, null));
        return BrushKt.ShaderBrush(ShaderKt.m4460ImageShaderF49vj9s$default(imageBitmapM4368ImageBitmapx__hDU$default, 0, 0, 6, null));
    }

    private final CompositeShaderBrush obtainCompositeBrush(ShaderBrush shaderBrush, Brush brush) {
        CompositeShaderBrush compositeShaderBrush = this.compositeShader;
        if (compositeShaderBrush != null && s.b(compositeShaderBrush.getSrcBrush(), brush)) {
            return compositeShaderBrush;
        }
        CompositeShaderBrush compositeShaderBrush2 = new CompositeShaderBrush(BrushKt.toShaderBrush(shaderBrush), BrushKt.toShaderBrush(brush), BlendMode.Companion.m4071getSrcIn0nO6VwU(), null);
        this.compositeShader = compositeShaderBrush2;
        return compositeShaderBrush2;
    }

    /* JADX INFO: renamed from: obtainMatrix-sQKQjiQ, reason: not valid java name */
    private final float[] m4842obtainMatrixsQKQjiQ() {
        float[] fArr = this.matrix;
        if (fArr != null) {
            return fArr;
        }
        float[] fArrM4373constructorimpl$default = Matrix.m4373constructorimpl$default(null, 1, null);
        this.matrix = fArrM4373constructorimpl$default;
        return fArrM4373constructorimpl$default;
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* JADX INFO: renamed from: buildShadow-_SMYjrA */
    public void mo4838buildShadow_SMYjrA(DrawScope drawScope, long j10, long j11, Path path) {
        float fMo374toPx0680j_4 = drawScope.mo374toPx0680j_4(this.shadow.m4846getRadiusD9Ej5fM());
        float fMo374toPx0680j_42 = drawScope.mo374toPx0680j_4(this.shadow.m4847getSpreadD9Ej5fM());
        float fMo374toPx0680j_43 = drawScope.mo374toPx0680j_4(DpOffset.m6900getXD9Ej5fM(this.shadow.m4845getOffsetRKDOV3M()));
        float fMo374toPx0680j_44 = drawScope.mo374toPx0680j_4(DpOffset.m6902getYD9Ej5fM(this.shadow.m4845getOffsetRKDOV3M()));
        this.shadowMask = path != null ? m4840createInnerPathShadowBrushLjSzlW0(j10, path, fMo374toPx0680j_4, fMo374toPx0680j_42, fMo374toPx0680j_43, fMo374toPx0680j_44) : m4841createInnerShadowBrushu1Psq8(j10, fMo374toPx0680j_4, fMo374toPx0680j_42, fMo374toPx0680j_43, fMo374toPx0680j_44, j11);
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* JADX INFO: renamed from: onDrawShadow-MLmccfk */
    public void mo4839onDrawShadowMLmccfk(DrawScope drawScope, long j10, long j11, Path path, float f, ColorFilter colorFilter, Brush brush, int i10) {
        ShaderBrush shaderBrushObtainCompositeBrush = this.shadowMask;
        if (shaderBrushObtainCompositeBrush != null) {
            if (this.shadow.getBrush() instanceof ShaderBrush) {
                shaderBrushObtainCompositeBrush = obtainCompositeBrush(shaderBrushObtainCompositeBrush, this.shadow.getBrush());
            }
            ShaderBrush shaderBrush = shaderBrushObtainCompositeBrush;
            if (path != null) {
                DrawScope.m4689drawPathGBMwjPU$default(drawScope, path, shaderBrush, f, null, colorFilter, i10, 8, null);
            } else if (CornerRadius.m3847equalsimpl0(j11, CornerRadius.Companion.m3860getZerokKHJgLs())) {
                DrawScope.m4693drawRectAsUm42w$default(drawScope, shaderBrush, 0L, 0L, f, null, colorFilter, i10, 22, null);
            } else {
                DrawScope.m4695drawRoundRectZuiqVtQ$default(drawScope, shaderBrush, 0L, 0L, j11, f, null, colorFilter, this.shadow.m4843getBlendMode0nO6VwU(), 38, null);
            }
        }
    }
}
