package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class QB extends AbstractRunnableC1477Wc {
    public final /* synthetic */ ViewOnSystemUiVisibilityChangeListenerC1521Xx A00;

    public QB(ViewOnSystemUiVisibilityChangeListenerC1521Xx viewOnSystemUiVisibilityChangeListenerC1521Xx) {
        this.A00 = viewOnSystemUiVisibilityChangeListenerC1521Xx;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        this.A00.A02(false);
    }
}
