package va;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 {
    public static final j0 l;
    public static final j0 m;
    public static final j0 n;
    public static final j0 o;
    public static final /* synthetic */ j0[] p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ l9.b f3924q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final char f3925j;
    public final char k;

    static {
        j0 j0Var = new j0("OBJ", 0, '{', '}');
        l = j0Var;
        j0 j0Var2 = new j0("LIST", 1, '[', ']');
        m = j0Var2;
        j0 j0Var3 = new j0("MAP", 2, '{', '}');
        n = j0Var3;
        j0 j0Var4 = new j0("POLY_OBJ", 3, '[', ']');
        o = j0Var4;
        j0[] j0VarArr = {j0Var, j0Var2, j0Var3, j0Var4};
        p = j0VarArr;
        f3924q = com.bumptech.glide.d.E(j0VarArr);
    }

    public j0(String str, int i10, char c, char c10) {
        this.f3925j = c;
        this.k = c10;
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) p.clone();
    }
}
