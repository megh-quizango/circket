package com.instagram.common.viewpoint.core;

import com.facebook.ads.androidx.media3.common.Timeline;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ew, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1039Ew {
    public InterfaceC1038Ev A00;
    public F6 A01;

    public abstract boolean A0Y();

    public abstract C1040Ex A0b(InterfaceC08697p[] interfaceC08697pArr, C2380nW c2380nW, C2398no c2398no, Timeline timeline) throws AD;

    public abstract void A0c(Object obj);

    public final F6 A00() {
        return (F6) AbstractC07743y.A02(this.A01);
    }

    public final void A01() {
        if (this.A00 != null) {
            this.A00.AGD();
        }
    }

    public final void A02(InterfaceC1038Ev interfaceC1038Ev, F6 f62) {
        this.A00 = interfaceC1038Ev;
        this.A01 = f62;
    }
}
