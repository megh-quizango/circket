package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C0927Aj implements InterfaceC2598rM {
    public final C2592rF A00;

    public C0927Aj(C2592rF c2592rF) {
        this.A00 = c2592rF;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2598rM
    public final void onStart() {
        this.A00.A0G();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2598rM
    public final void onStop() {
        this.A00.A0F();
    }
}
