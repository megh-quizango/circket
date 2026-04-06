package s5;

import kotlin.jvm.internal.k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final a Companion;
    public static final c NONE = new c("NONE", 0);
    public static final c FATAL = new c("FATAL", 1);
    public static final c ERROR = new c("ERROR", 2);
    public static final c WARN = new c("WARN", 3);
    public static final c INFO = new c("INFO", 4);
    public static final c DEBUG = new c("DEBUG", 5);
    public static final c VERBOSE = new c("VERBOSE", 6);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final c fromInt(int i10) {
            return c.values()[i10];
        }

        private a() {
        }
    }

    private static final /* synthetic */ c[] $values() {
        return new c[]{NONE, FATAL, ERROR, WARN, INFO, DEBUG, VERBOSE};
    }

    static {
        c[] cVarArr$values = $values();
        $VALUES = cVarArr$values;
        $ENTRIES = com.bumptech.glide.d.E(cVarArr$values);
        Companion = new a(null);
    }

    private c(String str, int i10) {
    }

    public static final c fromInt(int i10) {
        return Companion.fromInt(i10);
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
