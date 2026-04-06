package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1845eM {
    public ViewOnClickListenerC1188Kr A00;
    public final NN A01;
    public final NY A02;
    public final C1251Nd A03;
    public final C1260Nm A04;
    public final C1990gi A05;
    public final VI A06;
    public static final int A09 = (int) (XX.A02 * 4.0f);
    public static final int A07 = (int) (XX.A02 * 72.0f);
    public static final int A08 = (int) (XX.A02 * 8.0f);

    public C1845eM(C1990gi c1990gi, VA va2, AbstractC2155jd abstractC2155jd) {
        this.A05 = c1990gi;
        this.A06 = new VI(abstractC2155jd.A2E(), va2);
        this.A01 = abstractC2155jd.A28();
        this.A02 = abstractC2155jd.A29().A0I();
        this.A04 = abstractC2155jd.A2C();
        this.A03 = abstractC2155jd.A29().A0K();
    }

    private View A00(ViewOnClickListenerC1188Kr viewOnClickListenerC1188Kr) {
        C1690bq c1690bq = new C1690bq(this.A05, this.A01.A01(), true, false, false);
        c1690bq.A04(this.A02.A0G(), this.A02.A04(), null, false, true);
        c1690bq.setAlignment(17);
        C1684bk c1684bk = new C1684bk(this.A05);
        YB.A0N(c1684bk, 0);
        c1684bk.setRadius(50);
        new LM(c1684bk, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c1684bk, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c1690bq, layoutParams);
        if (viewOnClickListenerC1188Kr != null) {
            YB.A0J(viewOnClickListenerC1188Kr);
            linearLayout.addView(viewOnClickListenerC1188Kr, layoutParams);
            viewOnClickListenerC1188Kr.setPadding(XV.A0Z, 0, XV.A0Z, 0);
            if (TextUtils.isEmpty(viewOnClickListenerC1188Kr.getText())) {
                YB.A0H(viewOnClickListenerC1188Kr);
            }
        }
        return linearLayout;
    }

    private C7M A01() {
        C7M c7m = new C7M(this.A05);
        c7m.setLayoutManager(new C2060hr(this.A05, 0, false));
        c7m.setAdapter(new FH(this.A05, this.A03.A02(), A09, this.A00));
        return c7m;
    }

    private final EnumC1844eL A02() {
        if (!this.A03.A02().isEmpty()) {
            return EnumC1844eL.A03;
        }
        return EnumC1844eL.A02;
    }

    public final Pair<EnumC1844eL, View> A03(ViewOnClickListenerC1188Kr viewOnClickListenerC1188Kr) {
        View viewA01;
        this.A00 = viewOnClickListenerC1188Kr;
        EnumC1844eL enumC1844eLA02 = A02();
        switch (enumC1844eLA02) {
            case A03:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        VK.A04(viewA01, this.A06, VH.A0S);
        return new Pair<>(enumC1844eLA02, viewA01);
    }
}
