package androidx.datastore.core;

import ha.j;
import ha.n1;
import ha.o1;
import ha.v0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DataStoreInMemoryCache<T> {
    private final v0 cachedValue;

    public DataStoreInMemoryCache() {
        UnInitialized unInitialized = UnInitialized.INSTANCE;
        s.e(unInitialized, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.cachedValue = o1.a(unInitialized);
    }

    private static /* synthetic */ void getCachedValue$annotations() {
    }

    public final State<T> getCurrentState() {
        return (State) ((n1) this.cachedValue).getValue();
    }

    public final j getFlow() {
        return this.cachedValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.core.State<T> tryUpdate(androidx.datastore.core.State<T> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.s.g(r7, r0)
            ha.v0 r0 = r6.cachedValue
        L7:
            r1 = r0
            ha.n1 r1 = (ha.n1) r1
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            androidx.datastore.core.State r3 = (androidx.datastore.core.State) r3
            boolean r4 = r3 instanceof androidx.datastore.core.ReadException
            if (r4 == 0) goto L17
            r4 = 1
            goto L1d
        L17:
            androidx.datastore.core.UnInitialized r4 = androidx.datastore.core.UnInitialized.INSTANCE
            boolean r4 = kotlin.jvm.internal.s.b(r3, r4)
        L1d:
            if (r4 == 0) goto L20
            goto L2e
        L20:
            boolean r4 = r3 instanceof androidx.datastore.core.Data
            if (r4 == 0) goto L30
            int r4 = r7.getVersion()
            int r5 = r3.getVersion()
            if (r4 <= r5) goto L34
        L2e:
            r3 = r7
            goto L34
        L30:
            boolean r4 = r3 instanceof androidx.datastore.core.Final
            if (r4 == 0) goto L45
        L34:
            if (r2 != 0) goto L38
            ja.x r2 = ia.r.f2352a
        L38:
            if (r3 != 0) goto L3d
            ja.x r4 = ia.r.f2352a
            goto L3e
        L3d:
            r4 = r3
        L3e:
            boolean r1 = r1.j(r2, r4)
            if (r1 == 0) goto L7
            return r3
        L45:
            d9.o r7 = new d9.o
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreInMemoryCache.tryUpdate(androidx.datastore.core.State):androidx.datastore.core.State");
    }
}
