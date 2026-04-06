package p0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2815a;

    public v(String str) {
        this.f2815a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f2815a.equals(((v) obj).f2815a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2815a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder("StringHeaderFactory{value='"), this.f2815a, "'}");
    }
}
