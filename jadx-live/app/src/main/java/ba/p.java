package ba;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements f {
    public static final /* synthetic */ p[] k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f917j;

    static {
        p[] pVarArr = {new p("IGNORE_CASE", 0, 2), new p("MULTILINE", 1, 8), new p("LITERAL", 2, 16), new p("UNIX_LINES", 3, 1), new p("COMMENTS", 4, 4), new p("DOT_MATCHES_ALL", 5, 32), new p("CANON_EQ", 6, 128)};
        k = pVarArr;
        com.bumptech.glide.d.E(pVarArr);
    }

    public p(String str, int i10, int i11) {
        this.f917j = i11;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) k.clone();
    }
}
