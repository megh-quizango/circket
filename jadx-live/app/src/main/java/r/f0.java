package r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f0 f3004j;
    public static final f0 k;
    public static final f0 l;
    public static final /* synthetic */ f0[] m;

    static {
        f0 f0Var = new f0("AUTOMATIC", 0);
        f3004j = f0Var;
        f0 f0Var2 = new f0("HARDWARE", 1);
        k = f0Var2;
        f0 f0Var3 = new f0("SOFTWARE", 2);
        l = f0Var3;
        m = new f0[]{f0Var, f0Var2, f0Var3};
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) m.clone();
    }
}
