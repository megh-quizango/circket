package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1704c4 {
    public static String[] A00 = {"e7juOHCMVCS96MucXvvyM5upzpE0CxcL", "6Axk6XM18YFtFlcC0tEdKqjogVlmemrm", "CHYE97fUe", "94l1C", "pvrd7E3JtMrEOvPAC3lcGaqqDdvc2Rnk", "mswd2ljSuB4EOxjza27Iz7krcpdQKmDN", "x2gmwPWroRNX0socjzMaFBH0Y3mBhUE3", "1dJrelJWCcDuEHtNsp3IaM8Oqex3ZZ7a"};

    public static AbstractC1703c3 A00(C1707c7 c1707c7, Bundle bundle, boolean z10) {
        AbstractC1703c3 ku;
        c1707c7.A06().A0H().A00(false);
        NR nrA29 = c1707c7.A05().A29();
        double dA00 = AbstractC1694bu.A00(nrA29);
        boolean isWatchAndBrowse = c1707c7.A05().A29().A0T();
        boolean zA06 = AbstractC1694bu.A06(c1707c7.A00(), c1707c7.A01(), dA00);
        AbstractC1242Mt abstractC1242MtA00 = C1243Mu.A00(c1707c7.A06(), c1707c7.A07(), "", XB.A00(c1707c7.A05().A29().A0J().A05()), new HashMap(), c1707c7.A05().A2A());
        boolean z11 = !TextUtils.isEmpty(nrA29.A0H().A09());
        if (C1440Up.A1z(c1707c7.A06())) {
            C1990gi c1990giA06 = c1707c7.A06();
            String[] strArr = A00;
            if (strArr[4].charAt(27) == strArr[6].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[5] = "oHCvC4ERmXYMU8sW9KKIPv7pnY2wXb01";
            strArr2[7] = "G3HUaMks2xBdg2z9mSbIts1gYwx1OgmU";
            c1990giA06.A0B().AKn(c1707c7.A02(), c1707c7.A05().A2E(), z11);
        }
        if (isWatchAndBrowse && (abstractC1242MtA00 instanceof AnonymousClass84)) {
            ku = A01(c1707c7) ? new C1153Ji(c1707c7) : new KE(c1707c7);
        } else if (z11) {
            ku = new C6H(c1707c7);
        } else {
            if (c1707c7.A05().A1c()) {
                return new C1173Kc(c1707c7);
            }
            if (c1707c7.A05().A1j()) {
                ku = new C6K(c1707c7);
            } else if (C1440Up.A2i(c1707c7.A06())) {
                ku = new C6J(c1707c7, zA06);
            } else if (zA06) {
                ku = new KZ(c1707c7, c1707c7.A00() == 2);
            } else {
                ku = new KU(c1707c7, AbstractC1694bu.A04(dA00));
            }
        }
        if (z10) {
            ku.A1H(nrA29, c1707c7.A05().A2E(), dA00, bundle);
        }
        return ku;
    }

    public static boolean A01(C1707c7 c1707c7) {
        if (!c1707c7.A05().A1y()) {
            boolean zA1c = c1707c7.A05().A1c();
            String[] strArr = A00;
            if (strArr[4].charAt(27) == strArr[6].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[5] = "BfXu055milBajq8QiXDIPY7ZZDWb7rZy";
            strArr2[7] = "zfsTxDhfKJjHYbZVz1DIv6IoDbSXcVhK";
            if (!zA1c) {
                return false;
            }
        }
        return true;
    }
}
