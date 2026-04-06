package m1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final u0 f2628j;
    public static final /* synthetic */ u0[] k;

    static {
        u0 u0Var = new u0("DEFAULT", 0);
        f2628j = u0Var;
        u0 u0Var2 = new u0("UNMETERED_ONLY", 1);
        u0 u0Var3 = new u0("UNMETERED_OR_DAILY", 2);
        u0 u0Var4 = new u0("FAST_IF_RADIO_AWAKE", 3);
        u0 u0Var5 = new u0("NEVER", 4);
        u0 u0Var6 = new u0("UNRECOGNIZED", 5);
        k = new u0[]{u0Var, u0Var2, u0Var3, u0Var4, u0Var5, u0Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, u0Var);
        sparseArray.put(1, u0Var2);
        sparseArray.put(2, u0Var3);
        sparseArray.put(3, u0Var4);
        sparseArray.put(4, u0Var5);
        sparseArray.put(-1, u0Var6);
    }

    public static u0 valueOf(String str) {
        return (u0) Enum.valueOf(u0.class, str);
    }

    public static u0[] values() {
        return (u0[]) k.clone();
    }
}
