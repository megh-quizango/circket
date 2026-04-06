package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f75j;
    public static final e k;
    public static final /* synthetic */ e[] l;

    static {
        e eVar = new e("NONE", 0);
        f75j = eVar;
        e eVar2 = new e("ADD", 1);
        e eVar3 = new e("INVERT", 2);
        k = eVar3;
        l = new e[]{eVar, eVar2, eVar3, new e("LUMA", 3), new e("LUMA_INVERTED", 4), new e("UNKNOWN", 5)};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) l.clone();
    }
}
