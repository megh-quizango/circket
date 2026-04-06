package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f2361j;
    public static final b k;
    public static final b l;
    public static final /* synthetic */ b[] m;

    static {
        b bVar = new b("PREFER_ARGB_8888", 0);
        f2361j = bVar;
        b bVar2 = new b("PREFER_RGB_565", 1);
        k = bVar2;
        m = new b[]{bVar, bVar2};
        l = bVar;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) m.clone();
    }
}
