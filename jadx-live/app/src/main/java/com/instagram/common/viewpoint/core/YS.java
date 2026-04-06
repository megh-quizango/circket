package com.instagram.common.viewpoint.core;

import java.util.concurrent.Executor;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class YS {
    public static YS A02;
    public final C1313Pp A00;
    public final YU A01;

    public YS(C1990gi c1990gi, Executor executor, C1421Tw c1421Tw) {
        this.A01 = new YU(c1990gi);
        this.A00 = new C1313Pp(executor, c1421Tw, c1990gi);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C1990gi c1990gi, Executor executor, C1421Tw c1421Tw) {
        if (!C1440Up.A1c(c1990gi)) {
            return;
        }
        if (A02 == null) {
            A02 = new YS(c1990gi, executor, c1421Tw);
            A02.A00();
        } else {
            A02.A02(c1421Tw);
        }
    }

    private void A02(C1421Tw c1421Tw) {
        this.A00.A07(c1421Tw);
    }
}
