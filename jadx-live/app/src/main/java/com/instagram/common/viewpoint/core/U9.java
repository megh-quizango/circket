package com.instagram.common.viewpoint.core;

import java.util.concurrent.Callable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class U9 implements Callable<Boolean> {
    public final /* synthetic */ C1487Wn A00;
    public final /* synthetic */ String A01;

    public U9(C1487Wn c1487Wn, String str) {
        this.A00 = c1487Wn;
        this.A01 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        this.A00.A05();
        synchronized (UB.A04) {
            UB.A04.put(this.A01, 2);
        }
        return true;
    }
}
