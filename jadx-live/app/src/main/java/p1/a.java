package p1;

import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Provider {
    public static final Object l = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Provider f2819j;
    public volatile Object k;

    public static Provider a(Provider provider) {
        provider.getClass();
        if (provider instanceof a) {
            return provider;
        }
        a aVar = new a();
        aVar.k = l;
        aVar.f2819j = provider;
        return aVar;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Object obj;
        Object obj2 = this.k;
        Object obj3 = l;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.k;
                if (obj == obj3) {
                    obj = this.f2819j.get();
                    Object obj4 = this.k;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.k = obj;
                    this.f2819j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
