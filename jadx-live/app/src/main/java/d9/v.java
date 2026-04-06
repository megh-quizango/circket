package d9;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements l, Serializable {
    public static final AtomicReferenceFieldUpdater l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile s9.a f1837j;
    public volatile Object k;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    static {
        new a(null);
        l = AtomicReferenceFieldUpdater.newUpdater(v.class, Object.class, "k");
    }

    public v(s9.a initializer) {
        kotlin.jvm.internal.s.g(initializer, "initializer");
        this.f1837j = initializer;
        this.k = l0.f1827a;
    }

    @Override // d9.l
    public final Object getValue() {
        Object obj = this.k;
        l0 l0Var = l0.f1827a;
        if (obj != l0Var) {
            return obj;
        }
        s9.a aVar = this.f1837j;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, l0Var, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != l0Var) {
                }
            }
            this.f1837j = null;
            return objInvoke;
        }
        return this.k;
    }

    @Override // d9.l
    public final boolean isInitialized() {
        return this.k != l0.f1827a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
