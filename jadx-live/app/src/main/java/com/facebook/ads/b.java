package com.facebook.ads;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudienceNetworkActivity f1032a;

    public b(AudienceNetworkActivity audienceNetworkActivity) {
        this.f1032a = audienceNetworkActivity;
    }

    public final void onBackInvoked() {
        this.f1032a.onBackPressed();
    }
}
