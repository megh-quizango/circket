package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f4041j;
    public static final g k;
    public static final /* synthetic */ g[] l;

    static {
        g gVar = new g("LINEAR", 0);
        f4041j = gVar;
        g gVar2 = new g("RADIAL", 1);
        k = gVar2;
        l = new g[]{gVar, gVar2};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) l.clone();
    }
}
