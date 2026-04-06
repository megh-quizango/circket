package la;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f2572j;
    public static final b k;
    public static final b l;
    public static final b m;
    public static final b n;
    public static final /* synthetic */ b[] o;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f2572j = bVar;
        b bVar2 = new b("BLOCKING", 1);
        k = bVar2;
        b bVar3 = new b("PARKING", 2);
        l = bVar3;
        b bVar4 = new b("DORMANT", 3);
        m = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        n = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        o = bVarArr;
        com.bumptech.glide.d.E(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) o.clone();
    }
}
