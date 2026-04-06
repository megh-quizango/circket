package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Message;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2491pK implements C4W {
    public Message A00;
    public C2490pJ A01;

    public C2491pK() {
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C2490pJ.A01(this);
    }

    public final C2491pK A01(Message message, C2490pJ c2490pJ) {
        this.A00 = message;
        this.A01 = c2490pJ;
        return this;
    }

    public final void A02() {
        ((Message) AbstractC07743y.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) AbstractC07743y.A01(this.A00));
        A00();
        return success;
    }
}
