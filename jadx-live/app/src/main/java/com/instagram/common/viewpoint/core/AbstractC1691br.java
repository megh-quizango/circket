package com.instagram.common.viewpoint.core;

import android.view.View;
import android.view.ViewGroup;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.br, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1691br {
    public static final int A00 = YB.A00();

    public static void A00(C1990gi c1990gi, ViewGroup viewGroup, String str) {
        new LM(viewGroup, c1990gi).A07(str);
        View view = new View(c1990gi);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        YB.A0U(view, c1990gi);
        viewGroup.addView(view, 0);
    }
}
