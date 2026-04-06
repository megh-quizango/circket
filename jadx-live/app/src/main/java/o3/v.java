package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2745j;

    public v(Object obj) {
        this.f2745j = obj;
    }

    @Override // o3.n
    public final Object a() {
        return this.f2745j;
    }

    @Override // o3.n
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f2745j.equals(((v) obj).f2745j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2745j.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f2745j + ")";
    }
}
