package com.instagram.common.viewpoint.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1484Wj {
    public static final AtomicReference<InterfaceC1483Wi> A00 = new AtomicReference<>(null);

    public static InterfaceC1483Wi A00() {
        InterfaceC1483Wi errorLogger = A00.get();
        if (errorLogger == null) {
            return new R1();
        }
        return errorLogger;
    }

    public static void A01(InterfaceC1483Wi interfaceC1483Wi) {
        A00.set(interfaceC1483Wi);
    }
}
