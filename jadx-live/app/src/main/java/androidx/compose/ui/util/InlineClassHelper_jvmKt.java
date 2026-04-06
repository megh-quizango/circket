package androidx.compose.ui.util;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class InlineClassHelper_jvmKt {
    public static final double doubleFromBits(long j10) {
        return Double.longBitsToDouble(j10);
    }

    public static final int fastRoundToInt(float f) {
        return Math.round(f);
    }

    public static final float floatFromBits(int i10) {
        return Float.intBitsToFloat(i10);
    }

    public static final int fastRoundToInt(double d) {
        return (int) Math.round(d);
    }
}
