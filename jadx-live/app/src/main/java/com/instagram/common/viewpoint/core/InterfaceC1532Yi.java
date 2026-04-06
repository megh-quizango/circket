package com.instagram.common.viewpoint.core;

import android.content.Intent;
import android.os.Bundle;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public interface InterfaceC1532Yi {
    void AAu(Intent intent, Bundle bundle, C1352Re c1352Re);

    void AFA(boolean z10);

    void AFi(boolean z10);

    void AIv(Bundle bundle);

    String getCurrentClientToken();

    boolean onActivityResult(int i10, int i11, Intent intent);

    void onDestroy();
}
