package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ShaderKt {
    /* JADX INFO: renamed from: CompositeShader-7EN7VTw, reason: not valid java name */
    public static final Shader m4458CompositeShader7EN7VTw(Shader shader, Shader shader2, int i10) {
        return AndroidShader_androidKt.m4030ActualCompositeShader7EN7VTw(shader, shader2, i10);
    }

    /* JADX INFO: renamed from: ImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m4459ImageShaderF49vj9s(ImageBitmap imageBitmap, int i10, int i11) {
        return AndroidShader_androidKt.m4031ActualImageShaderF49vj9s(imageBitmap, i10, i11);
    }

    /* JADX INFO: renamed from: ImageShader-F49vj9s$default, reason: not valid java name */
    public static /* synthetic */ Shader m4460ImageShaderF49vj9s$default(ImageBitmap imageBitmap, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = TileMode.Companion.m4521getClamp3opZhB0();
        }
        if ((i12 & 4) != 0) {
            i11 = TileMode.Companion.m4521getClamp3opZhB0();
        }
        return m4459ImageShaderF49vj9s(imageBitmap, i10, i11);
    }

    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m4461LinearGradientShaderVjE6UOU(long j10, long j11, List<Color> list, List<Float> list2, int i10) {
        return AndroidShader_androidKt.m4032ActualLinearGradientShaderVjE6UOU(j10, j11, list, list2, i10);
    }

    /* JADX INFO: renamed from: LinearGradientShader-VjE6UOU$default, reason: not valid java name */
    public static /* synthetic */ Shader m4462LinearGradientShaderVjE6UOU$default(long j10, long j11, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            i10 = TileMode.Companion.m4521getClamp3opZhB0();
        }
        return m4461LinearGradientShaderVjE6UOU(j10, j11, list, list3, i10);
    }

    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m4463RadialGradientShader8uybcMk(long j10, float f, List<Color> list, List<Float> list2, int i10) {
        return AndroidShader_androidKt.m4033ActualRadialGradientShader8uybcMk(j10, f, list, list2, i10);
    }

    /* JADX INFO: renamed from: RadialGradientShader-8uybcMk$default, reason: not valid java name */
    public static /* synthetic */ Shader m4464RadialGradientShader8uybcMk$default(long j10, float f, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            i10 = TileMode.Companion.m4521getClamp3opZhB0();
        }
        return m4463RadialGradientShader8uybcMk(j10, f, list, list3, i10);
    }

    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m4465SweepGradientShader9KIMszo(long j10, List<Color> list, List<Float> list2) {
        return AndroidShader_androidKt.m4034ActualSweepGradientShader9KIMszo(j10, list, list2);
    }

    /* JADX INFO: renamed from: SweepGradientShader-9KIMszo$default, reason: not valid java name */
    public static /* synthetic */ Shader m4466SweepGradientShader9KIMszo$default(long j10, List list, List list2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        return m4465SweepGradientShader9KIMszo(j10, list, list2);
    }
}
