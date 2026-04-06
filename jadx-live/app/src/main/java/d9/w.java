package d9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements l, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s9.a f1838j;
    public volatile Object k;
    public final Object l;

    public w(s9.a initializer, Object obj) {
        kotlin.jvm.internal.s.g(initializer, "initializer");
        this.f1838j = initializer;
        this.k = l0.f1827a;
        this.l = obj == null ? this : obj;
    }

    @Override // d9.l
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.k;
        l0 l0Var = l0.f1827a;
        if (obj != l0Var) {
            return obj;
        }
        synchronized (this.l) {
            objInvoke = this.k;
            if (objInvoke == l0Var) {
                s9.a aVar = this.f1838j;
                kotlin.jvm.internal.s.d(aVar);
                objInvoke = aVar.invoke();
                this.k = objInvoke;
                this.f1838j = null;
            }
        }
        return objInvoke;
    }

    @Override // d9.l
    public final boolean isInitialized() {
        return this.k != l0.f1827a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ w(s9.a aVar, Object obj, int i10, kotlin.jvm.internal.k kVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
