package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements o {
    public static String a(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static k b(String str) {
        int length = str.length();
        return length != 0 ? length != 1 ? length != 2 ? new d(str) : new g(str.charAt(0), str.charAt(1)) : new f(str.charAt(0), 0) : c.o;
    }

    public abstract boolean c(char c);

    public k d() {
        return new i(this);
    }
}
