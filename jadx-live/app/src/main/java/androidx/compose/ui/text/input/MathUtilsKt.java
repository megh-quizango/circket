package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MathUtilsKt {
    public static final int addExactOrElse(int i10, int i11, s9.a aVar) {
        int i12 = i10 + i11;
        return ((i10 ^ i12) & (i11 ^ i12)) < 0 ? ((Number) aVar.invoke()).intValue() : i12;
    }

    public static final int subtractExactOrElse(int i10, int i11, s9.a aVar) {
        int i12 = i10 - i11;
        return ((i10 ^ i12) & (i11 ^ i10)) < 0 ? ((Number) aVar.invoke()).intValue() : i12;
    }
}
