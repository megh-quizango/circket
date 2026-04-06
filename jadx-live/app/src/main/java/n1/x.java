package n1;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class a {
    }

    public abstract String a();

    public abstract byte[] b();

    public abstract k1.f c();

    public final x d(k1.f fVar) {
        l lVar = new l();
        lVar.c = k1.f.f2449j;
        String strA = a();
        if (strA == null) {
            throw new NullPointerException("Null backendName");
        }
        lVar.f2682a = strA;
        if (fVar == null) {
            throw new NullPointerException("Null priority");
        }
        lVar.c = fVar;
        lVar.b = b();
        return lVar.a();
    }

    public final String toString() {
        String strA = a();
        k1.f fVarC = c();
        String strEncodeToString = b() == null ? "" : Base64.encodeToString(b(), 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(strA);
        sb.append(", ");
        sb.append(fVarC);
        sb.append(", ");
        return androidx.compose.foundation.b.w(sb, strEncodeToString, ")");
    }
}
