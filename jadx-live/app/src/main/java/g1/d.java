package g1;

import android.util.Log;
import androidx.core.util.Pools;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Pools.Pool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2102a;
    public final f b;
    public final Pools.SynchronizedPool c;

    public d(Pools.SynchronizedPool synchronizedPool, c cVar, f fVar) {
        this.c = synchronizedPool;
        this.f2102a = cVar;
        this.b = fVar;
    }

    @Override // androidx.core.util.Pools.Pool
    public final Object acquire() {
        Object objAcquire = this.c.acquire();
        if (objAcquire == null) {
            objAcquire = this.f2102a.c();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof e) {
            ((e) objAcquire).b().f2104a = false;
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools.Pool
    public final boolean release(Object obj) {
        if (obj instanceof e) {
            ((e) obj).b().f2104a = true;
        }
        this.b.d(obj);
        return this.c.release(obj);
    }
}
