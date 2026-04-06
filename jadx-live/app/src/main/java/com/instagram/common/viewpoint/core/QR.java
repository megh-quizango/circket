package com.instagram.common.viewpoint.core;

import java.util.ArrayList;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class QR implements Runnable {
    public final /* synthetic */ C7P A00;
    public final /* synthetic */ ArrayList A01;

    public QR(C7P c7p, ArrayList arrayList) {
        this.A00 = c7p;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C1323Qa c1323Qa : this.A01) {
            this.A00.A0e(c1323Qa.A04, c1323Qa.A00, c1323Qa.A01, c1323Qa.A02, c1323Qa.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}
