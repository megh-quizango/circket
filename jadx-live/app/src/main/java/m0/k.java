package m0;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.c f2583a;
    public final j b;
    public final HashMap c;
    public final HashMap d;
    public final int e;
    public int f;

    @VisibleForTesting
    public k() {
        this.f2583a = new d0.c(10);
        this.b = new j();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = 4194304;
    }

    public final void a(Class cls, int i10) {
        NavigableMap navigableMapF = f(cls);
        Integer num = (Integer) navigableMapF.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapF.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapF.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    public final void b(int i10) {
        while (this.f > i10) {
            Object objP = this.f2583a.p();
            f1.h.b(objP);
            a aVarD = d(objP.getClass());
            this.f -= aVarD.a() * aVarD.b(objP);
            a(objP.getClass(), aVarD.b(objP));
            if (Log.isLoggable(aVarD.getTag(), 2)) {
                Log.v(aVarD.getTag(), "evicted: " + aVarD.b(objP));
            }
        }
    }

    public final synchronized Object c(Class cls, int i10) {
        i iVar;
        int i11;
        try {
            Integer num = (Integer) f(cls).ceilingKey(Integer.valueOf(i10));
            if (num == null || ((i11 = this.f) != 0 && this.e / i11 < 2 && num.intValue() > i10 * 8)) {
                j jVar = this.b;
                m mVarE = (m) ((ArrayDeque) jVar.b).poll();
                if (mVarE == null) {
                    mVarE = jVar.e();
                }
                iVar = (i) mVarE;
                iVar.b = i10;
                iVar.c = cls;
            } else {
                j jVar2 = this.b;
                int iIntValue = num.intValue();
                m mVarE2 = (m) ((ArrayDeque) jVar2.b).poll();
                if (mVarE2 == null) {
                    mVarE2 = jVar2.e();
                }
                iVar = (i) mVarE2;
                iVar.b = iIntValue;
                iVar.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return e(iVar, cls);
    }

    public final a d(Class cls) {
        a fVar;
        HashMap map = this.d;
        a aVar = (a) map.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            fVar = new h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            fVar = new f();
        }
        map.put(cls, fVar);
        return fVar;
    }

    public final Object e(i iVar, Class cls) {
        a aVarD = d(cls);
        Object objI = this.f2583a.i(iVar);
        if (objI != null) {
            this.f -= aVarD.a() * aVarD.b(objI);
            a(cls, aVarD.b(objI));
        }
        if (objI != null) {
            return objI;
        }
        if (Log.isLoggable(aVarD.getTag(), 2)) {
            Log.v(aVarD.getTag(), "Allocated " + iVar.b + " bytes");
        }
        return aVarD.newArray(iVar.b);
    }

    public final NavigableMap f(Class cls) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void g(Object obj) {
        Class<?> cls = obj.getClass();
        a aVarD = d(cls);
        int iB = aVarD.b(obj);
        int iA = aVarD.a() * iB;
        if (iA <= this.e / 2) {
            j jVar = this.b;
            m mVarE = (m) ((ArrayDeque) jVar.b).poll();
            if (mVarE == null) {
                mVarE = jVar.e();
            }
            i iVar = (i) mVarE;
            iVar.b = iB;
            iVar.c = cls;
            this.f2583a.n(iVar, obj);
            NavigableMap navigableMapF = f(cls);
            Integer num = (Integer) navigableMapF.get(Integer.valueOf(iVar.b));
            Integer numValueOf = Integer.valueOf(iVar.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapF.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            b(this.e);
        }
    }

    public k(int i10) {
        this.f2583a = new d0.c(10);
        this.b = new j();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = i10;
    }
}
