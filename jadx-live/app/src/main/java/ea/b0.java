package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends i9.a {
    public static final a k = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f1930j;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements i9.i {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    public b0(String str) {
        super(k);
        this.f1930j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && kotlin.jvm.internal.s.b(this.f1930j, ((b0) obj).f1930j);
    }

    public final int hashCode() {
        return this.f1930j.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.b.n(')', this.f1930j, new StringBuilder("CoroutineName("));
    }
}
