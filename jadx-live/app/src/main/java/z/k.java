package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f4045j;
    public static final k k;
    public static final k l;
    public static final k m;
    public static final k n;
    public static final /* synthetic */ k[] o;

    static {
        k kVar = new k("MERGE", 0);
        f4045j = kVar;
        k kVar2 = new k("ADD", 1);
        k = kVar2;
        k kVar3 = new k("SUBTRACT", 2);
        l = kVar3;
        k kVar4 = new k("INTERSECT", 3);
        m = kVar4;
        k kVar5 = new k("EXCLUDE_INTERSECTIONS", 4);
        n = kVar5;
        o = new k[]{kVar, kVar2, kVar3, kVar4, kVar5};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) o.clone();
    }
}
