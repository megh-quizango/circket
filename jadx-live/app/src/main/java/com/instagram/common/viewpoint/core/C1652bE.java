package com.instagram.common.viewpoint.core;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1652bE implements InterfaceC1217Lu {
    public static byte[] A01;
    public final T8 A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-93, -73, -56, -82, -118, -71, -78, -78, -87, -80, -87, -40, -47, -47, -56, -49, -99, -125, -39, -24, -2, -52, -3, -20, -11, -5, -26, -117, -102, -109, -109, -118, -111, -68, -53, -60, -60, -69, -62, -75, -62, -59, -67, -67, -69, -70, -58, -43, -50, -50, -59, -52, -65, -52, -49, -57, -57, -55, -50, -57, -65, -51, -49, -60, -59};
    }

    public C1652bE(T8 t82) {
        this.A00 = t82;
    }

    private void A02(int i10, String str, JSONObject jSONObject, boolean z10, int i11) {
        C1403Te c1403Te = new C1403Te(A00(4, 6, 44));
        c1403Te.A07(jSONObject);
        c1403Te.A05(1);
        c1403Te.A09(z10);
        c1403Te.A04(i11);
        try {
            jSONObject.put(A00(33, 13, 62), TX.A0H(this.A00));
        } catch (JSONException unused) {
        }
        try {
            jSONObject.put(A00(46, 19, 72), i11);
        } catch (JSONException unused2) {
        }
        this.A00.A08().ABD(A00(27, 6, 13), i10 + 4000, c1403Te);
        if (this.A00.A05().AAO()) {
            String str2 = A00(10, 8, 75) + str + A00(0, 1, 99) + i10 + A00(1, 3, 118) + jSONObject.toString();
        }
    }

    public static boolean A03(EnumC1219Lw enumC1219Lw) {
        for (EnumC1219Lw enumC1219Lw2 : ZJ.A06) {
            if (enumC1219Lw2.equals(enumC1219Lw)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1217Lu
    public final void ABE(EnumC1219Lw enumC1219Lw, JSONObject jSONObject, int i10) {
        A02(enumC1219Lw.A03(), enumC1219Lw.toString(), jSONObject, A03(enumC1219Lw), i10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1217Lu
    public final void ABs(int i10, JSONObject jSONObject, int i11) {
        A02(i10, A00(18, 9, FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) + i10, jSONObject, false, i11);
    }
}
