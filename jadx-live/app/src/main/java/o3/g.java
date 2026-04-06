package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final char f2739j;
    public final char k;

    public g(char c, char c10) {
        this.f2739j = c;
        this.k = c10;
    }

    @Override // o3.k
    public final boolean c(char c) {
        return c == this.f2739j || c == this.k;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + k.a(this.f2739j) + k.a(this.k) + "\")";
    }
}
