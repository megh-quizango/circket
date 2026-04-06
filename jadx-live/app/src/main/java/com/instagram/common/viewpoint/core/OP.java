package com.instagram.common.viewpoint.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class OP {

    @Nullable
    public static OO A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static OO A00(C1986ge c1986ge) {
        if (A00 == null) {
            A00 = new OO(c1986ge);
        }
        return A00;
    }

    public static void A01(C1986ge c1986ge) {
        if (AbstractC1443Us.A0F(c1986ge)) {
            A03(c1986ge);
        }
    }

    public static void A02(C1986ge c1986ge) {
        if (AbstractC1443Us.A0E(c1986ge)) {
            A03(c1986ge);
        }
    }

    public static void A03(C1986ge c1986ge) {
        if (A01.compareAndSet(false, true)) {
            Y4.A01.execute(new C2089iN(c1986ge));
        }
    }
}
