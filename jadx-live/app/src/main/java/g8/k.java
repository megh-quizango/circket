package g8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k {
    public static final k b = new k(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2178a;

    public k(Object obj) {
        this.f2178a = obj;
    }

    public final Throwable a() {
        Object obj = this.f2178a;
        if (obj instanceof x8.k) {
            return ((x8.k) obj).f3994j;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return m8.i.a(this.f2178a, ((k) obj).f2178a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f2178a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.f2178a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (obj instanceof x8.k) {
            return "OnErrorNotification[" + ((x8.k) obj).f3994j + "]";
        }
        return "OnNextNotification[" + obj + "]";
    }
}
