package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.graphics.Brush;
import d9.o;
import e9.d0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BrushKt {
    public static final ShaderBrush ShaderBrush(final Shader shader) {
        return new ShaderBrush() { // from class: androidx.compose.ui.graphics.BrushKt.ShaderBrush.1
            @Override // androidx.compose.ui.graphics.ShaderBrush
            /* JADX INFO: renamed from: createShader-uvyYCjk, reason: not valid java name */
            public Shader mo4101createShaderuvyYCjk(long j10) {
                return shader;
            }
        };
    }

    public static final ShaderBrush toShaderBrush(Brush brush) {
        if (brush instanceof ShaderBrush) {
            return (ShaderBrush) brush;
        }
        if (!(brush instanceof SolidColor)) {
            throw new o();
        }
        SolidColor solidColor = (SolidColor) brush;
        Brush brushM4088verticalGradient8A3gB4$default = Brush.Companion.m4088verticalGradient8A3gB4$default(Brush.Companion, d0.i(Color.m4122boximpl(solidColor.m4483getValue0d7_KjU()), Color.m4122boximpl(solidColor.m4483getValue0d7_KjU())), 0.0f, 0.0f, 0, 14, (Object) null);
        s.e(brushM4088verticalGradient8A3gB4$default, "null cannot be cast to non-null type androidx.compose.ui.graphics.ShaderBrush");
        return (ShaderBrush) brushM4088verticalGradient8A3gB4$default;
    }
}
