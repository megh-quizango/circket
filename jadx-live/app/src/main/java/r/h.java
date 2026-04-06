package r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f3006j;
    public static final h k;
    public static final h l;
    public static final h m;
    public static final h n;
    public static final h o;
    public static final /* synthetic */ h[] p;

    static {
        h hVar = new h("SET_ANIMATION", 0);
        f3006j = hVar;
        h hVar2 = new h("SET_PROGRESS", 1);
        k = hVar2;
        h hVar3 = new h("SET_REPEAT_MODE", 2);
        l = hVar3;
        h hVar4 = new h("SET_REPEAT_COUNT", 3);
        m = hVar4;
        h hVar5 = new h("SET_IMAGE_ASSETS", 4);
        n = hVar5;
        h hVar6 = new h("PLAY_OPTION", 5);
        o = hVar6;
        p = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) p.clone();
    }
}
