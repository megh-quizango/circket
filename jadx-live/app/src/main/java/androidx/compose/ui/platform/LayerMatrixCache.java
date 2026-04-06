package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.MatrixKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LayerMatrixCache<T> {
    public static final int $stable = 8;
    private Matrix androidMatrixCache;
    private final s9.e getMatrix;
    private boolean isDirty;
    private boolean isInverseDirty;
    private float[] matrixCache = androidx.compose.ui.graphics.Matrix.m4373constructorimpl$default(null, 1, null);
    private float[] inverseMatrixCache = androidx.compose.ui.graphics.Matrix.m4373constructorimpl$default(null, 1, null);
    private boolean isInverseValid = true;
    private boolean isIdentity = true;

    public LayerMatrixCache(s9.e eVar) {
        this.getMatrix = eVar;
    }

    /* JADX INFO: renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public final float[] m6014calculateInverseMatrixbWbORWo(T t2) {
        float[] fArr = this.inverseMatrixCache;
        if (this.isInverseDirty) {
            this.isInverseValid = InvertMatrixKt.m6012invertToJiSxe2E(m6015calculateMatrixGrdbGEg(t2), fArr);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArr;
        }
        return null;
    }

    /* JADX INFO: renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public final float[] m6015calculateMatrixGrdbGEg(T t2) {
        float[] fArr = this.matrixCache;
        if (!this.isDirty) {
            return fArr;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(t2, matrix);
        AndroidMatrixConversions_androidKt.m4001setFromtUYjHk(fArr, matrix);
        this.isDirty = false;
        this.isIdentity = MatrixKt.m4398isIdentity58bKbWc(fArr);
        return fArr;
    }

    public final void invalidate() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }

    public final void map(T t2, MutableRect mutableRect) {
        float[] fArrM6015calculateMatrixGrdbGEg = m6015calculateMatrixGrdbGEg(t2);
        if (this.isIdentity) {
            return;
        }
        androidx.compose.ui.graphics.Matrix.m4381mapimpl(fArrM6015calculateMatrixGrdbGEg, mutableRect);
    }

    /* JADX INFO: renamed from: map-R5De75A, reason: not valid java name */
    public final long m6016mapR5De75A(T t2, long j10) {
        return !this.isIdentity ? androidx.compose.ui.graphics.Matrix.m4379mapMKHz9U(m6015calculateMatrixGrdbGEg(t2), j10) : j10;
    }

    public final void mapInverse(T t2, MutableRect mutableRect) {
        float[] fArrM6014calculateInverseMatrixbWbORWo = m6014calculateInverseMatrixbWbORWo(t2);
        if (fArrM6014calculateInverseMatrixbWbORWo == null) {
            mutableRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            if (this.isIdentity) {
                return;
            }
            androidx.compose.ui.graphics.Matrix.m4381mapimpl(fArrM6014calculateInverseMatrixbWbORWo, mutableRect);
        }
    }

    /* JADX INFO: renamed from: mapInverse-R5De75A, reason: not valid java name */
    public final long m6017mapInverseR5De75A(T t2, long j10) {
        float[] fArrM6014calculateInverseMatrixbWbORWo = m6014calculateInverseMatrixbWbORWo(t2);
        return fArrM6014calculateInverseMatrixbWbORWo == null ? Offset.Companion.m3902getInfiniteF1C5BW0() : !this.isIdentity ? androidx.compose.ui.graphics.Matrix.m4379mapMKHz9U(fArrM6014calculateInverseMatrixbWbORWo, j10) : j10;
    }

    public final void reset() {
        this.isDirty = false;
        this.isInverseDirty = false;
        this.isIdentity = true;
        this.isInverseValid = true;
        androidx.compose.ui.graphics.Matrix.m4382resetimpl(this.matrixCache);
        androidx.compose.ui.graphics.Matrix.m4382resetimpl(this.inverseMatrixCache);
    }
}
