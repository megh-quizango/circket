package com.instagram.common.viewpoint.core;

import android.content.DialogInterface;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class YQ implements DialogInterface.OnClickListener {
    public final /* synthetic */ C1313Pp A00;

    public YQ(C1313Pp c1313Pp) {
        this.A00 = c1313Pp;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
    }
}
