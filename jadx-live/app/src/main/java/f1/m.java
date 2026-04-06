package f1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1992a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;

    public m(long j10) {
        this.b = j10;
    }

    public final synchronized Object a(Object obj) {
        l lVar;
        lVar = (l) this.f1992a.get(obj);
        return lVar != null ? lVar.f1991a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j10 = iB;
        if (j10 >= this.b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.c += j10;
        }
        l lVar = (l) this.f1992a.put(obj, obj2 == null ? null : new l(obj2, iB));
        if (lVar != null) {
            this.c -= (long) lVar.b;
            if (!lVar.f1991a.equals(obj2)) {
                c(obj, lVar.f1991a);
            }
        }
        e(this.b);
        return lVar != null ? lVar.f1991a : null;
    }

    public final synchronized void e(long j10) {
        while (this.c > j10) {
            Iterator it = this.f1992a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            l lVar = (l) entry.getValue();
            this.c -= (long) lVar.b;
            Object key = entry.getKey();
            it.remove();
            c(key, lVar.f1991a);
        }
    }
}
