package ea;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d0 f1934j;
    public static final d0 k;
    public static final d0 l;
    public static final d0 m;
    public static final /* synthetic */ d0[] n;

    static {
        d0 d0Var = new d0("DEFAULT", 0);
        f1934j = d0Var;
        d0 d0Var2 = new d0("LAZY", 1);
        k = d0Var2;
        d0 d0Var3 = new d0("ATOMIC", 2);
        l = d0Var3;
        d0 d0Var4 = new d0("UNDISPATCHED", 3);
        m = d0Var4;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4};
        n = d0VarArr;
        com.bumptech.glide.d.E(d0VarArr);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) n.clone();
    }
}
