package n3;

import androidx.annotation.RecentlyNonNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f2698j;
    public static final g k;
    public static final g l;
    public static final /* synthetic */ g[] m;

    static {
        g gVar = new g("UNKNOWN", 0);
        f2698j = gVar;
        g gVar2 = new g("NOT_REQUIRED", 1);
        k = gVar2;
        g gVar3 = new g("REQUIRED", 2);
        l = gVar3;
        m = new g[]{gVar, gVar2, gVar3};
    }

    @RecentlyNonNull
    public static g valueOf(@RecentlyNonNull String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    @RecentlyNonNull
    public static g[] values() {
        return (g[]) m.clone();
    }
}
