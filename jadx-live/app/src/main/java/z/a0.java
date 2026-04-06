package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a0 f4034j;
    public static final a0 k;
    public static final /* synthetic */ a0[] l;

    static {
        a0 a0Var = new a0("PERCENT", 0);
        f4034j = a0Var;
        a0 a0Var2 = new a0("INDEX", 1);
        k = a0Var2;
        l = new a0[]{a0Var, a0Var2};
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) l.clone();
    }
}
