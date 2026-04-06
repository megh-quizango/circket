package com.instagram.common.viewpoint.core;

import com.instagram.common.viewpoint.core.UL;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class UN<T extends UL> {
    public abstract Class<T> A01();

    public abstract void A03(T t2);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.UN != com.facebook.ads.internal.events.EventSubscriber<T extends com.facebook.ads.redexgen.X.UL> */
    public final boolean A00(T event) {
        return true;
    }
}
