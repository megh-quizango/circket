package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2738j;
    public final char k;

    public /* synthetic */ f(char c, int i10) {
        this.f2738j = i10;
        this.k = c;
    }

    @Override // o3.k
    public final boolean c(char c) {
        switch (this.f2738j) {
            case 0:
                if (c == this.k) {
                }
                break;
            default:
                if (c != this.k) {
                }
                break;
        }
        return false;
    }

    @Override // o3.e, o3.k
    public final k d() {
        switch (this.f2738j) {
            case 0:
                return new f(this.k, 1);
            default:
                return new f(this.k, 0);
        }
    }

    public final String toString() {
        switch (this.f2738j) {
            case 0:
                return "CharMatcher.is('" + k.a(this.k) + "')";
            default:
                return "CharMatcher.isNot('" + k.a(this.k) + "')";
        }
    }
}
