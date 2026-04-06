package a8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g EMAIL = new g("EMAIL", 0);
    public static final g SMS = new g("SMS", 1);
    public static final g PUSH = new g("PUSH", 2);

    private static final /* synthetic */ g[] $values() {
        return new g[]{EMAIL, SMS, PUSH};
    }

    static {
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(gVarArr$values);
    }

    private g(String str, int i10) {
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
