package com.instagram.common.viewpoint.core;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class CallableC1391Ss implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C1396Sx A01;

    public CallableC1391Ss(C1396Sx c1396Sx, C1392St c1392St) {
        this.A01 = c1396Sx;
        new Handler(Looper.getMainLooper()).post(new C1993gl(this, c1396Sx, c1392St));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C1392St c1392St) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1921fb c1921fbA06 = C1921fb.A06(this.A01.A04.A02());
        Uri uriA00 = XB.A00(c1392St.A08);
        long jA0S = c1392St.A00;
        if (jA0S == -1) {
            jA0S = C1440Up.A0S(this.A01.A04);
        }
        c1921fbA06.A0I(uriA00, new C1992gk(this, c1392St, jA0S, jCurrentTimeMillis), jA0S);
    }
}
