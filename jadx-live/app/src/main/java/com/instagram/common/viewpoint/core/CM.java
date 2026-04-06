package com.instagram.common.viewpoint.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class CM implements InterfaceC1984gc {
    public final EnumC1976gU A00;
    public final AbstractC07312d A01;

    public CM(AbstractC07312d abstractC07312d, EnumC1976gU enumC1976gU) {
        this.A01 = abstractC07312d;
        this.A00 = enumC1976gU;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1984gc
    public void A4D(Map<InterfaceC1966gK, EnumC1989gh> map, Map<SyncModifiableBundle, EnumC1976gU> map2) {
        map2.put(null, this.A00);
    }
}
