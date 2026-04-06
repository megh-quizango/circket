package z2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f4080j;
    public static final h k;
    public static final h l;
    public static final h m;
    public static final /* synthetic */ h[] n;

    static {
        h hVar = new h("HIDING", 0);
        f4080j = hVar;
        h hVar2 = new h("HIDDEN", 1);
        k = hVar2;
        h hVar3 = new h("SHOWING", 2);
        l = hVar3;
        h hVar4 = new h("SHOWN", 3);
        m = hVar4;
        n = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) n.clone();
    }
}
