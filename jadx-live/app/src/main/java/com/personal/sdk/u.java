package com.personal.sdk;

import android.app.Dialog;
import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a0 f1754j;

    public u(a0 a0Var) {
        this.f1754j = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a0 a0Var = this.f1754j;
        if (!FlowManage.isNetworkAvailable(a0Var.o)) {
            BaseSplashActivity.launchSomeActivity.launch(new Intent("android.settings.SETTINGS"));
            return;
        }
        Dialog dialog = BaseSplashActivity.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        BaseSplashActivity.dialog.dismiss();
        BaseSplashActivity baseSplashActivity = a0Var.o;
        baseSplashActivity.ADSinit(a0Var.k, a0Var.f1707j, baseSplashActivity.versionName, a0Var.n, a0Var.l, a0Var.m);
    }
}
