package m1;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseArray f2626j;
    public static final /* synthetic */ t0[] k;

    /* JADX INFO: Fake field, exist only in values array */
    t0 EF1;

    static {
        t0 t0Var = new t0("MOBILE", 0);
        t0 t0Var2 = new t0("WIFI", 1);
        t0 t0Var3 = new t0("MOBILE_MMS", 2);
        t0 t0Var4 = new t0("MOBILE_SUPL", 3);
        t0 t0Var5 = new t0("MOBILE_DUN", 4);
        t0 t0Var6 = new t0("MOBILE_HIPRI", 5);
        t0 t0Var7 = new t0("WIMAX", 6);
        t0 t0Var8 = new t0("BLUETOOTH", 7);
        t0 t0Var9 = new t0("DUMMY", 8);
        t0 t0Var10 = new t0("ETHERNET", 9);
        t0 t0Var11 = new t0("MOBILE_FOTA", 10);
        t0 t0Var12 = new t0("MOBILE_IMS", 11);
        t0 t0Var13 = new t0("MOBILE_CBS", 12);
        t0 t0Var14 = new t0("WIFI_P2P", 13);
        t0 t0Var15 = new t0("MOBILE_IA", 14);
        t0 t0Var16 = new t0("MOBILE_EMERGENCY", 15);
        t0 t0Var17 = new t0("PROXY", 16);
        t0 t0Var18 = new t0("VPN", 17);
        t0 t0Var19 = new t0("NONE", 18);
        k = new t0[]{t0Var, t0Var2, t0Var3, t0Var4, t0Var5, t0Var6, t0Var7, t0Var8, t0Var9, t0Var10, t0Var11, t0Var12, t0Var13, t0Var14, t0Var15, t0Var16, t0Var17, t0Var18, t0Var19};
        SparseArray sparseArray = new SparseArray();
        f2626j = sparseArray;
        sparseArray.put(0, t0Var);
        sparseArray.put(1, t0Var2);
        sparseArray.put(2, t0Var3);
        sparseArray.put(3, t0Var4);
        sparseArray.put(4, t0Var5);
        sparseArray.put(5, t0Var6);
        sparseArray.put(6, t0Var7);
        sparseArray.put(7, t0Var8);
        sparseArray.put(8, t0Var9);
        sparseArray.put(9, t0Var10);
        sparseArray.put(10, t0Var11);
        sparseArray.put(11, t0Var12);
        sparseArray.put(12, t0Var13);
        sparseArray.put(13, t0Var14);
        sparseArray.put(14, t0Var15);
        sparseArray.put(15, t0Var16);
        sparseArray.put(16, t0Var17);
        sparseArray.put(17, t0Var18);
        sparseArray.put(-1, t0Var19);
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) k.clone();
    }
}
