package com.instagram.common.viewpoint.core;

import android.view.animation.Animation;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class AnimationAnimationListenerC1535Yl implements Animation.AnimationListener {
    public final /* synthetic */ ViewOnClickListenerC08516x A00;

    public AnimationAnimationListenerC1535Yl(ViewOnClickListenerC08516x viewOnClickListenerC08516x) {
        this.A00 = viewOnClickListenerC08516x;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.A00.A06();
        if (this.A00.A04 > 0) {
            this.A00.A05.postDelayed(this.A00.A07, this.A00.A04);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
