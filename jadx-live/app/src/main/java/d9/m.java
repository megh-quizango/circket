package d9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class m {
    public static l a(n nVar, s9.a initializer) {
        kotlin.jvm.internal.s.g(initializer, "initializer");
        int iOrdinal = nVar.ordinal();
        if (iOrdinal == 0) {
            return new w(initializer, null, 2, null);
        }
        if (iOrdinal == 1) {
            return new v(initializer);
        }
        if (iOrdinal == 2) {
            return new s0(initializer);
        }
        throw new o();
    }

    public static w b(s9.a initializer) {
        kotlin.jvm.internal.s.g(initializer, "initializer");
        return new w(initializer, null, 2, null);
    }
}
