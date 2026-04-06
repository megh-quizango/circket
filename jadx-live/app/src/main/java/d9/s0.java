package d9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements l, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s9.a f1834j;
    public Object k;

    public s0(s9.a initializer) {
        kotlin.jvm.internal.s.g(initializer, "initializer");
        this.f1834j = initializer;
        this.k = l0.f1827a;
    }

    @Override // d9.l
    public final Object getValue() {
        if (this.k == l0.f1827a) {
            s9.a aVar = this.f1834j;
            kotlin.jvm.internal.s.d(aVar);
            this.k = aVar.invoke();
            this.f1834j = null;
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
