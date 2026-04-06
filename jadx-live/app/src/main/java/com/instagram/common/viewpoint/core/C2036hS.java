package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2036hS implements InterfaceC1531Yh {
    public static String[] A01 = {"8tOzOPKLz5DDIwqC88XBXxH90bmVDotF", "YCktuRbEMhZaz9U821mncTHWO05lwCqY", "Eq7g3criU65KDBPK", "XEHycrxPk7FQv1FkL381pmPNBNbKujpl", "niYnM4G6gzmxtC7fq", "sRQOtQAi", "8G5qrnHnaOtx52JqPPi", "6arHmIfqlBfM2iqNpfy3RxuQJelIt1eI"};
    public final WeakReference<C1352Re> A00;

    public C2036hS(C1352Re c1352Re) {
        this.A00 = new WeakReference<>(c1352Re);
    }

    private void A00(C1352Re c1352Re) {
        C1838eF c1838eFA07 = c1352Re.A07();
        if (c1838eFA07 != null && c1352Re.A04() != null) {
            c1352Re.A04().bringChildToFront(c1838eFA07);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void A44(View view, int i10, RelativeLayout.LayoutParams layoutParams) {
        C1352Re c1352Re = this.A00.get();
        if (c1352Re != null && c1352Re.A04() != null) {
            c1352Re.A04().addView(view, i10, layoutParams);
            A00(c1352Re);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void A45(View view, RelativeLayout.LayoutParams layoutParams) {
        C1352Re c1352Re = this.A00.get();
        if (c1352Re != null && c1352Re.A04() != null) {
            c1352Re.A04().addView(view, layoutParams);
            A00(c1352Re);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void A4j(String str) {
        if (this.A00.get() != null) {
            this.A00.get().A0C(str);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void A4k(String str, UL ul) {
        if (this.A00.get() != null) {
            this.A00.get().A0E(str, ul);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void AAo(String str, C1260Nm c1260Nm) {
        if (this.A00.get() != null) {
            WeakReference<C1352Re> weakReference = this.A00;
            if (A01[4].length() == 0) {
                throw new RuntimeException();
            }
            A01[2] = "IO1gKUYJJG6YtU6JnI8y";
            weakReference.get().A0D(str, c1260Nm);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public void ADJ(int i10) {
        C1352Re activityApi = this.A00.get();
        if (activityApi != null) {
            activityApi.finish(i10);
        }
    }
}
