package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorMatrixKt {
    /* JADX INFO: renamed from: dot-Me4OoYI, reason: not valid java name */
    private static final float m4212dotMe4OoYI(float[] fArr, int i10, float[] fArr2, int i11) {
        int i12 = i10 * 5;
        return (fArr[i12 + 3] * fArr2[15 + i11]) + (fArr[i12 + 2] * fArr2[10 + i11]) + (fArr[i12 + 1] * fArr2[5 + i11]) + (fArr[i12] * fArr2[i11]);
    }
}
