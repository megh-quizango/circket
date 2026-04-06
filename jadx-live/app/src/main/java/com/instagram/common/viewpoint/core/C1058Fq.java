package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1058Fq extends RK implements InterfaceC1538Yo {
    public static String[] A08 = {"biNTtjxa0xULALtZEUOcP", "rMVpYr4hwZgX", "y0rebd1hOaNR", "snwXdVXwO66aPvNuuMD2", "jxkMgVVp1g5", "Dcah1JX", "lglxOXHbCZFpcLf1TWQPAMUDis4zLCZx", "n80A5ryznQOlcAJIvKv7FeLq2ck19EHB"};
    public C1254Ng A00;
    public AbstractC1934fo A01;
    public C1935fp A02;
    public C1935fp A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C1990gi A06;
    public final C6M A07;

    public C1058Fq(C6M c6m, SparseBooleanArray sparseBooleanArray, C1935fp c1935fp, int i10, C1990gi c1990gi, C1254Ng c1254Ng) {
        super(c6m);
        this.A06 = c1990gi;
        this.A07 = c6m;
        this.A05 = sparseBooleanArray;
        this.A02 = c1935fp;
        this.A04 = i10;
        this.A00 = c1254Ng;
    }

    private void A05(VA va2, Y2 y22, String str, C1828e5 c1828e5) {
        if (this.A05.get(c1828e5.A02())) {
            return;
        }
        if (this.A03 != null) {
            this.A03.A0V();
            String[] strArr = A08;
            if (strArr[1].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "sEemyGdXpNnP2WRBMWcD";
            strArr2[0] = "kawPFcVLuq3VyedHvbBIc";
            this.A03 = null;
        }
        this.A01 = new C1060Fs(this, str, c1828e5, va2, c1828e5.A04(), y22);
        this.A03 = new C1935fp(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new C1059Fr(this, c1828e5));
    }

    public final void A0p(C1828e5 c1828e5, VA va2, C1396Sx c1396Sx, Y2 y22, String str, int i10, int i11, int i12) {
        int iA02 = c1828e5.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(iA02));
        this.A07.setupNativeCtaExtension(c1828e5);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i10, -2);
        int rightMargin = iA02 == 0 ? i12 : i11;
        if (iA02 < this.A04 - 1) {
            i12 = i11;
        }
        String[] strArr = A08;
        if (strArr[1].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "ng4t5bAKqCWK";
        strArr2[2] = "n9xBZs9SEWUc";
        marginLayoutParams.setMargins(rightMargin, 0, i12, 0);
        String strA08 = c1828e5.A03().A0H().A08();
        String strA09 = c1828e5.A03().A0H().A09();
        this.A07.setIsVideo(!TextUtils.isEmpty(strA09));
        if (this.A07.A1V()) {
            this.A07.setVideoPlaceholderUrl(strA08);
            this.A07.setVideoUrl(c1396Sx.A0T(strA09));
        } else {
            this.A07.setImageUrl(strA08);
        }
        this.A07.setLayoutParams(marginLayoutParams);
        this.A07.setCTAInfo(c1828e5.A03().A0J(), c1828e5.A04());
        this.A07.A1W(c1828e5.A04());
        A05(va2, y22, str, c1828e5);
    }

    public final void A0q(C1935fp c1935fp) {
        this.A02 = c1935fp;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1538Yo
    public final void AJF() {
        this.A07.A1Q();
    }
}
