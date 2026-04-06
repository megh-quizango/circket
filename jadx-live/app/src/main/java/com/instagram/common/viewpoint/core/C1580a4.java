package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1580a4 extends LinearLayout {
    public final Handler A00;
    public final ImageView A01;
    public final ImageView A02;
    public final C1260Nm A03;
    public final C1280Og A04;
    public final C1990gi A05;
    public final VI A06;
    public final InterfaceC1531Yh A07;
    public final Runnable A08;
    public final String A09;

    public C1580a4(C1990gi c1990gi, AbstractC2155jd abstractC2155jd, VI vi, InterfaceC1531Yh interfaceC1531Yh) {
        super(c1990gi);
        this.A00 = new Handler(Looper.getMainLooper());
        this.A08 = new RunnableC1578a2(this);
        this.A05 = c1990gi;
        this.A09 = abstractC2155jd.A2E();
        this.A03 = abstractC2155jd.A2C();
        this.A07 = interfaceC1531Yh;
        this.A06 = vi;
        this.A04 = AbstractC1281Oh.A00(c1990gi.A02());
        this.A01 = A01(YM.AD_CHOICE_V2_COLLAPSE, 1104);
        addView(this.A01);
        this.A02 = A01(YM.AD_CHOICE_V2_EXPAND, 1105);
        addView(this.A02);
        A07(8);
        setOnClickListener(new ViewOnClickListenerC1579a3(this));
    }

    private final ImageView A01(YM ym, int i10) {
        ImageView imageView = new ImageView(this.A05);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        imageView.setImageBitmap(YN.A01(ym));
        YB.A0G(i10, imageView);
        return imageView;
    }

    public final void A04() {
        this.A00.removeCallbacksAndMessages(null);
    }

    public final void A05() {
        this.A00.removeCallbacks(this.A08);
        A07(8);
    }

    public final void A06() {
        if (this.A06 != null) {
            this.A06.A04(VH.A0A, null);
        }
        if (this.A04.A0O(this.A05.A02(), true)) {
            this.A07.AAo(this.A09, this.A03);
        } else {
            if (TextUtils.isEmpty(this.A03.A00())) {
                return;
            }
            X6.A0O(new X6(), this.A05, XB.A00(this.A03.A00()), this.A09);
        }
    }

    public final void A07(int i10) {
        if (i10 == 0) {
            this.A02.setVisibility(0);
            this.A01.setVisibility(8);
        } else {
            this.A02.setVisibility(8);
            this.A01.setVisibility(0);
        }
    }
}
