package com.instagram.common.viewpoint.core;

import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1650bC {
    public static void A00(View view, boolean z10, View.OnClickListener onClickListener) {
        if (!z10) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z10) {
                return;
            }
            ViewOnClickListenerC1649bB viewOnClickListenerC1649bB = new ViewOnClickListenerC1649bB(onClickListener);
            view.setOnClickListener(viewOnClickListenerC1649bB);
            view.setOnTouchListener(new ViewOnTouchListenerC1648bA(viewOnClickListenerC1649bB));
        }
    }
}
