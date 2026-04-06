package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BitwiseOperatorsKt {
    public static final int rol(int i10, int i11) {
        return Integer.rotateLeft(i10, i11);
    }

    public static final int ror(int i10, int i11) {
        return Integer.rotateRight(i10, i11);
    }

    public static final long rol(long j10, int i10) {
        return Long.rotateLeft(j10, i10);
    }

    public static final long ror(long j10, int i10) {
        return Long.rotateRight(j10, i10);
    }
}
