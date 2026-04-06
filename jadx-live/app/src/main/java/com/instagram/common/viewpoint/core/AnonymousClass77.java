package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.77, reason: invalid class name */
/* JADX INFO: loaded from: assets.dex */
public final class AnonymousClass77 extends C2036hS {
    public AnonymousClass77(C1352Re c1352Re) {
        super(c1352Re);
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final /* bridge */ /* synthetic */ void A44(View view, int i10, RelativeLayout.LayoutParams layoutParams) {
        super.A44(view, i10, layoutParams);
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final /* bridge */ /* synthetic */ void A45(View view, RelativeLayout.LayoutParams layoutParams) {
        super.A45(view, layoutParams);
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final void A4j(String str) {
        super.A4j(str);
        if (this.A00.get() == null) {
            return;
        }
        String strA03 = EnumC1883ez.A08.A03();
        String rewardedVideoError = EnumC1883ez.A09.A03();
        if (str.equals(strA03)) {
            this.A00.get().finish(11);
        } else if (str.equals(rewardedVideoError)) {
            this.A00.get().finish(12);
        }
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final /* bridge */ /* synthetic */ void A4k(String str, UL ul) {
        super.A4k(str, ul);
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final /* bridge */ /* synthetic */ void AAo(String str, C1260Nm c1260Nm) {
        super.AAo(str, c1260Nm);
    }

    @Override // com.instagram.common.viewpoint.core.C2036hS, com.instagram.common.viewpoint.core.InterfaceC1531Yh
    public final /* bridge */ /* synthetic */ void ADJ(int i10) {
        super.ADJ(i10);
    }
}
