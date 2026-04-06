package androidx.compose.ui.draw;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.unit.Dp;
import d9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ShadowKt {
    @Stable
    public static final Modifier dropShadow(Modifier modifier, Shape shape, Shadow shadow) {
        return modifier.then(new SimpleDropShadowElement(shape, shadow));
    }

    @Stable
    public static final Modifier innerShadow(Modifier modifier, Shape shape, Shadow shadow) {
        return modifier.then(new SimpleInnerShadowElement(shape, shadow));
    }

    @Stable
    /* JADX INFO: renamed from: shadow-s4CzXII, reason: not valid java name */
    public static final Modifier m3731shadows4CzXII(Modifier modifier, float f, Shape shape, boolean z10, long j10, long j11) {
        return (Dp.m6838compareTo0680j_4(f, Dp.m6839constructorimpl((float) 0)) > 0 || z10) ? modifier.then(new ShadowGraphicsLayerElement(f, shape, z10, j10, j11, null)) : modifier;
    }

    /* JADX INFO: renamed from: shadow-s4CzXII$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3732shadows4CzXII$default(Modifier modifier, float f, Shape shape, boolean z10, long j10, long j11, int i10, Object obj) {
        boolean z11;
        Shape rectangleShape = (i10 & 2) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        if ((i10 & 4) != 0) {
            z11 = false;
            if (Dp.m6838compareTo0680j_4(f, Dp.m6839constructorimpl(0)) > 0) {
                z11 = true;
            }
        } else {
            z11 = z10;
        }
        return m3731shadows4CzXII(modifier, f, rectangleShape, z11, (i10 & 8) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j10, (i10 & 16) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j11);
    }

    @Stable
    @e
    /* JADX INFO: renamed from: shadow-ziNgDLE, reason: not valid java name */
    public static final /* synthetic */ Modifier m3733shadowziNgDLE(Modifier modifier, float f, Shape shape, boolean z10) {
        return m3731shadows4CzXII(modifier, f, shape, z10, GraphicsLayerScopeKt.getDefaultShadowColor(), GraphicsLayerScopeKt.getDefaultShadowColor());
    }

    /* JADX INFO: renamed from: shadow-ziNgDLE$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3734shadowziNgDLE$default(Modifier modifier, float f, Shape shape, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            shape = RectangleShapeKt.getRectangleShape();
        }
        if ((i10 & 4) != 0) {
            z10 = false;
            if (Dp.m6838compareTo0680j_4(f, Dp.m6839constructorimpl(0)) > 0) {
                z10 = true;
            }
        }
        return m3733shadowziNgDLE(modifier, f, shape, z10);
    }

    @Stable
    public static final Modifier dropShadow(Modifier modifier, Shape shape, c cVar) {
        return modifier.then(new BlockDropShadowElement(shape, cVar));
    }

    @Stable
    public static final Modifier innerShadow(Modifier modifier, Shape shape, c cVar) {
        return modifier.then(new BlockInnerShadowElement(shape, cVar));
    }
}
