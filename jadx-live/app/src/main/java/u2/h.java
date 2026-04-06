package u2;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        float[] fArr = (float[]) obj;
        float[] fArr2 = (float[]) obj2;
        return new float[]{y1.a.a(fArr[0], fArr2[0], f), y1.a.a(fArr[1], fArr2[1], f), y1.a.a(fArr[2], fArr2[2], f), y1.a.a(fArr[3], fArr2[3], f), y1.a.a(fArr[4], fArr2[4], f), y1.a.a(fArr[5], fArr2[5], f), y1.a.a(fArr[6], fArr2[6], f), y1.a.a(fArr[7], fArr2[7], f)};
    }
}
