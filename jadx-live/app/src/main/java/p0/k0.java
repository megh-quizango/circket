package p0;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class k0 {
    public static final l0 e = new l0();
    public static final j0 f = new j0();
    public final Pools.Pool d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2792a = new ArrayList();
    public final HashSet c = new HashSet();
    public final l0 b = e;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class f2793a;
        public final Class b;
        public final e0 c;

        public a(@NonNull Class<Object> cls, @NonNull Class<Object> cls2, @NonNull e0 e0Var) {
            this.f2793a = cls;
            this.b = cls2;
            this.c = e0Var;
        }
    }

    public k0(@NonNull Pools.Pool<List<Throwable>> pool) {
        this.d = pool;
    }

    public final synchronized ArrayList a(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = this.f2792a;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                a aVar = (a) obj;
                if (!this.c.contains(aVar) && aVar.f2793a.isAssignableFrom(cls)) {
                    this.c.add(aVar);
                    arrayList.add(c(aVar));
                    this.c.remove(aVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    public final synchronized d0 b(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.f2792a;
            int size = arrayList2.size();
            boolean z10 = false;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                a aVar = (a) obj;
                if (this.c.contains(aVar)) {
                    z10 = true;
                } else if (aVar.f2793a.isAssignableFrom(cls) && aVar.b.isAssignableFrom(cls2)) {
                    this.c.add(aVar);
                    arrayList.add(c(aVar));
                    this.c.remove(aVar);
                }
            }
            if (arrayList.size() > 1) {
                l0 l0Var = this.b;
                Pools.Pool pool = this.d;
                l0Var.getClass();
                return new i0(arrayList, pool);
            }
            if (arrayList.size() == 1) {
                return (d0) arrayList.get(0);
            }
            if (!z10) {
                throw new j.c((Class<?>) cls, (Class<?>) cls2);
            }
            return f;
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    public final d0 c(a aVar) {
        d0 d0VarB = aVar.c.b(this);
        f1.h.c(d0VarB, "Argument must not be null");
        return d0VarB;
    }

    public final synchronized ArrayList d(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f2792a;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            a aVar = (a) obj;
            if (!arrayList.contains(aVar.b) && aVar.f2793a.isAssignableFrom(cls)) {
                arrayList.add(aVar.b);
            }
        }
        return arrayList;
    }
}
