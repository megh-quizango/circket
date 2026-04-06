package com.instagram.common.viewpoint.core;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1775dD {
    public static String[] A00 = {"M7M7680JiQXMJzeuHBUdBK3CqcsunIE3", "7YJQc0MEUr6fNb1HoLhvfznehf2fNPi1", "fqXve0BGHc", "EJDyhBK8ScH8NN0H4G45MCvGKFSIU6i3", "lE5hsHUrpnTpaSUAUiDOdKdDJm2EXpBt", "fXhWa5fzMs", "jGMjXmbPjJmsUXbAj46daPhZmilD9JtA", "gy7nSuWAyo"};
    public static final Map<String, WeakReference<C1774dC>> A01 = new HashMap();

    public static int A00() {
        Map<String, WeakReference<C1774dC>> map = A01;
        if (A00[4].charAt(3) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "KcOG1rzwVGm5OqslsWQoAqhkYEC7FRij";
        strArr[1] = "Dhj4Lprngz6YVn4AutwbBiUWJOZdaDii";
        return map.size();
    }

    public static C1774dC A01(C1990gi c1990gi, AbstractC2155jd abstractC2155jd, int i10, InterfaceC1772dA interfaceC1772dA) {
        C1774dC c1774dC = new C1774dC(c1990gi, abstractC2155jd, c1990gi.A02().A0A(), i10);
        c1774dC.A0b(interfaceC1772dA);
        c1774dC.A0X();
        A01.put(abstractC2155jd.A1D(), new WeakReference<>(c1774dC));
        return c1774dC;
    }

    public static C1774dC A02(String str) {
        WeakReference<C1774dC> weakReference = A01.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void A03(AbstractC2155jd abstractC2155jd, C1774dC c1774dC) {
        A01.put(abstractC2155jd.A1D(), new WeakReference<>(c1774dC));
    }

    public static void A04(String str) {
        A01.remove(str);
    }
}
