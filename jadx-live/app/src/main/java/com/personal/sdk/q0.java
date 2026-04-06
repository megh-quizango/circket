package com.personal.sdk;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ CustomViewModel f1747j;
    public final /* synthetic */ Activity k;

    public q0(CustomViewModel customViewModel, Activity activity) {
        this.f1747j = customViewModel;
        this.k = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String c_url = this.f1747j.getC_url();
        boolean zContains = c_url.contains(ProxyConfig.MATCH_HTTP);
        Activity activity = this.k;
        if (zContains) {
            FlowManage.openChromeCustomTabUrl(activity, c_url);
        } else {
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(FlowManage.getPlayStoreUrl(c_url))));
        }
    }
}
