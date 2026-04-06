package ba;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(int i10) {
        if (2 > i10 || i10 >= 37) {
            StringBuilder sbP = a5.a.p(i10, "radix ", " was not in valid range ");
            sbP.append(new y9.f(2, 36));
            throw new IllegalArgumentException(sbP.toString());
        }
    }

    public static boolean b(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
