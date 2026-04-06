package androidx.core.graphics;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MatrixKt {
    public static final Matrix rotationMatrix(float f, float f8, float f10) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f, f8, f10);
        return matrix;
    }

    public static /* synthetic */ Matrix rotationMatrix$default(float f, float f8, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        return rotationMatrix(f, f8, f10);
    }

    public static final Matrix scaleMatrix(float f, float f8) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f8);
        return matrix;
    }

    public static /* synthetic */ Matrix scaleMatrix$default(float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 1.0f;
        }
        return scaleMatrix(f, f8);
    }

    public static final Matrix times(Matrix matrix, Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.preConcat(matrix2);
        return matrix3;
    }

    public static final Matrix translationMatrix(float f, float f8) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(f, f8);
        return matrix;
    }

    public static /* synthetic */ Matrix translationMatrix$default(float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        return translationMatrix(f, f8);
    }

    public static final float[] values(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return fArr;
    }
}
