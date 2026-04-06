package l0;

import android.util.Log;
import androidx.core.util.Pools;
import com.bumptech.glide.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2524a;
    public final List b;
    public final x0.e c;
    public final Pools.Pool d;
    public final String e;

    public n(Class<Object> cls, Class<Object> cls2, Class<Object> cls3, List<? extends j0.l> list, x0.e eVar, Pools.Pool<List<Throwable>> pool) {
        this.f2524a = cls;
        this.b = list;
        this.c = eVar;
        this.d = pool;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final i0 a(int i10, int i11, com.bumptech.glide.load.data.g gVar, d0.c cVar, j0.j jVar) {
        i0 i0VarA;
        j0.n nVar;
        int iB;
        boolean z10;
        boolean z11;
        boolean z12;
        Object gVar2;
        Pools.Pool pool = this.d;
        List list = (List) pool.acquire();
        f1.h.c(list, "Argument must not be null");
        try {
            i0 i0VarB = b(gVar, i10, i11, jVar, list);
            pool.release(list);
            m mVar = (m) cVar.l;
            j0.a aVar = (j0.a) cVar.k;
            k kVar = mVar.f2513j;
            Class<?> cls = i0VarB.get().getClass();
            j0.m mVarA = null;
            if (aVar != j0.a.m) {
                j0.n nVarE = kVar.e(cls);
                nVar = nVarE;
                i0VarA = nVarE.a(mVar.f2514q, i0VarB, mVar.f2518u, mVar.f2519v);
            } else {
                i0VarA = i0VarB;
                nVar = null;
            }
            if (!i0VarB.equals(i0VarA)) {
                i0VarB.recycle();
            }
            if (kVar.c.a().d.a(i0VarA.a()) != null) {
                mVarA = kVar.c.a().d.a(i0VarA.a());
                if (mVarA == null) {
                    throw new j.d(i0VarA.a());
                }
                iB = mVarA.b(mVar.f2521x);
            } else {
                iB = 3;
            }
            j0.m mVar2 = mVarA;
            j0.g gVar3 = mVar.F;
            ArrayList arrayListB = kVar.b();
            int size = arrayListB.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z10 = false;
                    break;
                }
                if (((p0.c0) arrayListB.get(i12)).f2785a.equals(gVar3)) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            if (mVar.f2520w.d(!z10, aVar, iB)) {
                if (mVar2 == null) {
                    throw new j.d(i0VarA.get().getClass());
                }
                int iA = r.v.a(iB);
                if (iA == 0) {
                    z11 = false;
                    z12 = true;
                    gVar2 = new g(mVar.F, mVar.f2515r);
                } else {
                    if (iA != 1) {
                        throw new IllegalArgumentException("Unknown strategy: ".concat(iB != 1 ? iB != 2 ? iB != 3 ? "null" : "NONE" : "TRANSFORMED" : "SOURCE"));
                    }
                    z11 = false;
                    z12 = true;
                    gVar2 = new k0(kVar.c.f999a, mVar.F, mVar.f2515r, mVar.f2518u, mVar.f2519v, nVar, cls, mVar.f2521x);
                }
                h0 h0Var = (h0) h0.n.acquire();
                h0Var.m = z11;
                h0Var.l = z12;
                h0Var.k = i0VarA;
                h hVar = mVar.o;
                hVar.k = gVar2;
                hVar.l = mVar2;
                hVar.m = h0Var;
                i0VarA = h0Var;
            }
            return this.c.a(i0VarA, jVar);
        } catch (Throwable th) {
            pool.release(list);
            throw th;
        }
    }

    public final i0 b(com.bumptech.glide.load.data.g gVar, int i10, int i11, j0.j jVar, List list) throws e0 {
        List list2 = this.b;
        int size = list2.size();
        i0 i0VarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            j0.l lVar = (j0.l) list2.get(i12);
            try {
                if (lVar.a(gVar.a(), jVar)) {
                    i0VarB = lVar.b(gVar.a(), i10, i11, jVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + lVar, e);
                }
                list.add(e);
            }
            if (i0VarB != null) {
                break;
            }
        }
        if (i0VarB != null) {
            return i0VarB;
        }
        throw new e0(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f2524a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
