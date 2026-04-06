package ma;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2655j;
    public static final d k;
    public static final d l;
    public static final d m;
    public static final /* synthetic */ d[] n;

    static {
        d dVar = new d("SUCCESSFUL", 0);
        f2655j = dVar;
        d dVar2 = new d("REREGISTER", 1);
        k = dVar2;
        d dVar3 = new d("CANCELLED", 2);
        l = dVar3;
        d dVar4 = new d("ALREADY_SELECTED", 3);
        m = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        n = dVarArr;
        com.bumptech.glide.d.E(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) n.clone();
    }
}
