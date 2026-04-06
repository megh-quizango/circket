package com.instagram.common.viewpoint.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C07904o extends BroadcastReceiver {
    public final /* synthetic */ C07914p A00;

    public C07904o(C07914p c07914p) {
        this.A00 = c07914p;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iA00 = C07914p.A00(context);
        if (C5C.A02 >= 31 && iA00 == 5) {
            C07884m.A02(context, this.A00);
        } else {
            this.A00.A07(iA00);
        }
    }
}
