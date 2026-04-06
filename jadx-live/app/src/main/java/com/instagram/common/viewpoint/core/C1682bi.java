package com.instagram.common.viewpoint.core;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1682bi extends FrameLayout {
    public static String[] A08 = {"Q8PK8a4jCXFMgXydViX", "2t", "0mtDJDWqZSrfiocTEOLDLA", "JwyFxt7bdt7eCUIm0ln", "fPboxvDBMmOISakSS", "MBnzPw5d2FxZEvBrnzM1TlMBrMh4WSuO", "jLpHRmCuYtO7UfmYbZzhe3ed5a74x24O", "3APcS373YHqcuLzV9G"};
    public AbstractC1525Yb A00;
    public Z3 A01;
    public final AbstractC2155jd A02;
    public final C1990gi A03;
    public final InterfaceC1531Yh A04;
    public final InterfaceC1681bh A05;
    public final C1027Ek A06;
    public final List<View> A07;

    public C1682bi(C1707c7 c1707c7, AbstractC2155jd abstractC2155jd, C1027Ek c1027Ek, DZ dz, AbstractC1653bF abstractC1653bF, InterfaceC1531Yh interfaceC1531Yh, InterfaceC1681bh interfaceC1681bh) {
        this(c1707c7, abstractC2155jd, c1027Ek, interfaceC1531Yh, interfaceC1681bh, dz, abstractC1653bF);
    }

    public C1682bi(C1707c7 c1707c7, AbstractC2155jd abstractC2155jd, C1027Ek c1027Ek, InterfaceC1531Yh interfaceC1531Yh, InterfaceC1681bh interfaceC1681bh, View... viewArr) {
        this(c1707c7.A06(), c1707c7.A0B(), abstractC2155jd, c1027Ek, interfaceC1531Yh, interfaceC1681bh, viewArr);
    }

    public C1682bi(C1990gi c1990gi, AbstractC1525Yb abstractC1525Yb, AbstractC2155jd abstractC2155jd, C1027Ek c1027Ek, InterfaceC1531Yh interfaceC1531Yh, InterfaceC1681bh interfaceC1681bh, View... viewArr) {
        super(c1990gi);
        this.A07 = new ArrayList();
        this.A03 = c1990gi;
        this.A00 = abstractC1525Yb;
        this.A02 = abstractC2155jd;
        for (View view : viewArr) {
            if (view != null) {
                this.A07.add(view);
            }
        }
        this.A04 = interfaceC1531Yh;
        this.A06 = c1027Ek;
        this.A05 = interfaceC1681bh;
        A04();
    }

    private void A04() {
        String strA06;
        RewardData rewardDataA0s = this.A02.A0s();
        if (rewardDataA0s == null) {
            strA06 = this.A02.A2B().A05();
        } else {
            strA06 = this.A02.A2B().A06(rewardDataA0s.getCurrency(), rewardDataA0s.getQuantity());
        }
        this.A01 = new Z3(this.A03, -1, ViewCompat.MEASURED_STATE_MASK, strA06, null, this.A02.A2B().A04(), this.A02.A2B().A03(), YN.A01(YM.REWARD_ICON));
        this.A01.A02.setOnClickListener(new ViewOnClickListenerC1679bf(this));
        this.A01.A01.setOnClickListener(new ViewOnClickListenerC1680bg(this));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A01, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A06 != null) {
            this.A06.A0d(EnumC1869el.A07);
        }
        this.A05.ACt();
        if (!this.A02.A29().A0V()) {
            this.A02.A2H(this.A04);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0024 A[EDGE_INSN: B:23:0x0024->B:8:0x0024 BREAK  A[LOOP:0: B:15:0x004d->B:20:0x0074], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A07(android.view.ViewGroup r8) {
        /*
            r7 = this;
            com.facebook.ads.redexgen.X.Ek r0 = r7.A06
            r3 = 4
            if (r0 == 0) goto L3e
            com.facebook.ads.redexgen.X.Ek r0 = r7.A06
            boolean r0 = r0.A0o()
            if (r0 != 0) goto L3e
            com.facebook.ads.redexgen.X.Ek r6 = r7.A06
            r5 = 11
            r4 = 0
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1682bi.A08
            r0 = 0
            r1 = r2[r0]
            r0 = 3
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L2a
        L24:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L2a:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1682bi.A08
            java.lang.String r1 = "1Ran1dt8ESvXQPCOL"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "wn"
            r0 = 1
            r2[r0] = r1
            r6.A0j(r4, r4, r5)
            com.facebook.ads.redexgen.X.Ek r0 = r7.A06
            com.instagram.common.viewpoint.core.YB.A0O(r0, r3)
        L3e:
            com.facebook.ads.redexgen.X.Yb r0 = r7.A00
            if (r0 == 0) goto L47
            com.facebook.ads.redexgen.X.Yb r0 = r7.A00
            com.instagram.common.viewpoint.core.YB.A0H(r0)
        L47:
            java.util.List<android.view.View> r0 = r7.A07
            java.util.Iterator r5 = r0.iterator()
        L4d:
            boolean r4 = r5.hasNext()
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1682bi.A08
            r0 = 5
            r1 = r2[r0]
            r0 = 6
            r2 = r2[r0]
            r0 = 31
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L66
            goto L24
        L66:
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1682bi.A08
            java.lang.String r1 = "6LHnkwVNW3v3BurcJpp"
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "pBsoAnuzgJgS4JAM4BB"
            r0 = 3
            r2[r0] = r1
            if (r4 == 0) goto L81
            java.lang.Object r0 = r5.next()
            android.view.View r0 = (android.view.View) r0
            r0.clearAnimation()
            com.instagram.common.viewpoint.core.YB.A0O(r0, r3)
            goto L4d
        L81:
            r1 = -1
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r1, r1)
            r8.addView(r7, r0)
            com.facebook.ads.redexgen.X.bh r0 = r7.A05
            r0.AEn()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C1682bi.A07(android.view.ViewGroup):void");
    }
}
