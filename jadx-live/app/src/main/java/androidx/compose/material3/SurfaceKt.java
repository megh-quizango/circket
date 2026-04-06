package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.Dp;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceKt {
    private static final ProvidableCompositionLocal<Dp> LocalAbsoluteTonalElevation = CompositionLocalKt.compositionLocalOf$default(null, SurfaceKt$LocalAbsoluteTonalElevation$1.INSTANCE, 1, null);

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Surface-T9BRK9s, reason: not valid java name */
    public static final void m2307SurfaceT9BRK9s(Modifier modifier, Shape shape, long j10, long j11, float f, float f8, BorderStroke borderStroke, e eVar, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            modifier = Modifier.Companion;
        }
        if ((i11 & 2) != 0) {
            shape = RectangleShapeKt.getRectangleShape();
        }
        if ((i11 & 4) != 0) {
            j10 = MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1654getSurface0d7_KjU();
        }
        if ((i11 & 8) != 0) {
            j11 = ColorSchemeKt.m1668contentColorForek8zF_U(j10, composer, (i10 >> 6) & 14);
        }
        if ((i11 & 16) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i11 & 32) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i11 & 64) != 0) {
            borderStroke = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-513881741, i10, -1, "androidx.compose.material3.Surface (Surface.kt:102)");
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM6839constructorimpl = Dp.m6839constructorimpl(((Dp) composer.consume(providableCompositionLocal)).m6853unboximpl() + f);
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(j11)), providableCompositionLocal.provides(Dp.m6837boximpl(fM6839constructorimpl))}, ComposableLambdaKt.rememberComposableLambda(-70914509, true, new SurfaceKt$Surface$1(modifier, shape, j10, fM6839constructorimpl, borderStroke, f8, eVar), composer, 54), composer, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Surface-d85dljk, reason: not valid java name */
    public static final void m2308Surfaced85dljk(boolean z10, s9.a aVar, Modifier modifier, boolean z11, Shape shape, long j10, long j11, float f, float f8, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, e eVar, Composer composer, int i10, int i11, int i12) {
        Modifier modifier2 = (i12 & 4) != 0 ? Modifier.Companion : modifier;
        boolean z12 = (i12 & 8) != 0 ? true : z11;
        Shape rectangleShape = (i12 & 16) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1654getSurface0d7_KjU = (i12 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1654getSurface0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i12 & 64) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM1654getSurface0d7_KjU, composer, (i10 >> 15) & 14) : j11;
        float fM6839constructorimpl = (i12 & 128) != 0 ? Dp.m6839constructorimpl(0) : f;
        float fM6839constructorimpl2 = (i12 & 256) != 0 ? Dp.m6839constructorimpl(0) : f8;
        BorderStroke borderStroke2 = (i12 & 512) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i12 & 1024) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(540296512, i10, i11, "androidx.compose.material3.Surface (Surface.kt:306)");
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM6839constructorimpl3 = Dp.m6839constructorimpl(((Dp) composer.consume(providableCompositionLocal)).m6853unboximpl() + fM6839constructorimpl);
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(jM1668contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m6837boximpl(fM6839constructorimpl3))}, ComposableLambdaKt.rememberComposableLambda(-1164547968, true, new SurfaceKt$Surface$3(modifier2, rectangleShape, jM1654getSurface0d7_KjU, fM6839constructorimpl3, borderStroke2, z10, mutableInteractionSource2, z12, aVar, fM6839constructorimpl2, eVar), composer, 54), composer, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Surface-o_FOJdg, reason: not valid java name */
    public static final void m2310Surfaceo_FOJdg(s9.a aVar, Modifier modifier, boolean z10, Shape shape, long j10, long j11, float f, float f8, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, e eVar, Composer composer, int i10, int i11, int i12) {
        Modifier modifier2 = (i12 & 2) != 0 ? Modifier.Companion : modifier;
        boolean z11 = (i12 & 4) != 0 ? true : z10;
        Shape rectangleShape = (i12 & 8) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1654getSurface0d7_KjU = (i12 & 16) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1654getSurface0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i12 & 32) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM1654getSurface0d7_KjU, composer, (i10 >> 12) & 14) : j11;
        float fM6839constructorimpl = (i12 & 64) != 0 ? Dp.m6839constructorimpl(0) : f;
        float fM6839constructorimpl2 = (i12 & 128) != 0 ? Dp.m6839constructorimpl(0) : f8;
        BorderStroke borderStroke2 = (i12 & 256) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i12 & 512) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-789752804, i10, i11, "androidx.compose.material3.Surface (Surface.kt:203)");
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM6839constructorimpl3 = Dp.m6839constructorimpl(((Dp) composer.consume(providableCompositionLocal)).m6853unboximpl() + fM6839constructorimpl);
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(jM1668contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m6837boximpl(fM6839constructorimpl3))}, ComposableLambdaKt.rememberComposableLambda(1279702876, true, new SurfaceKt$Surface$2(modifier2, rectangleShape, jM1654getSurface0d7_KjU, fM6839constructorimpl3, borderStroke2, mutableInteractionSource2, z11, aVar, fM6839constructorimpl2, eVar), composer, 54), composer, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final ProvidableCompositionLocal<Dp> getLocalAbsoluteTonalElevation() {
        return LocalAbsoluteTonalElevation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Stable
    /* JADX INFO: renamed from: surface-XO-JAsU, reason: not valid java name */
    public static final Modifier m2313surfaceXOJAsU(Modifier modifier, Shape shape, long j10, BorderStroke borderStroke, float f) {
        Shape shape2;
        Modifier modifierM4294graphicsLayerAp8cVGQ;
        if (f > 0.0f) {
            shape2 = shape;
            modifierM4294graphicsLayerAp8cVGQ = GraphicsLayerModifierKt.m4294graphicsLayerAp8cVGQ(Modifier.Companion, (131067 & 1) != 0 ? 1.0f : 0.0f, (131067 & 2) != 0 ? 1.0f : 0.0f, (131067 & 4) == 0 ? 0.0f : 1.0f, (131067 & 8) != 0 ? 0.0f : 0.0f, (131067 & 16) != 0 ? 0.0f : 0.0f, (131067 & 32) != 0 ? 0.0f : f, (131067 & 64) != 0 ? 0.0f : 0.0f, (131067 & 128) != 0 ? 0.0f : 0.0f, (131067 & 256) == 0 ? 0.0f : 0.0f, (131067 & 512) != 0 ? 8.0f : 0.0f, (131067 & 1024) != 0 ? TransformOrigin.Companion.m4539getCenterSzJe1aQ() : 0L, (131067 & 2048) != 0 ? RectangleShapeKt.getRectangleShape() : shape2, (131067 & 4096) != 0 ? false : false, (131067 & 8192) != 0 ? null : null, (131067 & 16384) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : 0L, (32768 & 131067) != 0 ? GraphicsLayerScopeKt.getDefaultShadowColor() : 0L, (131067 & 65536) != 0 ? CompositingStrategy.Companion.m4221getAutoNrFUSI() : 0);
        } else {
            shape2 = shape;
            modifierM4294graphicsLayerAp8cVGQ = Modifier.Companion;
        }
        return ClipKt.clip(BackgroundKt.m231backgroundbw27NRU(modifier.then(modifierM4294graphicsLayerAp8cVGQ).then(borderStroke != null ? BorderKt.border(Modifier.Companion, borderStroke, shape2) : Modifier.Companion), j10, shape2), shape2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Composable
    /* JADX INFO: renamed from: surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m2314surfaceColorAtElevationCLU3JFs(long j10, float f, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2079918090, i10, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)");
        }
        long jM1666applyTonalElevationRFCenO8 = ColorSchemeKt.m1666applyTonalElevationRFCenO8(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j10, f, composer, (i10 << 3) & 1008);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1666applyTonalElevationRFCenO8;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: Surface-d85dljk, reason: not valid java name */
    public static final void m2309Surfaced85dljk(boolean z10, s9.c cVar, Modifier modifier, boolean z11, Shape shape, long j10, long j11, float f, float f8, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, e eVar, Composer composer, int i10, int i11, int i12) {
        Modifier modifier2 = (i12 & 4) != 0 ? Modifier.Companion : modifier;
        boolean z12 = (i12 & 8) != 0 ? true : z11;
        Shape rectangleShape = (i12 & 16) != 0 ? RectangleShapeKt.getRectangleShape() : shape;
        long jM1654getSurface0d7_KjU = (i12 & 32) != 0 ? MaterialTheme.INSTANCE.getColorScheme(composer, 6).m1654getSurface0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i12 & 64) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM1654getSurface0d7_KjU, composer, (i10 >> 15) & 14) : j11;
        float fM6839constructorimpl = (i12 & 128) != 0 ? Dp.m6839constructorimpl(0) : f;
        float fM6839constructorimpl2 = (i12 & 256) != 0 ? Dp.m6839constructorimpl(0) : f8;
        BorderStroke borderStroke2 = (i12 & 512) != 0 ? null : borderStroke;
        MutableInteractionSource mutableInteractionSource2 = (i12 & 1024) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1877401889, i10, i11, "androidx.compose.material3.Surface (Surface.kt:410)");
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = LocalAbsoluteTonalElevation;
        float fM6839constructorimpl3 = Dp.m6839constructorimpl(((Dp) composer.consume(providableCompositionLocal)).m6853unboximpl() + fM6839constructorimpl);
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m4122boximpl(jM1668contentColorForek8zF_U)), providableCompositionLocal.provides(Dp.m6837boximpl(fM6839constructorimpl3))}, ComposableLambdaKt.rememberComposableLambda(712720927, true, new SurfaceKt$Surface$4(modifier2, rectangleShape, jM1654getSurface0d7_KjU, fM6839constructorimpl3, borderStroke2, z10, mutableInteractionSource2, z12, cVar, fM6839constructorimpl2, eVar), composer, 54), composer, ProvidedValue.$stable | 48);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
