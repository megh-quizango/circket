package p0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2791a;
    public final Pools.Pool b;

    public i0(ArrayList arrayList, Pools.Pool pool) {
        this.f2791a = arrayList;
        this.b = pool;
    }

    @Override // p0.d0
    public final boolean a(Object obj) {
        ArrayList arrayList = this.f2791a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (((d0) obj2).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // p0.d0
    public final c0 b(Object obj, int i10, int i11, j0.j jVar) {
        c0 c0VarB;
        ArrayList arrayList = this.f2791a;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        j0.g gVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            d0 d0Var = (d0) arrayList.get(i12);
            if (d0Var.a(obj) && (c0VarB = d0Var.b(obj, i10, i11, jVar)) != null) {
                gVar = c0VarB.f2785a;
                arrayList2.add(c0VarB.c);
            }
        }
        if (arrayList2.isEmpty() || gVar == null) {
            return null;
        }
        return new c0(gVar, new h0(arrayList2, this.b));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f2791a.toArray()) + '}';
    }
}
