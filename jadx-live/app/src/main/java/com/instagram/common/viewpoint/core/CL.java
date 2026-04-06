package com.instagram.common.viewpoint.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class CL implements InterfaceC1984gc {
    public final C0968Cb A00;
    public final EnumC1989gh A01;

    public CL(C0968Cb c0968Cb, EnumC1989gh enumC1989gh) {
        this.A00 = c0968Cb;
        this.A01 = enumC1989gh;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1984gc
    public void A4D(Map<InterfaceC1966gK, EnumC1989gh> map, Map<SyncModifiableBundle, EnumC1976gU> map2) {
        map.put(this.A00, this.A01);
    }
}
