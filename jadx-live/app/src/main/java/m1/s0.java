package m1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseArray f2624j;
    public static final /* synthetic */ s0[] k;

    /* JADX INFO: Fake field, exist only in values array */
    s0 EF1;

    static {
        s0 s0Var = new s0("UNKNOWN_MOBILE_SUBTYPE", 0);
        s0 s0Var2 = new s0("GPRS", 1);
        s0 s0Var3 = new s0("EDGE", 2);
        s0 s0Var4 = new s0("UMTS", 3);
        s0 s0Var5 = new s0("CDMA", 4);
        s0 s0Var6 = new s0("EVDO_0", 5);
        s0 s0Var7 = new s0("EVDO_A", 6);
        s0 s0Var8 = new s0("RTT", 7);
        s0 s0Var9 = new s0("HSDPA", 8);
        s0 s0Var10 = new s0("HSUPA", 9);
        s0 s0Var11 = new s0("HSPA", 10);
        s0 s0Var12 = new s0("IDEN", 11);
        s0 s0Var13 = new s0("EVDO_B", 12);
        s0 s0Var14 = new s0("LTE", 13);
        s0 s0Var15 = new s0("EHRPD", 14);
        s0 s0Var16 = new s0("HSPAP", 15);
        s0 s0Var17 = new s0("GSM", 16);
        s0 s0Var18 = new s0("TD_SCDMA", 17);
        s0 s0Var19 = new s0("IWLAN", 18);
        s0 s0Var20 = new s0("LTE_CA", 19);
        k = new s0[]{s0Var, s0Var2, s0Var3, s0Var4, s0Var5, s0Var6, s0Var7, s0Var8, s0Var9, s0Var10, s0Var11, s0Var12, s0Var13, s0Var14, s0Var15, s0Var16, s0Var17, s0Var18, s0Var19, s0Var20, new s0("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        f2624j = sparseArray;
        sparseArray.put(0, s0Var);
        sparseArray.put(1, s0Var2);
        sparseArray.put(2, s0Var3);
        sparseArray.put(3, s0Var4);
        sparseArray.put(4, s0Var5);
        sparseArray.put(5, s0Var6);
        sparseArray.put(6, s0Var7);
        sparseArray.put(7, s0Var8);
        sparseArray.put(8, s0Var9);
        sparseArray.put(9, s0Var10);
        sparseArray.put(10, s0Var11);
        sparseArray.put(11, s0Var12);
        sparseArray.put(12, s0Var13);
        sparseArray.put(13, s0Var14);
        sparseArray.put(14, s0Var15);
        sparseArray.put(15, s0Var16);
        sparseArray.put(16, s0Var17);
        sparseArray.put(17, s0Var18);
        sparseArray.put(18, s0Var19);
        sparseArray.put(19, s0Var20);
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) k.clone();
    }
}
