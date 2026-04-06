package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import android.view.View;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class ZB implements View.OnClickListener {
    public final /* synthetic */ C1260Nm A00;
    public final /* synthetic */ VI A01;
    public final /* synthetic */ InterfaceC1531Yh A02;
    public final /* synthetic */ ZC A03;
    public final /* synthetic */ String A04;

    public ZB(ZC zc, VI vi, InterfaceC1531Yh interfaceC1531Yh, String str, C1260Nm c1260Nm) {
        this.A03 = zc;
        this.A01 = vi;
        this.A02 = interfaceC1531Yh;
        this.A04 = str;
        this.A00 = c1260Nm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A01.A04(VH.A0A, null);
            if (this.A03.A01.A0O(this.A03.A02.A02(), true)) {
                this.A02.AAo(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                X6.A0O(new X6(), this.A03.A02, XB.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}
