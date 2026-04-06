package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C08346g extends AbstractC1290Oq {
    public static String[] A0E = {"vPMRmT88mgqFEke8ATcV4DjUXhfKSOnR", "vcxzG3inNeckkmEQerBRT2lbis8VS7m7", "eUyvpit7R4E8S", "81xoNnBskiL3NHuExK0jouL0xNUbAz24", "9rRUUXnOqMhF40SMgnak6Kzhg0roR6HI", "NGPySEd1uSK0pWi3", "38FqFi34P3eGFZ4PzNWUjtJ56H9UGtdy", "zzAANKTeXLAH5LLCmw3IQOJWh4jGOg5d"};
    public C4L A00;
    public boolean A01;
    public boolean A02;
    public final ViewGroup A03;
    public final C1396Sx A04;
    public final VA A05;
    public final C1027Ek A06;
    public final EA A07;
    public final E8 A08;
    public final C1000Dj A09;
    public final ViewOnClickListenerC0997Dg A0A;
    public final C0996Df A0B;
    public final AbstractC1934fo A0C;
    public final C1935fp A0D;

    public C08346g(C1990gi c1990gi, VA va2, C1396Sx c1396Sx, VI vi, View.OnClickListener onClickListener, AbstractC2155jd abstractC2155jd) {
        super(c1990gi, onClickListener, vi, abstractC2155jd);
        this.A02 = false;
        this.A01 = false;
        this.A07 = new EA() { // from class: com.facebook.ads.redexgen.X.6p
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.instagram.common.viewpoint.core.UN
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C4K c4k) {
                if (C1440Up.A1T(((AbstractC1290Oq) this.A00).A08)) {
                    this.A00.A06.A0e(EnumC1877et.A02, 30);
                }
            }
        };
        this.A08 = new C08426o(this);
        this.A05 = va2;
        this.A04 = c1396Sx;
        this.A0C = A00();
        this.A0D = A07();
        this.A03 = new FrameLayout(c1990gi);
        addView(this.A03, new RelativeLayout.LayoutParams(-1, -1));
        this.A06 = A01(vi);
        this.A0A = A04();
        this.A09 = A03();
        this.A0B = A06(vi);
        YB.A0K(this.A0B);
        A0F();
    }

    private C1289Op A00() {
        return new C1289Op(this);
    }

    private C1027Ek A01(VI vi) {
        C1027Ek c1027Ek = new C1027Ek(super.A08);
        YB.A0K(c1027Ek);
        c1027Ek.setFunnelLoggingHandler(vi);
        c1027Ek.getEventBus().A03(this.A07, this.A08);
        if (C1440Up.A1V(super.A08)) {
            c1027Ek.setVolume(0.0f);
        }
        if (!C1440Up.A1Q(super.A08)) {
            c1027Ek.setOnClickListener(new ViewOnClickListenerC1548Yy(this));
        }
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(c1027Ek, videoLayoutParams);
        return c1027Ek;
    }

    private C1000Dj A03() {
        C1000Dj c1000Dj = new C1000Dj(super.A08);
        c1000Dj.setTextColor(-1);
        YB.A0a(c1000Dj, false, 12);
        c1000Dj.setGravity(17);
        this.A06.A0f(c1000Dj);
        return c1000Dj;
    }

    private ViewOnClickListenerC0997Dg A04() {
        ViewOnClickListenerC0997Dg viewOnClickListenerC0997Dg = new ViewOnClickListenerC0997Dg(super.A08);
        this.A06.A0f(viewOnClickListenerC0997Dg);
        return viewOnClickListenerC0997Dg;
    }

    private C0996Df A06(VI vi) {
        C0996Df c0996Df = new C0996Df(super.A08, vi, true);
        c0996Df.setBackgroundPaintColor(855638016);
        this.A06.A0f(c0996Df);
        return c0996Df;
    }

    private C1935fp A07() {
        return new C1935fp(this, 50, true, new WeakReference(this.A0C), super.A08);
    }

    private void A08() {
        if (getVisibility() == 0 && this.A01 && hasWindowFocus()) {
            this.A0D.A0U();
            return;
        }
        if (super.A05 != null) {
            super.A05.A0P();
        }
        this.A0D.A0V();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public final void A0D() {
        this.A0D.A0V();
        this.A06.getEventBus().A04(this.A07, this.A08);
        this.A06.A0W();
        if (super.A05 != null) {
            super.A05.A0O();
        }
        YB.A0J(this.A06);
        if (this.A00 != null) {
            C4L c4l = this.A00;
            if (A0E[1].charAt(6) != 'i') {
                throw new RuntimeException();
            }
            A0E[6] = "QSSPJpdXUUt8XbGqouva3DO5ILergMU2";
            c4l.A0p();
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public final void A0E() {
        super.A0E();
        this.A0B.A09();
        this.A02 = true;
        this.A0D.A0U();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public final void A0F() {
        super.A0F();
        if (C1440Up.A1W(super.A08)) {
            YB.A0J(this.A0A);
            this.A0A.setLayoutParams(A0C(true, false));
            addView(this.A0A);
        }
        if (C1440Up.A1S(super.A08)) {
            YB.A0J(this.A09);
            this.A09.setLayoutParams(A0C(true, true));
            addView(this.A09);
        }
        if (C1440Up.A1U(super.A08)) {
            YB.A0J(this.A0B);
            this.A0B.setLayoutParams(A0C(false, false));
            addView(this.A0B);
        }
        C1581a5 c1581a5 = super.A04;
        if (A0E[6].charAt(23) != '5') {
            throw new RuntimeException();
        }
        String[] strArr = A0E;
        strArr[5] = "QWCSfSUWuFerXIpv";
        strArr[2] = "7tLHnRgEmKXMN";
        if (c1581a5 != null) {
            YB.A0J(super.A04);
            if (C1440Up.A1U(super.A08)) {
                super.A04.setLayoutParams(AbstractC1290Oq.A0A(this.A0B));
            } else {
                super.A04.setLayoutParams(AbstractC1290Oq.A0A(null));
            }
            addView(super.A04);
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public final boolean A0G() {
        return this.A06.A0l();
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public final boolean A0H() {
        if (getMeasuredWidth() <= 0 || this.A06.getMeasuredWidth() <= 0) {
            return true;
        }
        int measuredWidth = (int) (((double) (getMeasuredWidth() - this.A06.getMeasuredWidth())) / 2.0d);
        int i10 = AbstractC1290Oq.A0D;
        int widthGap = AbstractC1290Oq.A0C;
        return measuredWidth > i10 + (widthGap * 2);
    }

    public final C08346g A0I(String str, String str2, String str3, String str4, String str5) {
        this.A06.setVideoURI(this.A04.A0T(str2));
        this.A00 = new C4L(super.A08, this.A05, this.A06, str);
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            new LM(this.A03, super.A08).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C1288Oo(this)).A07(str3);
        }
        if (str5 != null) {
            this.A0A.setPlayAccessibilityLabel(str4);
        }
        if (str5 != null) {
            this.A0A.setPauseAccessibilityLabel(str5);
        }
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1290Oq
    public int getMediaViewId() {
        return this.A06.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A01 = true;
        A08();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A01 = false;
        A08();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        A08();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        A08();
    }
}
