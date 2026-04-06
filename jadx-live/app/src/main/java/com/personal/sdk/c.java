package com.personal.sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends FullScreenContentCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1711a;

    public c(f fVar) {
        this.f1711a = fVar;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        MyFileApp.isInterstitialAdsShowing = false;
        f fVar = this.f1711a;
        r0.b(fVar.f1718a);
        BaseSplashActivity.MySplashCallBack(fVar.f1718a);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FacebookFailToAdmob, 0).intValue();
        f fVar = this.f1711a;
        if (iIntValue != 1) {
            BaseSplashActivity.isLoadAndShowFBInterAds(fVar.f1718a, fVar.b);
            return;
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0).intValue() != 1 || FlowManage.myCustomViewList.size() == 0) {
            MyFileApp.isInterstitialAdsShowing = false;
            BaseSplashActivity.MySplashCallBack(fVar.f1718a);
            return;
        }
        CustomViewModel myCustomView = FlowManage.getMyCustomView();
        if (myCustomView != null) {
            MyFileApp.isInterstitialAdsShowing = true;
            CustomIntViewActivity.newIntent(fVar.f1718a, fVar.b, myCustomView);
        } else {
            MyFileApp.isInterstitialAdsShowing = false;
            BaseSplashActivity.MySplashCallBack(fVar.f1718a);
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
    }
}
