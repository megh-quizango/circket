package com.instagram.common.viewpoint.core;

import android.R;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class PQ extends AbstractRunnableC1477Wc {
    public final /* synthetic */ AnimationAnimationListenerC1544Yu A00;

    public PQ(AnimationAnimationListenerC1544Yu animationAnimationListenerC1544Yu) {
        this.A00 = animationAnimationListenerC1544Yu;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A00.A00.finish(3);
        this.A00.A00.A05().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
