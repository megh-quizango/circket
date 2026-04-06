package l5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c CREATE = new c("CREATE", 0);
    public static final c ALTER = new c("ALTER", 1);
    public static final c NONE = new c("NONE", 2);

    private static final /* synthetic */ c[] $values() {
        return new c[]{CREATE, ALTER, NONE};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(cVarArr$values);
    }

    private c(String str, int i10) {
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
