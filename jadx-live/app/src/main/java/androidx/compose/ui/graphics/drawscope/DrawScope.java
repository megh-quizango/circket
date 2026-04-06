package androidx.compose.ui.graphics.drawscope;

import androidx.annotation.FloatRange;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.e;
import java.util.List;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@DrawScopeMarker
public interface DrawScope extends Density {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int DefaultBlendMode = BlendMode.Companion.m4073getSrcOver0nO6VwU();
        private static final int DefaultFilterQuality = FilterQuality.Companion.m4232getLowfv9h1I();

        private Companion() {
        }

        /* JADX INFO: renamed from: getDefaultBlendMode-0nO6VwU, reason: not valid java name */
        public final int m4702getDefaultBlendMode0nO6VwU() {
            return DefaultBlendMode;
        }

        /* JADX INFO: renamed from: getDefaultFilterQuality-f-v9h1I, reason: not valid java name */
        public final int m4703getDefaultFilterQualityfv9h1I() {
            return DefaultFilterQuality;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
        public static void m4709drawImageAZ2fEMs(DrawScope drawScope, ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11) {
            DrawScope.super.mo4602drawImageAZ2fEMs(imageBitmap, j10, j11, j12, j13, f, drawStyle, colorFilter, i10, i11);
        }

        @Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m4724getCenterF1C5BW0(DrawScope drawScope) {
            return DrawScope.super.mo4699getCenterF1C5BW0();
        }

        @Deprecated
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public static long m4725getSizeNHjbRc(DrawScope drawScope) {
            return DrawScope.super.mo4700getSizeNHjbRc();
        }

        @Deprecated
        /* JADX INFO: renamed from: record-JVtK1S4, reason: not valid java name */
        public static void m4726recordJVtK1S4(DrawScope drawScope, GraphicsLayer graphicsLayer, long j10, c cVar) {
            DrawScope.super.mo4701recordJVtK1S4(graphicsLayer, j10, cVar);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m4728roundToPxR2X_6o(DrawScope drawScope, long j10) {
            return DrawScope.super.mo367roundToPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m4729roundToPx0680j_4(DrawScope drawScope, float f) {
            return DrawScope.super.mo368roundToPx0680j_4(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m4730toDpGaN1DYA(DrawScope drawScope, long j10) {
            return DrawScope.super.mo369toDpGaN1DYA(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4731toDpu2uoSUM(DrawScope drawScope, float f) {
            return DrawScope.super.mo370toDpu2uoSUM(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m4733toDpSizekrfVVM(DrawScope drawScope, long j10) {
            return DrawScope.super.mo372toDpSizekrfVVM(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m4734toPxR2X_6o(DrawScope drawScope, long j10) {
            return DrawScope.super.mo373toPxR2X_6o(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m4735toPx0680j_4(DrawScope drawScope, float f) {
            return DrawScope.super.mo374toPx0680j_4(f);
        }

        @Stable
        @Deprecated
        public static Rect toRect(DrawScope drawScope, DpRect dpRect) {
            return DrawScope.super.toRect(dpRect);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m4736toSizeXkaWNTQ(DrawScope drawScope, long j10) {
            return DrawScope.super.mo375toSizeXkaWNTQ(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m4737toSp0xMU5do(DrawScope drawScope, float f) {
            return DrawScope.super.mo376toSp0xMU5do(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4738toSpkPz2Gy4(DrawScope drawScope, float f) {
            return DrawScope.super.mo377toSpkPz2Gy4(f);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4732toDpu2uoSUM(DrawScope drawScope, int i10) {
            return DrawScope.super.mo371toDpu2uoSUM(i10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4739toSpkPz2Gy4(DrawScope drawScope, int i10) {
            return DrawScope.super.mo378toSpkPz2Gy4(i10);
        }
    }

    /* JADX INFO: renamed from: drawArc-illE91I$default, reason: not valid java name */
    static /* synthetic */ void m4678drawArcillE91I$default(DrawScope drawScope, Brush brush, float f, float f8, boolean z10, long j10, long j11, float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        DrawScope drawScope2;
        long jM4697offsetSizePENXr5M;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-illE91I");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 16) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j10;
        if ((i11 & 32) != 0) {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = drawScope2.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0);
        } else {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = j11;
        }
        drawScope2.mo4597drawArcillE91I(brush, f, f8, z10, jM3904getZeroF1C5BW0, jM4697offsetSizePENXr5M, (i11 & 64) != 0 ? 1.0f : f10, (i11 & 128) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 256) != 0 ? null : colorFilter, (i11 & 512) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawArc-yD3GUKo$default, reason: not valid java name */
    static /* synthetic */ void m4679drawArcyD3GUKo$default(DrawScope drawScope, long j10, float f, float f8, boolean z10, long j11, long j12, float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        DrawScope drawScope2;
        long jM4697offsetSizePENXr5M;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 16) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j11;
        if ((i11 & 32) != 0) {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = drawScope2.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0);
        } else {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = j12;
        }
        drawScope2.mo4598drawArcyD3GUKo(j10, f, f8, z10, jM3904getZeroF1C5BW0, jM4697offsetSizePENXr5M, (i11 & 64) != 0 ? 1.0f : f10, (i11 & 128) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 256) != 0 ? null : colorFilter, (i11 & 512) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawCircle-V9BoPsw$default, reason: not valid java name */
    static /* synthetic */ void m4680drawCircleV9BoPsw$default(DrawScope drawScope, Brush brush, float f, long j10, float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        drawScope.mo4599drawCircleV9BoPsw(brush, (i11 & 2) != 0 ? Size.m3956getMinDimensionimpl(drawScope.mo4700getSizeNHjbRc()) / 2.0f : f, (i11 & 4) != 0 ? drawScope.mo4699getCenterF1C5BW0() : j10, (i11 & 8) != 0 ? 1.0f : f8, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawCircle-VaOC9Bg$default, reason: not valid java name */
    static /* synthetic */ void m4681drawCircleVaOC9Bg$default(DrawScope drawScope, long j10, float f, long j11, float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i11 & 2) != 0) {
            f = Size.m3956getMinDimensionimpl(drawScope.mo4700getSizeNHjbRc()) / 2.0f;
        }
        drawScope.mo4600drawCircleVaOC9Bg(j10, f, (i11 & 4) != 0 ? drawScope.mo4699getCenterF1C5BW0() : j11, (i11 & 8) != 0 ? 1.0f : f8, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawImage-9jGpkUE$default, reason: not valid java name */
    static /* synthetic */ void m4682drawImage9jGpkUE$default(DrawScope drawScope, ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-9jGpkUE");
        }
        long jM6978getZeronOccac = (i11 & 2) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j10;
        long jM7005constructorimpl = (i11 & 4) != 0 ? IntSize.m7005constructorimpl((((long) imageBitmap.getHeight()) & 4294967295L) | (((long) imageBitmap.getWidth()) << 32)) : j11;
        drawScope.mo4601drawImage9jGpkUE(imageBitmap, jM6978getZeronOccac, jM7005constructorimpl, (i11 & 8) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j12, (i11 & 16) != 0 ? jM7005constructorimpl : j13, (i11 & 32) != 0 ? 1.0f : f, (i11 & 64) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 128) != 0 ? null : colorFilter, (i11 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawImage-AZ2fEMs$default, reason: not valid java name */
    static /* synthetic */ void m4683drawImageAZ2fEMs$default(DrawScope drawScope, ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jM6978getZeronOccac = (i12 & 2) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j10;
        long jM7005constructorimpl = (i12 & 4) != 0 ? IntSize.m7005constructorimpl((((long) imageBitmap.getHeight()) & 4294967295L) | (((long) imageBitmap.getWidth()) << 32)) : j11;
        drawScope.mo4602drawImageAZ2fEMs(imageBitmap, jM6978getZeronOccac, jM7005constructorimpl, (i12 & 8) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j12, (i12 & 16) != 0 ? jM7005constructorimpl : j13, (i12 & 32) != 0 ? 1.0f : f, (i12 & 64) != 0 ? Fill.INSTANCE : drawStyle, (i12 & 128) != 0 ? null : colorFilter, (i12 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10, (i12 & 512) != 0 ? Companion.m4703getDefaultFilterQualityfv9h1I() : i11);
    }

    /* JADX INFO: renamed from: drawImage-gbVJVH8$default, reason: not valid java name */
    static /* synthetic */ void m4684drawImagegbVJVH8$default(DrawScope drawScope, ImageBitmap imageBitmap, long j10, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        drawScope.mo4603drawImagegbVJVH8(imageBitmap, (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j10, (i11 & 4) != 0 ? 1.0f : f, (i11 & 8) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 16) != 0 ? null : colorFilter, (i11 & 32) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawLine-1RTmtNc$default, reason: not valid java name */
    static /* synthetic */ void m4685drawLine1RTmtNc$default(DrawScope drawScope, Brush brush, long j10, long j11, float f, int i10, PathEffect pathEffect, float f8, ColorFilter colorFilter, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        drawScope.mo4604drawLine1RTmtNc(brush, j10, j11, (i12 & 8) != 0 ? 0.0f : f, (i12 & 16) != 0 ? Stroke.Companion.m4771getDefaultCapKaPHkGw() : i10, (i12 & 32) != 0 ? null : pathEffect, (i12 & 64) != 0 ? 1.0f : f8, (i12 & 128) != 0 ? null : colorFilter, (i12 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i11);
    }

    /* JADX INFO: renamed from: drawLine-NGM6Ib0$default, reason: not valid java name */
    static /* synthetic */ void m4686drawLineNGM6Ib0$default(DrawScope drawScope, long j10, long j11, long j12, float f, int i10, PathEffect pathEffect, float f8, ColorFilter colorFilter, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        drawScope.mo4605drawLineNGM6Ib0(j10, j11, j12, (i12 & 8) != 0 ? 0.0f : f, (i12 & 16) != 0 ? Stroke.Companion.m4771getDefaultCapKaPHkGw() : i10, (i12 & 32) != 0 ? null : pathEffect, (i12 & 64) != 0 ? 1.0f : f8, (i12 & 128) != 0 ? null : colorFilter, (i12 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i11);
    }

    /* JADX INFO: renamed from: drawOval-AsUm42w$default, reason: not valid java name */
    static /* synthetic */ void m4687drawOvalAsUm42w$default(DrawScope drawScope, Brush brush, long j10, long j11, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-AsUm42w");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j10;
        drawScope.mo4606drawOvalAsUm42w(brush, jM3904getZeroF1C5BW0, (i11 & 4) != 0 ? drawScope.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0) : j11, (i11 & 8) != 0 ? 1.0f : f, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawOval-n-J9OG0$default, reason: not valid java name */
    static /* synthetic */ void m4688drawOvalnJ9OG0$default(DrawScope drawScope, long j10, long j11, long j12, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-n-J9OG0");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j11;
        drawScope.mo4607drawOvalnJ9OG0(j10, jM3904getZeroF1C5BW0, (i11 & 4) != 0 ? drawScope.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0) : j12, (i11 & 8) != 0 ? 1.0f : f, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawPath-GBMwjPU$default, reason: not valid java name */
    static /* synthetic */ void m4689drawPathGBMwjPU$default(DrawScope drawScope, Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i11 & 4) != 0) {
            f = 1.0f;
        }
        float f8 = f;
        if ((i11 & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        DrawStyle drawStyle2 = drawStyle;
        if ((i11 & 16) != 0) {
            colorFilter = null;
        }
        ColorFilter colorFilter2 = colorFilter;
        if ((i11 & 32) != 0) {
            i10 = Companion.m4702getDefaultBlendMode0nO6VwU();
        }
        drawScope.mo4608drawPathGBMwjPU(path, brush, f8, drawStyle2, colorFilter2, i10);
    }

    /* JADX INFO: renamed from: drawPath-LG529CI$default, reason: not valid java name */
    static /* synthetic */ void m4690drawPathLG529CI$default(DrawScope drawScope, Path path, long j10, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i11 & 4) != 0) {
            f = 1.0f;
        }
        float f8 = f;
        if ((i11 & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        DrawStyle drawStyle2 = drawStyle;
        if ((i11 & 16) != 0) {
            colorFilter = null;
        }
        drawScope.mo4609drawPathLG529CI(path, j10, f8, drawStyle2, colorFilter, (i11 & 32) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawPoints-F8ZwMP8$default, reason: not valid java name */
    static /* synthetic */ void m4691drawPointsF8ZwMP8$default(DrawScope drawScope, List list, int i10, long j10, float f, int i11, PathEffect pathEffect, float f8, ColorFilter colorFilter, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
        }
        drawScope.mo4610drawPointsF8ZwMP8(list, i10, j10, (i13 & 8) != 0 ? 0.0f : f, (i13 & 16) != 0 ? StrokeCap.Companion.m4501getButtKaPHkGw() : i11, (i13 & 32) != 0 ? null : pathEffect, (i13 & 64) != 0 ? 1.0f : f8, (i13 & 128) != 0 ? null : colorFilter, (i13 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i12);
    }

    /* JADX INFO: renamed from: drawPoints-Gsft0Ws$default, reason: not valid java name */
    static /* synthetic */ void m4692drawPointsGsft0Ws$default(DrawScope drawScope, List list, int i10, Brush brush, float f, int i11, PathEffect pathEffect, float f8, ColorFilter colorFilter, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-Gsft0Ws");
        }
        drawScope.mo4611drawPointsGsft0Ws(list, i10, brush, (i13 & 8) != 0 ? 0.0f : f, (i13 & 16) != 0 ? StrokeCap.Companion.m4501getButtKaPHkGw() : i11, (i13 & 32) != 0 ? null : pathEffect, (i13 & 64) != 0 ? 1.0f : f8, (i13 & 128) != 0 ? null : colorFilter, (i13 & 256) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i12);
    }

    /* JADX INFO: renamed from: drawRect-AsUm42w$default, reason: not valid java name */
    static /* synthetic */ void m4693drawRectAsUm42w$default(DrawScope drawScope, Brush brush, long j10, long j11, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j10;
        drawScope.mo4612drawRectAsUm42w(brush, jM3904getZeroF1C5BW0, (i11 & 4) != 0 ? drawScope.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0) : j11, (i11 & 8) != 0 ? 1.0f : f, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawRect-n-J9OG0$default, reason: not valid java name */
    static /* synthetic */ void m4694drawRectnJ9OG0$default(DrawScope drawScope, long j10, long j11, long j12, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j11;
        drawScope.mo4613drawRectnJ9OG0(j10, jM3904getZeroF1C5BW0, (i11 & 4) != 0 ? drawScope.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0) : j12, (i11 & 8) != 0 ? 1.0f : f, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? null : colorFilter, (i11 & 64) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ$default, reason: not valid java name */
    static /* synthetic */ void m4695drawRoundRectZuiqVtQ$default(DrawScope drawScope, Brush brush, long j10, long j11, long j12, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j10;
        drawScope.mo4614drawRoundRectZuiqVtQ(brush, jM3904getZeroF1C5BW0, (i11 & 4) != 0 ? drawScope.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0) : j11, (i11 & 8) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j12, (i11 & 16) != 0 ? 1.0f : f, (i11 & 32) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 64) != 0 ? null : colorFilter, (i11 & 128) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA$default, reason: not valid java name */
    static /* synthetic */ void m4696drawRoundRectuAw5IA$default(DrawScope drawScope, long j10, long j11, long j12, long j13, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i10, int i11, Object obj) {
        DrawScope drawScope2;
        long jM4697offsetSizePENXr5M;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long jM3904getZeroF1C5BW0 = (i11 & 2) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j11;
        if ((i11 & 4) != 0) {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = drawScope2.m4697offsetSizePENXr5M(drawScope.mo4700getSizeNHjbRc(), jM3904getZeroF1C5BW0);
        } else {
            drawScope2 = drawScope;
            jM4697offsetSizePENXr5M = j12;
        }
        drawScope2.mo4615drawRoundRectuAw5IA(j10, jM3904getZeroF1C5BW0, jM4697offsetSizePENXr5M, (i11 & 8) != 0 ? CornerRadius.Companion.m3860getZerokKHJgLs() : j13, (i11 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i11 & 32) != 0 ? 1.0f : f, (i11 & 64) != 0 ? null : colorFilter, (i11 & 128) != 0 ? Companion.m4702getDefaultBlendMode0nO6VwU() : i10);
    }

    /* JADX INFO: renamed from: offsetSize-PENXr5M, reason: not valid java name */
    private default long m4697offsetSizePENXr5M(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return Size.m3948constructorimpl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    /* JADX INFO: renamed from: record-JVtK1S4$default, reason: not valid java name */
    static /* synthetic */ void m4698recordJVtK1S4$default(DrawScope drawScope, GraphicsLayer graphicsLayer, long j10, c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if ((i10 & 1) != 0) {
            j10 = IntSizeKt.m7021toIntSizeuvyYCjk(drawScope.mo4700getSizeNHjbRc());
        }
        drawScope.mo4701recordJVtK1S4(graphicsLayer, j10, cVar);
    }

    /* JADX INFO: renamed from: drawArc-illE91I */
    void mo4597drawArcillE91I(Brush brush, float f, float f8, boolean z10, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    void mo4598drawArcyD3GUKo(long j10, float f, float f8, boolean z10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    void mo4599drawCircleV9BoPsw(Brush brush, float f, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    void mo4600drawCircleVaOC9Bg(long j10, float f, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    @e
    /* JADX INFO: renamed from: drawImage-9jGpkUE */
    /* synthetic */ void mo4601drawImage9jGpkUE(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    default void mo4602drawImageAZ2fEMs(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11) {
        m4683drawImageAZ2fEMs$default(this, imageBitmap, j10, j11, j12, j13, f, drawStyle, colorFilter, i10, 0, 512, null);
    }

    /* JADX INFO: renamed from: drawImage-gbVJVH8 */
    void mo4603drawImagegbVJVH8(ImageBitmap imageBitmap, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawLine-1RTmtNc */
    void mo4604drawLine1RTmtNc(Brush brush, long j10, long j11, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11);

    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    void mo4605drawLineNGM6Ib0(long j10, long j11, long j12, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11);

    /* JADX INFO: renamed from: drawOval-AsUm42w */
    void mo4606drawOvalAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawOval-n-J9OG0 */
    void mo4607drawOvalnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    void mo4608drawPathGBMwjPU(Path path, Brush brush, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawPath-LG529CI */
    void mo4609drawPathLG529CI(Path path, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawPoints-F8ZwMP8 */
    void mo4610drawPointsF8ZwMP8(List<Offset> list, int i10, long j10, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12);

    /* JADX INFO: renamed from: drawPoints-Gsft0Ws */
    void mo4611drawPointsGsft0Ws(List<Offset> list, int i10, Brush brush, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12);

    /* JADX INFO: renamed from: drawRect-AsUm42w */
    void mo4612drawRectAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    void mo4613drawRectnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    void mo4614drawRoundRectZuiqVtQ(Brush brush, long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    void mo4615drawRoundRectuAw5IA(long j10, long j11, long j12, long j13, DrawStyle drawStyle, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, ColorFilter colorFilter, int i10);

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    default long mo4699getCenterF1C5BW0() {
        return SizeKt.m3967getCenteruvyYCjk(getDrawContext().mo4621getSizeNHjbRc());
    }

    DrawContext getDrawContext();

    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo4700getSizeNHjbRc() {
        return getDrawContext().mo4621getSizeNHjbRc();
    }

    /* JADX INFO: renamed from: record-JVtK1S4, reason: not valid java name */
    default void mo4701recordJVtK1S4(GraphicsLayer graphicsLayer, long j10, c cVar) {
        graphicsLayer.m4794recordmLhObY(this, getLayoutDirection(), j10, new DrawScope$record$1(this, cVar));
    }
}
