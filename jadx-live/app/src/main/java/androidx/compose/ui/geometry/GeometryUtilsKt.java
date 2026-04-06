package androidx.compose.ui.geometry;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class GeometryUtilsKt {
    public static final String toStringAsFixed(float f, int i10) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(i10, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f8 = f * fPow;
        int i11 = (int) f8;
        if (f8 - i11 >= 0.5f) {
            i11++;
        }
        float f10 = i11 / fPow;
        return iMax > 0 ? String.valueOf(f10) : String.valueOf((int) f10);
    }
}
