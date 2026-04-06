package com.instagram.common.viewpoint.core;

import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1269Nv implements XN {
    public static byte[] A01;
    public static String[] A02 = {"RKj", "", "UN15gotjq8", "ajoBiEUEQKFJNLqm", "ifgUnXqkKiJSPGKzKRtyUVwCV1ynqJ", "MgNPOwYKG3krpOkrgoqalUsb7GIlLECG", "4d5pH5OlBXd1RidH0kkNXmSukCNaNWUQ", "ZdfTYbLhRFsUmKvgir0oysIbzYx0fUOP"};
    public final /* synthetic */ NO A00;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-31, -7, -21, -23, -7, -29};
    }

    static {
        A01();
    }

    public C1269Nv(NO no) {
        this.A00 = no;
    }

    public /* synthetic */ C1269Nv(NO no, OV ov) {
        this(no);
    }

    @Override // com.instagram.common.viewpoint.core.XN
    public final void ADS() {
        this.A00.A0g.setToolbarActionMessage(A00(0, 0, 19));
        this.A00.A0I();
        if (this.A00.A0d) {
            boolean zA0X = this.A00.A0X();
            String[] strArr = A02;
            if (strArr[5].charAt(0) == strArr[7].charAt(0)) {
                throw new RuntimeException();
            }
            A02[4] = "QDC88FCswtzFK8CArK72WEL9jXMBl5";
            if (zA0X) {
                this.A00.A0g.setToolbarActionMode(1);
                return;
            }
        }
        this.A00.A0g.setToolbarActionMode(0);
    }

    @Override // com.instagram.common.viewpoint.core.XN
    public final void AFV(float f) {
        float fA04;
        this.A00.A0Q((int) f);
        if (this.A00.A0e) {
            if (this.A00.A0J) {
                AbstractC2155jd abstractC2155jd = this.A00.A0O;
                if (A02[6].charAt(27) != 'a') {
                    throw new RuntimeException();
                }
                A02[4] = "3MuDy2E798EtOoHK0e0a3SiH1QgAy5";
                fA04 = 1.0f - (f / abstractC2155jd.A29().A0H().A03());
                if (this.A00.A0M || fA04 < 1.0f) {
                    this.A00.A0M = false;
                    this.A00.A0g.setToolbarActionMessage(this.A00.A0O.A2D().A06().replace(A00(0, 6, 117), String.valueOf((int) f)));
                } else {
                    this.A00.A0M = true;
                    AbstractC1525Yb abstractC1525Yb = this.A00.A0g;
                    String strA00 = A00(0, 0, 19);
                    if (A02[3].length() != 16) {
                        abstractC1525Yb.setToolbarActionMessage(strA00);
                    } else {
                        String[] strArr = A02;
                        strArr[5] = "wpbUz5ctYXHuYyRf6fVCU3uRzsMt7dE8";
                        strArr[7] = "BBfRd69Z77LUH69GeqVAIKhho7h2fuMA";
                        abstractC1525Yb.setToolbarActionMessage(strA00);
                    }
                }
            } else {
                fA04 = 1.0f - (f / this.A00.A0O.A29().A0H().A04());
            }
            this.A00.A0g.setProgress(100.0f * fA04);
            float fA03 = this.A00.A0O.A29().A0H().A03() - f;
            float percentageOfReward = this.A00.A0O.A29().A0H().A04();
            boolean z10 = fA03 >= percentageOfReward;
            if (!this.A00.A0M && z10) {
                this.A00.A0g.setToolbarActionMode(1);
                return;
            }
            return;
        }
        this.A00.A0g.setProgress(100.0f * (1.0f - (f / this.A00.A0P.A0C())));
    }
}
