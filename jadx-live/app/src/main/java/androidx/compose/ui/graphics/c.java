package androidx.compose.ui.graphics;

import android.graphics.ComposeShader;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ android.graphics.BlendModeColorFilter e(int i10, android.graphics.BlendMode blendMode) {
        return new android.graphics.BlendModeColorFilter(i10, blendMode);
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendModeColorFilter f(android.graphics.ColorFilter colorFilter) {
        return (android.graphics.BlendModeColorFilter) colorFilter;
    }

    public static /* synthetic */ ComposeShader g(Shader shader, Shader shader2, android.graphics.BlendMode blendMode) {
        return new ComposeShader(shader, shader2, blendMode);
    }

    public static /* synthetic */ void h() {
    }
}
