package androidx.compose.ui.graphics;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class GraphicsLayerModifierKt {
    @Stable
    public static final Modifier graphicsLayer(Modifier modifier, s9.c cVar) {
        return modifier.then(new BlockGraphicsLayerElement(cVar));
    }

    @Stable
    @d9.e
    /* JADX INFO: renamed from: graphicsLayer-2Xn7asI, reason: not valid java name */
    public static final /* synthetic */ Modifier m4292graphicsLayer2Xn7asI(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, RenderEffect renderEffect) {
        return m4296graphicsLayer_6ThJ44(modifier, f, f8, f10, f11, f12, f13, f14, f15, f16, f17, j10, shape, z10, renderEffect, GraphicsLayerScopeKt.getDefaultShadowColor(), GraphicsLayerScopeKt.getDefaultShadowColor(), CompositingStrategy.Companion.m4221getAutoNrFUSI(), BlendMode.Companion.m4073getSrcOver0nO6VwU(), null);
    }

    @Stable
    @d9.e
    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ, reason: not valid java name */
    public static final /* synthetic */ Modifier m4294graphicsLayerAp8cVGQ(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, RenderEffect renderEffect, long j11, long j12, int i10) {
        return m4296graphicsLayer_6ThJ44(modifier, f, f8, f10, f11, f12, f13, f14, f15, f16, f17, j10, shape, z10, renderEffect, j11, j12, i10, BlendMode.Companion.m4073getSrcOver0nO6VwU(), null);
    }

    @Stable
    /* JADX INFO: renamed from: graphicsLayer-_6ThJ44, reason: not valid java name */
    public static final Modifier m4296graphicsLayer_6ThJ44(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, RenderEffect renderEffect, long j11, long j12, int i10, int i11, ColorFilter colorFilter) {
        return modifier.then(new GraphicsLayerElement(f, f8, f10, f11, f12, f13, f14, f15, f16, f17, j10, shape, z10, renderEffect, j11, j12, i10, i11, colorFilter, null));
    }

    /* JADX INFO: renamed from: graphicsLayer-_6ThJ44$default, reason: not valid java name */
    public static /* synthetic */ Modifier m4297graphicsLayer_6ThJ44$default(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, RenderEffect renderEffect, long j11, long j12, int i10, int i11, ColorFilter colorFilter, int i12, Object obj) {
        return m4296graphicsLayer_6ThJ44(modifier, (i12 & 1) != 0 ? 1.0f : f, (i12 & 2) != 0 ? 1.0f : f8, (i12 & 4) == 0 ? f10 : 1.0f, (i12 & 8) != 0 ? 0.0f : f11, (i12 & 16) != 0 ? 0.0f : f12, (i12 & 32) != 0 ? 0.0f : f13, (i12 & 64) != 0 ? 0.0f : f14, (i12 & 128) != 0 ? 0.0f : f15, (i12 & 256) == 0 ? f16 : 0.0f, (i12 & 512) != 0 ? 8.0f : f17, (i12 & 1024) != 0 ? TransformOrigin.Companion.m4539getCenterSzJe1aQ() : j10, (i12 & 2048) != 0 ? RectangleShapeKt.getRectangleShape() : shape, (i12 & 4096) != 0 ? false : z10, (i12 & 8192) != 0 ? null : renderEffect, (i12 & 16384) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j11, (32768 & i12) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : j12, (65536 & i12) != 0 ? CompositingStrategy.Companion.m4221getAutoNrFUSI() : i10, (i12 & 131072) != 0 ? BlendMode.Companion.m4073getSrcOver0nO6VwU() : i11, (i12 & 262144) != 0 ? null : colorFilter);
    }

    @Stable
    @d9.e
    /* JADX INFO: renamed from: graphicsLayer-pANQ8Wg, reason: not valid java name */
    public static final /* synthetic */ Modifier m4298graphicsLayerpANQ8Wg(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, RenderEffect renderEffect, long j11, long j12) {
        return m4296graphicsLayer_6ThJ44(modifier, f, f8, f10, f11, f12, f13, f14, f15, f16, f17, j10, shape, z10, renderEffect, j11, j12, CompositingStrategy.Companion.m4221getAutoNrFUSI(), BlendMode.Companion.m4073getSrcOver0nO6VwU(), null);
    }

    @Stable
    @d9.e
    /* JADX INFO: renamed from: graphicsLayer-sKFY_QE, reason: not valid java name */
    public static final /* synthetic */ Modifier m4300graphicsLayersKFY_QE(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10) {
        return m4297graphicsLayer_6ThJ44$default(modifier, f, f8, f10, f11, f12, f13, f14, f15, f16, f17, j10, shape, z10, null, 0L, 0L, 0, BlendMode.Companion.m4073getSrcOver0nO6VwU(), null, 114688, null);
    }

    /* JADX INFO: renamed from: graphicsLayer-sKFY_QE$default, reason: not valid java name */
    public static /* synthetic */ Modifier m4301graphicsLayersKFY_QE$default(Modifier modifier, float f, float f8, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, long j10, Shape shape, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        return m4300graphicsLayersKFY_QE(modifier, f, (i10 & 2) != 0 ? 1.0f : f8, (i10 & 4) == 0 ? f10 : 1.0f, (i10 & 8) != 0 ? 0.0f : f11, (i10 & 16) != 0 ? 0.0f : f12, (i10 & 32) != 0 ? 0.0f : f13, (i10 & 64) != 0 ? 0.0f : f14, (i10 & 128) != 0 ? 0.0f : f15, (i10 & 256) == 0 ? f16 : 0.0f, (i10 & 512) != 0 ? 8.0f : f17, (i10 & 1024) != 0 ? TransformOrigin.Companion.m4539getCenterSzJe1aQ() : j10, (i10 & 2048) != 0 ? RectangleShapeKt.getRectangleShape() : shape, (i10 & 4096) != 0 ? false : z10);
    }

    @Stable
    public static final Modifier toolingGraphicsLayer(Modifier modifier) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? modifier.then(m4297graphicsLayer_6ThJ44$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null)) : modifier;
    }
}
