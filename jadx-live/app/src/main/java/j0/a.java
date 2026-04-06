package j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f2360j;
    public static final a k;
    public static final a l;
    public static final a m;
    public static final a n;
    public static final /* synthetic */ a[] o;

    static {
        a aVar = new a("LOCAL", 0);
        f2360j = aVar;
        a aVar2 = new a("REMOTE", 1);
        k = aVar2;
        a aVar3 = new a("DATA_DISK_CACHE", 2);
        l = aVar3;
        a aVar4 = new a("RESOURCE_DISK_CACHE", 3);
        m = aVar4;
        a aVar5 = new a("MEMORY_CACHE", 4);
        n = aVar5;
        o = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) o.clone();
    }
}
