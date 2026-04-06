package da;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c extends b {
    public static final void b(int i10, String str) {
        if (str.charAt(i10) == '-') {
            return;
        }
        StringBuilder sbP = a5.a.p(i10, "Expected '-' (hyphen) at index ", ", but was '");
        sbP.append(str.charAt(i10));
        sbP.append('\'');
        throw new IllegalArgumentException(sbP.toString().toString());
    }
}
