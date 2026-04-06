package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.view.animation.Animation;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class AnimationAnimationListenerC1544Yu implements Animation.AnimationListener {
    public final /* synthetic */ C1352Re A00;
    public final /* synthetic */ PJ A01;
    public final /* synthetic */ PJ A02;

    public AnimationAnimationListenerC1544Yu(PJ pj, PJ pj2, C1352Re c1352Re) {
        this.A01 = pj;
        this.A02 = pj2;
        this.A00 = c1352Re;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A01.A06 = false;
        YB.A0H(this.A02);
        new Handler().postDelayed(new PQ(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
