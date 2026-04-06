package com.instagram.common.viewpoint.core;

import android.view.View;
import android.view.WindowInsets;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0n, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public class C0n extends C0q {
    @Override // com.instagram.common.viewpoint.core.C1306Pg
    public final C1321Py A07(View view, C1321Py c1321Py) {
        WindowInsets result = (WindowInsets) C1321Py.A01(c1321Py);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C1321Py.A00(result);
    }

    @Override // com.instagram.common.viewpoint.core.C1306Pg
    public final C1321Py A08(View view, C1321Py c1321Py) {
        WindowInsets result = (WindowInsets) C1321Py.A01(c1321Py);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C1321Py.A00(result);
    }

    @Override // com.instagram.common.viewpoint.core.C1306Pg
    public final void A0A(View view) {
        view.stopNestedScroll();
    }

    @Override // com.instagram.common.viewpoint.core.C1306Pg
    public final void A0E(View view, PR pr) {
        if (pr == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC1305Pf(this, pr));
        }
    }
}
