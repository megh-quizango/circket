package com.instagram.common.viewpoint.core;

import android.content.DialogInterface;
import android.widget.EditText;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public class YR implements DialogInterface.OnClickListener {
    public final /* synthetic */ EditText A00;
    public final /* synthetic */ C1313Pp A01;

    public YR(C1313Pp c1313Pp, EditText editText) {
        this.A01 = c1313Pp;
        this.A00 = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.A01.A03.execute(new Q1(this, dialogInterface));
    }
}
