package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ShaderKt {
    public static final void transform(Shader shader, c cVar) {
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        cVar.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}
