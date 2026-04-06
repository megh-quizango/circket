package com.instagram.common.viewpoint.core;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class KU extends AbstractC1703c3 implements XQ {
    public static byte[] A05;
    public static final int A06;
    public final AbstractC2155jd A00;
    public final XS A01;
    public final InterfaceC1531Yh A02;
    public final C1730cU A03;
    public final C1827e4 A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{38, 42, 30, 36, 34};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public KU(C1707c7 c1707c7, boolean z10) {
        int id;
        int iA01;
        super(c1707c7, z10);
        this.A02 = c1707c7.A0C();
        this.A00 = c1707c7.A05();
        this.A03 = new C1730cU(c1707c7.A06(), c1707c7.A02());
        this.A03.A01(getTitleDescContainer(), z10);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC1703c3.A08, AbstractC1703c3.A08, AbstractC1703c3.A08, AbstractC1703c3.A08);
        getCtaButton().setLayoutParams(layoutParams);
        if (c1707c7.A0H()) {
            this.A04 = new C1827e4(c1707c7.A06());
            this.A04.setPageDetails(c1707c7.A05().A2C());
            YB.A0G(1007, this.A04);
            RelativeLayout.LayoutParams pageDetailsParams = new RelativeLayout.LayoutParams(-2, -2);
            pageDetailsParams.addRule(2, getCtaButton().getId());
            pageDetailsParams.setMargins(AbstractC1703c3.A08, AbstractC1703c3.A08 - (AbstractC1703c3.A08 / 2), AbstractC1703c3.A08, 0);
            this.A04.setLayoutParams(pageDetailsParams);
            id = this.A04.getId();
            iA01 = c1707c7.A01() - (AbstractC1703c3.A08 / 2);
        } else {
            id = getCtaButton().getId();
            iA01 = c1707c7.A01();
            this.A04 = null;
        }
        FrameLayout insideContainerLayout = new FrameLayout(c1707c7.A06());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(2, id);
        layoutParams2.setMargins(0, iA01, 0, 0);
        insideContainerLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(AbstractC1703c3.A08, 0, AbstractC1703c3.A08, 0);
        insideContainerLayout.addView(this.A03, layoutParams3);
        addView(insideContainerLayout);
        if (this.A04 != null) {
            addView(this.A04);
        }
        addView(getCtaButton());
        getCtaButton().A0F(c1707c7.A05(), c1707c7.A0B());
        View viewA02 = c1707c7.A02();
        this.A01 = XS.A00(c1707c7.A06(), this.A00, this);
        XR xrA02 = this.A01.A02(this.A00);
        c1707c7.A06().A0H().A00(xrA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A01);
        if (viewA02 != null && xrA02.A00) {
            viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.cD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A1Q(view);
                }
            });
        } else if (viewA02 != null && C1440Up.A1J(getAdContextWrapper())) {
            AbstractC1650bC.A00(viewA02, C1440Up.A1K(getAdContextWrapper()), new ViewOnClickListenerC1714cE(this));
        }
        if (C1440Up.A17(c1707c7.A06())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c1707c7.A0B() != null) {
                c1707c7.A0B().setCTAClickListener(getCtaButton());
            }
        }
        if (this.A04 != null && C1440Up.A18(c1707c7.A06())) {
            this.A04.setOnClickListener(getCtaButton());
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1703c3
    public final boolean A0A() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1703c3
    public final boolean A0B() {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1703c3
    public final void A1C() {
        super.A1C();
        this.A01.A03();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1703c3
    public final void A1H(NR nr, String str, double d, Bundle bundle) {
        super.A1H(nr, str, d, bundle);
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            int mediaHeight = (int) (((double) (A06 - (AbstractC1703c3.A08 * 2))) / d);
            this.A03.A00(mediaHeight);
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1703c3
    public final boolean A1O() {
        return false;
    }

    public final /* synthetic */ void A1Q(View view) {
        getCtaButton().A0E(A00(0, 5, 103));
    }
}
