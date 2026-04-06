package k1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2448a;

    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f2448a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f2448a.equals(((c) obj).f2448a);
    }

    public final int hashCode() {
        return this.f2448a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder("Encoding{name=\""), this.f2448a, "\"}");
    }
}
