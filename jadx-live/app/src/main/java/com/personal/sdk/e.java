package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1716j;
    public final /* synthetic */ Dialog k;

    public e(Activity activity, Dialog dialog) {
        this.f1716j = activity;
        this.k = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity activity = this.f1716j;
        if (FlowManage.isNetworkAvailable(activity)) {
            this.k.dismiss();
        } else {
            activity.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }
}
