package com.instagram.common.viewpoint.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C07352j extends Q9<C1935fp> implements T4 {
    public C1990gi A00;
    public boolean A01;

    public C07352j(C1935fp c1935fp, C1990gi c1990gi) {
        super(c1935fp);
        this.A00 = c1990gi;
        this.A01 = false;
    }

    private void A00(int i10) {
        if (!this.A01) {
            this.A00.A0F().A3v(i10);
        }
        this.A01 = true;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        C1935fp c1935fpA08 = A08();
        int iIntValue = 0;
        if (c1935fpA08 == null) {
            A00(0);
            return;
        }
        View view = c1935fpA08.A0C;
        AbstractC1934fo abstractC1934fo = (AbstractC1934fo) c1935fpA08.A0E.get();
        int i10 = 1;
        boolean z10 = view == null;
        if (!z10 && abstractC1934fo != null) {
            C1936fq c1936fqA0E = C1935fp.A0E(view, c1935fpA08.A0A, this.A00);
            if (c1936fqA0E.A04()) {
                C1935fp.A05(c1935fpA08);
            } else {
                c1935fpA08.A00 = 0;
            }
            boolean z11 = c1935fpA08.A00 > c1935fpA08.A09;
            boolean wasViewable = c1935fpA08.A05 != null && c1935fpA08.A05.A04();
            if (z11 || !c1936fqA0E.A04()) {
                c1935fpA08.A05 = c1936fqA0E;
            }
            String strValueOf = String.valueOf(c1936fqA0E.A01());
            synchronized (c1935fpA08) {
                if (c1935fpA08.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c1935fpA08.A06.get(strValueOf)).intValue();
                }
                c1935fpA08.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z11 && !wasViewable) {
                this.A01 = true;
                c1935fpA08.A03 = System.currentTimeMillis();
                if (c1935fpA08.A07) {
                    this.A00.A0F().A3w();
                }
                abstractC1934fo.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c1935fpA08.A0F) {
                    return;
                }
            } else if (!z11 && wasViewable) {
                this.A01 = true;
                if (c1935fpA08.A07) {
                    this.A00.A0F().A3S(c1936fqA0E.A02());
                }
                abstractC1934fo.A00();
            } else {
                abstractC1934fo.A02();
                if (!this.A01 && c1935fpA08.A07) {
                    this.A00.A0F().A3u(c1936fqA0E.A02());
                }
                this.A01 = true;
            }
            if (!c1935fpA08.A08 && c1935fpA08.A04 != null) {
                c1935fpA08.A0B.postDelayed(c1935fpA08.A04, c1935fpA08.A02);
                return;
            }
            return;
        }
        if (c1935fpA08.A07) {
            if (!z10) {
                i10 = 2;
            }
            A00(i10);
        }
    }

    @Override // com.instagram.common.viewpoint.core.T4
    public final C1990gi A6m() {
        return this.A00;
    }
}
