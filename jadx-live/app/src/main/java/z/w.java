package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w f4059j;
    public static final /* synthetic */ w[] k;

    static {
        w wVar = new w("MITER", 0);
        f4059j = wVar;
        k = new w[]{wVar, new w("ROUND", 1), new w("BEVEL", 2)};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) k.clone();
    }
}
