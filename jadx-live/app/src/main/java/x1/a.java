package x1;

import android.util.SparseArray;
import java.util.HashMap;
import k1.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f3979a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(f.f2449j, 0);
        map.put(f.k, 1);
        map.put(f.l, 2);
        for (f fVar : map.keySet()) {
            f3979a.append(((Integer) b.get(fVar)).intValue(), fVar);
        }
    }

    public static int a(f fVar) {
        Integer num = (Integer) b.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + fVar);
    }

    public static f b(int i10) {
        f fVar = (f) f3979a.get(i10);
        if (fVar != null) {
            return fVar;
        }
        throw new IllegalArgumentException(a5.a.h(i10, "Unknown Priority for value "));
    }
}
