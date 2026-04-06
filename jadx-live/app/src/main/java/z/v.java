package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f4058j;
    public static final /* synthetic */ v[] k;

    static {
        v vVar = new v("BUTT", 0);
        f4058j = vVar;
        k = new v[]{vVar, new v("ROUND", 1), new v("UNKNOWN", 2)};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) k.clone();
    }
}
