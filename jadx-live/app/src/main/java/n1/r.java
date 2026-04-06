package n1;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class a {
        public final void a(String str, String str2) {
            ((HashMap) b()).put(str, str2);
        }

        public abstract Map b();
    }

    public final String a(String str) {
        String str2 = (String) b().get(str);
        return str2 == null ? "" : str2;
    }

    public abstract Map b();

    public abstract Integer c();

    public abstract q d();

    public abstract long e();

    public abstract byte[] f();

    public abstract byte[] g();

    public final int h(String str) {
        String str2 = (String) b().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public abstract Integer i();

    public abstract String j();

    public abstract String k();

    public abstract long l();

    public final i m() {
        i iVar = new i();
        String strK = k();
        if (strK == null) {
            throw new NullPointerException("Null transportName");
        }
        iVar.f2675a = strK;
        iVar.b = c();
        iVar.g = i();
        iVar.h = j();
        iVar.f2676i = f();
        iVar.f2677j = g();
        q qVarD = d();
        if (qVarD == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        iVar.c = qVarD;
        iVar.d = Long.valueOf(e());
        iVar.e = Long.valueOf(l());
        iVar.f = new HashMap(b());
        return iVar;
    }
}
