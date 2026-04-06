package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f4042j;
    public static final h k;
    public static final /* synthetic */ h[] l;

    static {
        h hVar = new h("NORMAL", 0);
        f4042j = hVar;
        h hVar2 = new h("MULTIPLY", 1);
        k = hVar2;
        l = new h[]{hVar, hVar2, new h("SCREEN", 2), new h("OVERLAY", 3), new h("DARKEN", 4), new h("LIGHTEN", 5), new h("COLOR_DODGE", 6), new h("COLOR_BURN", 7), new h("HARD_LIGHT", 8), new h("SOFT_LIGHT", 9), new h("DIFFERENCE", 10), new h("EXCLUSION", 11), new h("HUE", 12), new h("SATURATION", 13), new h("COLOR", 14), new h("LUMINOSITY", 15), new h("ADD", 16), new h("HARD_MIX", 17)};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) l.clone();
    }
}
