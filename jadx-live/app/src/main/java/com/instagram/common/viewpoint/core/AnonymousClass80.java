package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import androidx.compose.material3.MenuKt;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.80, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public final class AnonymousClass80 implements InterfaceC2186k8 {
    public static byte[] A09;
    public static String[] A0A = {"0TFgGHCmbDEnT", "P3BoNX3HbYs3p91Xznd9cH02Ego1LEzw", "OWrFl7C0gkEmqIZvATANnxtRvMpHSetZ", "XjLJU23F7IQ7TgYJbWjoa78", "8eUGin29aZrVydG4hLQZ04ng176drDiv", "tE42BGb8ExLW22Y3fw0IicKZ4ID1w2IZ", "N0c3cK9W7W98ikBdYu66t8J", "EarR2SOYmotvRVJvY11PbnGgxllwGrNq"};
    public N9 A01;
    public NA A02;
    public C2162jk A03;
    public C2160ji A04;
    public AnonymousClass76 A05;
    public Z1 A06;
    public Z2 A07;
    public final String A08 = UUID.randomUUID().toString();
    public long A00 = -1;

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-81, -64, -11, -19, -20, -15, -3, -11, -25, -6, -19, -21, -4, -23, -10, -17, -12, -19};
    }

    static {
        A04();
    }

    private void A05(AnonymousClass76 anonymousClass76, C2160ji c2160ji, C1396Sx c1396Sx, N9 n92, Z2 z22) {
        String strA7O = c2160ji.A7O();
        if (!TextUtils.isEmpty(strA7O)) {
            c1396Sx.A0e(new VI(strA7O, anonymousClass76.A0A()));
        }
        C1452Vb c1452VbA0I = c2160ji.A0I();
        String[] strArr = A0A;
        String clientToken = strArr[3];
        if (clientToken.length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[3] = "l0iKT0z7S0YTo68xxrsf1qJ";
        strArr2[6] = "FTb7Q8n5ne47CtPUjUxYv1n";
        if (c1452VbA0I != null) {
            C1394Sv c1394Sv = new C1394Sv(c2160ji.A0I().getUrl(), c2160ji.A0I().getHeight(), c2160ji.A0I().getWidth(), c2160ji.A0b(), A03(2, 16, MenuKt.InTransitionDuration));
            c1394Sv.A01 = new T3(false, -1, -1);
            c1396Sx.A0W();
            c1396Sx.A0c(c1394Sv);
        }
        if (c2160ji.A0H() != null) {
            c1396Sx.A0c(new C1394Sv(c2160ji.A0H().getUrl(), c2160ji.A0H().getHeight(), c2160ji.A0H().getWidth(), c2160ji.A0b(), A03(2, 16, MenuKt.InTransitionDuration)));
        }
        String strA0e = c2160ji.A0e();
        if (strA0e != null && !TextUtils.isEmpty(strA0e)) {
            c1396Sx.A0b(new C1392St(strA0e, c2160ji.A0b(), A03(2, 16, MenuKt.InTransitionDuration), c2160ji.A0D()));
        }
        AbstractC2155jd abstractC2155jdA0F = c2160ji.A0F();
        String strA03 = A03(2, 16, MenuKt.InTransitionDuration);
        if (abstractC2155jdA0F != null) {
            O0.A00(c2160ji.A0F(), c1396Sx, strA03);
        }
        C2174jw c2174jw = new C2174jw(this, z22, n92, anonymousClass76);
        String clientToken2 = c2160ji.A0b();
        c1396Sx.A0X(c2174jw, new C1389Sq(clientToken2, strA03));
    }

    @Override // com.instagram.common.viewpoint.core.N1
    public final String A7O() {
        if (this.A04 == null) {
            return null;
        }
        return this.A04.A7O();
    }

    @Override // com.instagram.common.viewpoint.core.N1
    public final AdPlacementType A8k() {
        return AdPlacementType.MEDIUM_RECTANGLE;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2186k8
    public final void AAt(AnonymousClass76 anonymousClass76, VA va2, EnumC1464Vp enumC1464Vp, N9 n92, JSONObject jSONObject, C1422Tx c1422Tx) {
        anonymousClass76.A0F().A4N();
        this.A05 = anonymousClass76;
        this.A01 = n92;
        C1396Sx c1396Sx = new C1396Sx(anonymousClass76);
        this.A00 = System.currentTimeMillis();
        C2160ji c2160jiA00 = NI.A00(anonymousClass76, jSONObject, AbstractC1501Xd.A02(jSONObject, A03(0, 2, 60)));
        this.A04 = c2160jiA00;
        if (!AbstractC1246Mx.A06(anonymousClass76, c2160jiA00, va2)) {
            Z1 adViewListener = new C2176jy(this, anonymousClass76);
            this.A06 = adViewListener;
            Z2 z22 = new Z2(anonymousClass76, va2, c1396Sx, new WeakReference(adViewListener), c1422Tx.A04(), c1422Tx.A07(), c1422Tx.A08(), c1422Tx.A09(), c2160jiA00, this.A08);
            this.A07 = z22;
            this.A03 = new C2162jk(anonymousClass76, new C2175jx(this, anonymousClass76, n92), z22.getViewabilityChecker(), va2, c2160jiA00);
            A05(anonymousClass76, c2160jiA00, c1396Sx, n92, z22);
            this.A02 = new NA(anonymousClass76, this.A08, this, n92);
            this.A02.A02();
            return;
        }
        anonymousClass76.A0F().A52();
        n92.AEN(this, C1462Vm.A00(AdErrorType.NO_FILL));
    }

    @Override // com.instagram.common.viewpoint.core.N1
    public final boolean AKL() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.N1
    public final void onDestroy() {
        if (this.A05 != null) {
            InterfaceC2217kf interfaceC2217kfA0F = this.A05.A0F();
            String[] strArr = A0A;
            if (strArr[1].charAt(24) == strArr[4].charAt(24)) {
                throw new RuntimeException();
            }
            A0A[7] = "tMGyCfr9ucO4oWdztKDfdPlDfRrhkMp8";
            interfaceC2217kfA0F.A4L(this.A07 != null);
        }
        if (this.A07 != null) {
            this.A07.A0I();
            this.A07 = null;
            this.A06 = null;
        }
        NA na2 = this.A02;
        if (A0A[0].length() == 16) {
            throw new RuntimeException();
        }
        A0A[7] = "5ZoCIskAsYlLTmabnaeKVzywNB4LbbVC";
        if (na2 != null) {
            this.A02.A03();
        }
    }
}
