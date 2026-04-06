package com.personal.sdk;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ BaseSplashActivity f1748j;

    public r(BaseSplashActivity baseSplashActivity) {
        this.f1748j = baseSplashActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashActivity.dialog.dismiss();
        this.f1748j.finishAffinity();
    }
}
