package com.instagram.common.viewpoint.core;

import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class ZT extends View {

    @Nullable
    public ZS A00;

    public ZT(C1990gi c1990gi, ZS zs) {
        super(c1990gi);
        this.A00 = zs;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        ZS zs = this.A00;
    }
}
