package c5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b NOTIFICATION_CLICK = new b("NOTIFICATION_CLICK", 0);
    public static final b APP_OPEN = new b("APP_OPEN", 1);
    public static final b APP_CLOSE = new b("APP_CLOSE", 2);

    private static final /* synthetic */ b[] $values() {
        return new b[]{NOTIFICATION_CLICK, APP_OPEN, APP_CLOSE};
    }

    static {
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(bVarArr$values);
    }

    private b(String str, int i10) {
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final boolean isAppClose() {
        return this == APP_CLOSE;
    }

    public final boolean isAppOpen() {
        return this == APP_OPEN;
    }

    public final boolean isNotificationClick() {
        return this == NOTIFICATION_CLICK;
    }
}
