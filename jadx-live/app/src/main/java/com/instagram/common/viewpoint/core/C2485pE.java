package com.instagram.common.viewpoint.core;

import android.content.Context;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
@Deprecated
public final class C2485pE implements C5Y {
    public final Context A00;
    public final C5Y A01;
    public final InterfaceC08215t A02;

    public C2485pE(Context context, InterfaceC08215t interfaceC08215t, C5Y c5y) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC08215t;
        this.A01 = c5y;
    }

    public C2485pE(Context context, String str, InterfaceC08215t interfaceC08215t) {
        this(context, interfaceC08215t, new AO().A01(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.C5Y
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final AP A5I() {
        AP ap = new AP(this.A00, this.A01.A5I());
        if (this.A02 != null) {
            ap.A43(this.A02);
        }
        return ap;
    }
}
