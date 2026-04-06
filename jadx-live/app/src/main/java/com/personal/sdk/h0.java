package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Dialog f1724j;
    public final /* synthetic */ Activity k;

    public h0(Activity activity, Dialog dialog) {
        this.f1724j = dialog;
        this.k = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f1724j.dismiss();
        this.k.finishAffinity();
    }
}
