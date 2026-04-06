package com.instagram.common.viewpoint.core;

import android.view.animation.Animation;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class AnimationAnimationListenerC1536Ym implements Animation.AnimationListener {
    public final /* synthetic */ ViewOnClickListenerC08516x A00;

    public AnimationAnimationListenerC1536Ym(ViewOnClickListenerC08516x viewOnClickListenerC08516x) {
        this.A00 = viewOnClickListenerC08516x;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ((PZ) this.A00).A08.finish(16);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
