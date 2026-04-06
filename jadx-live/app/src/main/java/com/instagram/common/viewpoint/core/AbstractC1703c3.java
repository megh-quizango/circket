package com.instagram.common.viewpoint.core;

import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1703c3 extends RelativeLayout {
    public static final int A08 = XV.A0b;
    public static final int A09 = (int) (XX.A02 * 28.0f);
    public static final int A0A = (int) (XX.A02 * 32.0f);
    public C1248Na A00;
    public boolean A01;
    public C1595aJ A02;
    public final C1990gi A03;
    public final VA A04;
    public final ViewOnClickListenerC1188Kr A05;
    public final C1690bq A06;
    public final C1707c7 A07;

    public abstract boolean A1O();

    public AbstractC1703c3(C1707c7 c1707c7, boolean z10) {
        C1248Na c1248NaA00;
        super(c1707c7.A06());
        this.A07 = c1707c7;
        this.A03 = c1707c7.A06();
        this.A04 = c1707c7.A07();
        if (c1707c7.A00() == 1) {
            c1248NaA00 = c1707c7.A05().A28().A01();
        } else {
            c1248NaA00 = c1707c7.A05().A28().A00();
        }
        this.A00 = c1248NaA00;
        this.A01 = z10;
        this.A05 = new ViewOnClickListenerC1188Kr(c1707c7.A06(), c1707c7.A05(), this.A00, c1707c7.A07(), c1707c7.A0C(), c1707c7.A0F(), c1707c7.A0A(), c1707c7.A09());
        this.A05.setRoundedCornersEnabled(A02());
        this.A05.setViewShowsOverMedia(A0A());
        this.A05.setV2Design(A04());
        YB.A0G(1001, this.A05);
        this.A06 = new C1690bq(this.A03, this.A00, this.A01, A03(), A0B());
        YB.A0K(this.A06);
    }

    public final C1595aJ A00(C1990gi c1990gi, AbstractC2155jd abstractC2155jd, VI vi, EnumC1598aM enumC1598aM, InterfaceC1531Yh interfaceC1531Yh) {
        this.A02 = AbstractC1600aO.A01(c1990gi, true, abstractC2155jd, vi, interfaceC1531Yh, enumC1598aM, AbstractC1597aL.A00(abstractC2155jd));
        YB.A0K(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (abstractC2155jd.A2U()) {
            layoutParams.setMargins(XV.A0b, XV.A0r, 0, 0);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else {
            layoutParams.setMargins(XV.A0b, 0, 0, XV.A0b);
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
        this.A02.setLayoutParams(layoutParams);
        return this.A02;
    }

    public final C1599aN A01(C1990gi c1990gi, EnumC1598aM enumC1598aM) {
        C1599aN c1599aNA02 = AbstractC1600aO.A02(c1990gi, enumC1598aM, this.A07.A05());
        YB.A0K(c1599aNA02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(XV.A0b, 0, 0, XV.A0b);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        c1599aNA02.setLayoutParams(layoutParams);
        return c1599aNA02;
    }

    public boolean A02() {
        return true;
    }

    public boolean A03() {
        return true;
    }

    public final boolean A04() {
        if (this.A07.A05().A29().A0H().A07() == null) {
            return this.A07.A05().A1w() || this.A07.A05().A1y();
        }
        return this.A07.A05().A1n();
    }

    public boolean A0A() {
        return true;
    }

    public boolean A0B() {
        return true;
    }

    public EnumC1239Mq A1B(String str) {
        return getCtaButton().A0E(str);
    }

    public void A1C() {
        if (this.A02 != null) {
            this.A02.A0O();
        }
    }

    public void A1D() {
    }

    public void A1E() {
    }

    public void A1F() {
    }

    public void A1G() {
    }

    public void A1H(NR nr, String str, double d, Bundle bundle) {
        this.A06.A04(nr.A0I().A0F(), nr.A0I().A04(), null, false, !A1O() && d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d < 1.0d);
        this.A05.setCta(nr.A0J(), str, new HashMap());
    }

    public void A1I(C4K c4k) {
    }

    public void A1J(E1 e12) {
    }

    public void A1K(C4A c4a, int i10) {
    }

    public void A1L(boolean z10) {
        if (!z10 && this.A02 != null) {
            this.A02.A0P();
        }
    }

    public boolean A1M() {
        return false;
    }

    public boolean A1N() {
        return true;
    }

    public boolean A1P(boolean z10) {
        return false;
    }

    public C1990gi getAdContextWrapper() {
        return this.A03;
    }

    public VA getAdEventManager() {
        return this.A04;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C1248Na getColors() {
        return this.A00;
    }

    public ViewOnClickListenerC1188Kr getCtaButton() {
        return this.A05;
    }

    public C1690bq getTitleDescContainer() {
        return this.A06;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C1248Na c1248NaA00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            c1248NaA00 = this.A07.A05().A28().A01();
        } else {
            c1248NaA00 = this.A07.A05().A28().A00();
        }
        this.A00 = c1248NaA00;
        this.A05.setViewShowsOverMedia(A0A());
        this.A05.setUpButtonColors(this.A00);
        this.A06.A03(this.A00, this.A01);
    }

    public void setAccidentalClickCappingListener(InterfaceC1240Mr interfaceC1240Mr) {
        getCtaButton().getCtaActionHelper().A07(interfaceC1240Mr);
    }

    public void setChainedWatchAndBrowseSkippableStatus(boolean z10) {
    }
}
