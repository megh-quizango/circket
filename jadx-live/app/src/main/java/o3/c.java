package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h {
    public static final c l = new c("CharMatcher.any()", 0);
    public static final c m = new c("CharMatcher.ascii()", 1);
    public static final c n = new c("CharMatcher.javaIsoControl()", 2);
    public static final c o = new c("CharMatcher.none()", 3);
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i10) {
        super(str);
        this.k = i10;
    }

    @Override // o3.k
    public final boolean c(char c) {
        switch (this.k) {
            case 0:
                return true;
            case 1:
                return c <= 127;
            case 2:
                return c <= 31 || (c >= 127 && c <= 159);
            default:
                return false;
        }
    }

    @Override // o3.e, o3.k
    public k d() {
        switch (this.k) {
            case 0:
                return o;
            case 3:
                return l;
            default:
                return super.d();
        }
    }
}
