package v4;

import com.bumptech.glide.d;
import w4.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {
    private static final /* synthetic */ l9.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a USER = new a("USER", 0);
    public static final a SUBSCRIPTION = new a("SUBSCRIPTION", 1);

    private static final /* synthetic */ a[] $values() {
        return new a[]{USER, SUBSCRIPTION};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = d.E(aVarArr$values);
    }

    private a(String str, int i10) {
    }

    public static l9.a getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
