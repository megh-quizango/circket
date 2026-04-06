package ga;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2204a;

    public k(Throwable th) {
        this.f2204a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return kotlin.jvm.internal.s.b(this.f2204a, ((k) obj).f2204a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f2204a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // ga.m
    public final String toString() {
        return "Closed(" + this.f2204a + ')';
    }
}
