package com.instagram.common.viewpoint.core;

import android.view.View;
import java.util.Comparator;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1318Pu implements Comparator<View> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(View view, View view2) {
        C1312Po c1312Po = (C1312Po) view.getLayoutParams();
        C1312Po c1312Po2 = (C1312Po) view2.getLayoutParams();
        if (c1312Po.A05 != c1312Po2.A05) {
            return c1312Po.A05 ? 1 : -1;
        }
        return c1312Po.A02 - c1312Po2.A02;
    }
}
