package c0;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0.c f923a = d0.c.m("a", "p", CmcdData.STREAMING_FORMAT_SS, "rz", "r", w6.a.PUSH_MINIFIED_BUTTONS_LIST, "so", "eo", "sk", "sa", "rx", "ry");
    public static final d0.c b = d0.c.m("k");

    public static void a(y.b bVar, r.i iVar) {
        Float fValueOf = Float.valueOf(0.0f);
        List list = (List) bVar.b;
        if (list.isEmpty()) {
            list.add(new f0.a(iVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(iVar.m)));
        } else if (((f0.a) list.get(0)).b == null) {
            list.set(0, new f0.a(iVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(iVar.m)));
        }
    }

    public static boolean b(y.b bVar) {
        if (bVar != null) {
            return bVar.c() && ((Float) ((f0.a) ((List) bVar.b).get(0)).b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y.n c(d0.e r27, r.i r28) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c0.c.c(d0.e, r.i):y.n");
    }
}
