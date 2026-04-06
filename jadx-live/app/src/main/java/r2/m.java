package r2;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends y1.g {
    public final /* synthetic */ q d;

    public m(q qVar) {
        this.d = qVar;
    }

    @Override // y1.g, android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a */
    public final Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
        this.d.p = f;
        return super.evaluate(f, matrix, matrix2);
    }
}
