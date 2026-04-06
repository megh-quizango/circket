package com.instagram.common.viewpoint.core;

import java.util.Collection;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class BG extends AbstractC2536q4<Object> {
    public final /* synthetic */ int A00;

    public BG(final int val$expectedKeys) {
        this.A00 = val$expectedKeys;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2536q4
    public final <K, V> Map<K, Collection<V>> A04() {
        return AbstractC2553qN.A00(this.A00);
    }
}
