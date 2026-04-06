package com.instagram.common.viewpoint.core;

import androidx.media3.common.C;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2357n9 implements FF {
    public final int A00;

    public C2357n9() {
        this(-1);
    }

    public C2357n9(int i10) {
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.FF
    public final int A8Z(int i10) {
        if (this.A00 == -1) {
            if (i10 == 7) {
                return 6;
            }
            return 3;
        }
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.FF
    public final long A8u(FE fe) {
        IOException iOException = fe.A03;
        if ((iOException instanceof C3K) || (iOException instanceof FileNotFoundException) || (iOException instanceof AM) || (iOException instanceof FP) || C08035b.A00(iOException)) {
            return C.TIME_UNSET;
        }
        return Math.min((fe.A00 - 1) * 1000, 5000);
    }
}
