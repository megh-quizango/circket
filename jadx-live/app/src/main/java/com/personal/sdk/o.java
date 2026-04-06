package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1741j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;
    public final /* synthetic */ getDataListner n;
    public final /* synthetic */ BaseSplashActivity o;

    public o(Activity activity, BaseSplashActivity baseSplashActivity, getDataListner getdatalistner, String str, String str2, String str3) {
        this.o = baseSplashActivity;
        this.f1741j = activity;
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = getdatalistner;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashActivity baseSplashActivity = this.o;
        if (!FlowManage.isNetworkAvailable(baseSplashActivity)) {
            BaseSplashActivity.launchSomeActivity.launch(new Intent("android.settings.SETTINGS"));
            return;
        }
        Dialog dialog = BaseSplashActivity.dialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        BaseSplashActivity.dialog.dismiss();
        baseSplashActivity.ADSinit(this.f1741j, this.k, baseSplashActivity.versionName, this.l, this.m, this.n);
    }
}
