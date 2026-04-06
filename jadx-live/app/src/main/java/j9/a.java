package j9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f2417j;
    public static final a k;
    public static final a l;
    public static final /* synthetic */ a[] m;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f2417j = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        k = aVar2;
        a aVar3 = new a("RESUMED", 2);
        l = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        m = aVarArr;
        com.bumptech.glide.d.E(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) m.clone();
    }
}
