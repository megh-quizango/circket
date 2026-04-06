package com.instagram.common.viewpoint.core;

import java.util.Collections;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2274lb implements InterfaceC1154Jj {
    public static String[] A01 = {"5dk9XJP2wGzKf", "t9Sqq8YLjeTrFPP9jF9lF", "ZSSLQReFK2RnB4Tl20", "6LiPtiUXCvNXZPkDmbiLO", "ML1syn76y5DaiFADQPhnbgz9k8Qidn9e", "l6QdmjZcy6MGH", "", "GeXYkzAGCbUHzEIcx9bq6WN7r3"};
    public static final C2274lb A02 = new C2274lb();
    public final List<C2500pT> A00;

    public C2274lb() {
        this.A00 = Collections.emptyList();
    }

    public C2274lb(C2500pT c2500pT) {
        this.A00 = Collections.singletonList(c2500pT);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final List<C2500pT> A7X(long j10) {
        return j10 >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final long A83(int i10) {
        AbstractC07743y.A07(i10 == 0);
        if (A01[5].length() != 13) {
            throw new RuntimeException();
        }
        A01[7] = "BSEyCnkUJKVAglTMpAGc69o360";
        return 0L;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final int A84() {
        return 1;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1154Jj
    public final int A8a(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}
