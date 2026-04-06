package ha;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c1 f2244j;
    public static final c1 k;
    public static final c1 l;
    public static final /* synthetic */ c1[] m;

    static {
        c1 c1Var = new c1("START", 0);
        f2244j = c1Var;
        c1 c1Var2 = new c1("STOP", 1);
        k = c1Var2;
        c1 c1Var3 = new c1("STOP_AND_RESET_REPLAY_CACHE", 2);
        l = c1Var3;
        c1[] c1VarArr = {c1Var, c1Var2, c1Var3};
        m = c1VarArr;
        com.bumptech.glide.d.E(c1VarArr);
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) m.clone();
    }
}
