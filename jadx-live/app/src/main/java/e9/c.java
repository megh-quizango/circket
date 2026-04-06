package e9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public c(kotlin.jvm.internal.k kVar) {
    }

    public static void a(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder sbO = a5.a.o(i10, i11, "startIndex: ", ", endIndex: ", ", size: ");
            sbO.append(i12);
            throw new IndexOutOfBoundsException(sbO.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("startIndex: ", i10, " > endIndex: ", i11));
        }
    }

    public static void b(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.b.r("index: ", i10, ", size: ", i11));
        }
    }

    public static void c(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(androidx.compose.foundation.b.r("index: ", i10, ", size: ", i11));
        }
    }

    public static void d(int i10, int i11, int i12) {
        if (i10 < 0 || i11 > i12) {
            StringBuilder sbO = a5.a.o(i10, i11, "fromIndex: ", ", toIndex: ", ", size: ");
            sbO.append(i12);
            throw new IndexOutOfBoundsException(sbO.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("fromIndex: ", i10, " > toIndex: ", i11));
        }
    }

    public static int e(int i10, int i11) {
        int i12 = i10 + (i10 >> 1);
        if (i12 - i11 < 0) {
            i12 = i11;
        }
        return i12 - 2147483639 > 0 ? i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i12;
    }
}
