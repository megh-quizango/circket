package com.personal.sdk;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.personal.sdk.MoreApps.RedirectAppsModel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ RedirectAppsModel f1753j;
    public final /* synthetic */ Activity k;

    public t0(RedirectAppsModel redirectAppsModel, Activity activity) {
        this.f1753j = redirectAppsModel;
        this.k = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (SystemClock.elapsedRealtime() - FlowManage.mLastClickTime < 1000) {
            return;
        }
        FlowManage.mLastClickTime = SystemClock.elapsedRealtime();
        RedirectAppsModel redirectAppsModel = this.f1753j;
        boolean zContains = redirectAppsModel.getMy_appPkg().contains(ProxyConfig.MATCH_HTTP);
        Activity activity = this.k;
        if (zContains) {
            FlowManage.openChromeCustomTabUrl(activity, redirectAppsModel.getMy_appPkg());
            return;
        }
        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + redirectAppsModel.getMy_appPkg())));
    }
}
