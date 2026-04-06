package m1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k0 f2612j;
    public static final /* synthetic */ k0[] k;

    /* JADX INFO: Fake field, exist only in values array */
    k0 EF0;

    static {
        k0 k0Var = new k0("NOT_SET", 0);
        k0 k0Var2 = new k0("EVENT_OVERRIDE", 1);
        f2612j = k0Var2;
        k = new k0[]{k0Var, k0Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, k0Var);
        sparseArray.put(5, k0Var2);
    }

    public static k0 valueOf(String str) {
        return (k0) Enum.valueOf(k0.class, str);
    }

    public static k0[] values() {
        return (k0[]) k.clone();
    }
}
