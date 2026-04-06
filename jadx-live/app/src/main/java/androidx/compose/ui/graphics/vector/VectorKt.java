package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import e9.p0;
import java.util.List;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorKt {
    public static final String DefaultGroupName = "";
    public static final String DefaultPathName = "";
    public static final float DefaultPivotX = 0.0f;
    public static final float DefaultPivotY = 0.0f;
    public static final float DefaultRotation = 0.0f;
    public static final float DefaultScaleX = 1.0f;
    public static final float DefaultScaleY = 1.0f;
    public static final float DefaultStrokeLineMiter = 4.0f;
    public static final float DefaultStrokeLineWidth = 0.0f;
    public static final float DefaultTranslationX = 0.0f;
    public static final float DefaultTranslationY = 0.0f;
    public static final float DefaultTrimPathEnd = 1.0f;
    public static final float DefaultTrimPathOffset = 0.0f;
    public static final float DefaultTrimPathStart = 0.0f;
    private static final List<PathNode> EmptyPath = p0.f1915j;
    private static final int DefaultStrokeLineCap = StrokeCap.Companion.m4501getButtKaPHkGw();
    private static final int DefaultStrokeLineJoin = StrokeJoin.Companion.m4512getMiterLxFBmk8();
    private static final int DefaultTintBlendMode = BlendMode.Companion.m4071getSrcIn0nO6VwU();
    private static final long DefaultTintColor = Color.Companion.m4167getTransparent0d7_KjU();
    private static final int DefaultFillType = PathFillType.Companion.m4426getNonZeroRgk1Os();

    public static final List<PathNode> PathData(c cVar) {
        PathBuilder pathBuilder = new PathBuilder();
        cVar.invoke(pathBuilder);
        return pathBuilder.getNodes();
    }

    public static final List<PathNode> addPathNodes(String str) {
        return str == null ? EmptyPath : new PathParser().parsePathString(str).toNodes();
    }

    public static final int getDefaultFillType() {
        return DefaultFillType;
    }

    public static final int getDefaultStrokeLineCap() {
        return DefaultStrokeLineCap;
    }

    public static final int getDefaultStrokeLineJoin() {
        return DefaultStrokeLineJoin;
    }

    public static final int getDefaultTintBlendMode() {
        return DefaultTintBlendMode;
    }

    public static final long getDefaultTintColor() {
        return DefaultTintColor;
    }

    public static final List<PathNode> getEmptyPath() {
        return EmptyPath;
    }

    /* JADX INFO: renamed from: rgbEqual--OWjLjI, reason: not valid java name */
    public static final boolean m4875rgbEqualOWjLjI(long j10, long j11) {
        return Color.m4138getRedimpl(j10) == Color.m4138getRedimpl(j11) && Color.m4137getGreenimpl(j10) == Color.m4137getGreenimpl(j11) && Color.m4135getBlueimpl(j10) == Color.m4135getBlueimpl(j11);
    }

    public static final boolean tintableWithAlphaMask(ColorFilter colorFilter) {
        if (!(colorFilter instanceof BlendModeColorFilter)) {
            return colorFilter == null;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
        int iM4075getBlendMode0nO6VwU = blendModeColorFilter.m4075getBlendMode0nO6VwU();
        BlendMode.Companion companion = BlendMode.Companion;
        return BlendMode.m4042equalsimpl0(iM4075getBlendMode0nO6VwU, companion.m4071getSrcIn0nO6VwU()) || BlendMode.m4042equalsimpl0(blendModeColorFilter.m4075getBlendMode0nO6VwU(), companion.m4073getSrcOver0nO6VwU());
    }

    /* JADX INFO: renamed from: toOpaque-8_81llA, reason: not valid java name */
    public static final long m4876toOpaque8_81llA(long j10) {
        return Color.m4134getAlphaimpl(j10) == 1.0f ? j10 : Color.m4131copywmQWz5c$default(j10, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}
