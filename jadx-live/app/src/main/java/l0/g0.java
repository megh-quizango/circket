package l0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pools.Pool f2497a;
    public final List b;
    public final String c;

    public g0(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<n> list, Pools.Pool<List<Throwable>> pool) {
        this.f2497a = pool;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final i0 a(int i10, int i11, com.bumptech.glide.load.data.g gVar, d0.c cVar, j0.j jVar) {
        Pools.Pool pool = this.f2497a;
        List list = (List) pool.acquire();
        f1.h.c(list, "Argument must not be null");
        try {
            List list2 = this.b;
            int size = list2.size();
            i0 i0VarA = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    i0VarA = ((n) list2.get(i12)).a(i10, i11, gVar, cVar, jVar);
                } catch (e0 e) {
                    list.add(e);
                }
                if (i0VarA != null) {
                    break;
                }
            }
            if (i0VarA != null) {
                return i0VarA;
            }
            throw new e0(this.c, new ArrayList(list));
        } finally {
            pool.release(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
