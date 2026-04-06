package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.LayoutDirection;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DropShadowPainter extends Painter {
    private float alpha;
    private ColorFilter colorFilter;
    private LayoutDirection layoutDirection;
    private final DropShadowRendererProvider renderCreator;
    private final Shadow shadow;
    private final Shape shape;

    public DropShadowPainter(Shape shape, Shadow shadow, DropShadowRendererProvider dropShadowRendererProvider) {
        this.shape = shape;
        this.shadow = shadow;
        this.renderCreator = dropShadowRendererProvider;
        this.alpha = 1.0f;
        this.layoutDirection = LayoutDirection.Ltr;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo4820getIntrinsicSizeNHjbRc() {
        return Size.Companion.m3965getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(DrawScope drawScope) {
        DropShadowRenderer dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0 = this.renderCreator.mo4827obtainDropShadowRenderereZhPAX0(this.shape, drawScope.mo4700getSizeNHjbRc(), drawScope.getLayoutDirection(), drawScope, this.shadow);
        float fMo374toPx0680j_4 = drawScope.mo374toPx0680j_4(DpOffset.m6900getXD9Ej5fM(this.shadow.m4845getOffsetRKDOV3M()));
        float fMo374toPx0680j_42 = drawScope.mo374toPx0680j_4(DpOffset.m6902getYD9Ej5fM(this.shadow.m4845getOffsetRKDOV3M()));
        drawScope.getDrawContext().getTransform().translate(fMo374toPx0680j_4, fMo374toPx0680j_42);
        try {
            dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0.m4849drawShadowerFMhIw(drawScope, this.colorFilter, drawScope.mo4700getSizeNHjbRc(), dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0.getShadow().m4844getColor0d7_KjU(), dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0.getShadow().getBrush(), h.b(this.alpha * dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0.getShadow().getAlpha(), 0.0f, 1.0f), dropShadowRendererMo4827obtainDropShadowRenderereZhPAX0.getShadow().m4843getBlendMode0nO6VwU());
        } finally {
            drawScope.getDrawContext().getTransform().translate(-fMo374toPx0680j_4, -fMo374toPx0680j_42);
        }
    }

    public DropShadowPainter(Shape shape, Shadow shadow) {
        this(shape, shadow, DropShadowRendererProvider.Companion.getDefault());
    }
}
