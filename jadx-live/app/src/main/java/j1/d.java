package j1;

import a4.g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import j1.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements AdListener, NativeAdListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2370a;
    public final NativeAdBase b;
    public final /* synthetic */ c c;

    public d(c cVar, Context context, NativeAdBase nativeAdBase) {
        this.c = cVar;
        this.b = nativeAdBase;
        this.f2370a = new WeakReference(context);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
        c cVar = this.c;
        cVar.c.reportAdClicked();
        cVar.c.onAdOpened();
        cVar.c.onAdLeftApplication();
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        c cVar = this.c;
        MediationAdLoadCallback mediationAdLoadCallback = cVar.f2368a;
        if (ad != this.b) {
            AdError adError = new AdError(FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, "Ad Loaded is not a Native Ad.", FacebookMediationAdapter.ERROR_DOMAIN);
            Log.e(FacebookMediationAdapter.TAG, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
            return;
        }
        Context context = (Context) this.f2370a.get();
        if (context == null) {
            AdError adError2 = new AdError(FacebookMediationAdapter.ERROR_NULL_CONTEXT, "Context is null.", FacebookMediationAdapter.ERROR_DOMAIN);
            Log.e(FacebookMediationAdapter.TAG, adError2.getMessage());
            mediationAdLoadCallback.onFailure(adError2);
            return;
        }
        NativeAdBase nativeAdBase = cVar.b;
        boolean z10 = false;
        boolean z11 = (nativeAdBase.getAdHeadline() == null || nativeAdBase.getAdBodyText() == null || nativeAdBase.getAdIcon() == null || nativeAdBase.getAdCallToAction() == null) ? false : true;
        if (nativeAdBase instanceof NativeBannerAd) {
            z10 = z11;
        } else if (z11 && nativeAdBase.getAdCoverImage() != null && cVar.d != null) {
            z10 = true;
        }
        if (!z10) {
            AdError adError3 = new AdError(108, "Ad from Meta Audience Network doesn't have all required assets.", FacebookMediationAdapter.ERROR_DOMAIN);
            String str = FacebookMediationAdapter.TAG;
            Log.w(str, adError3.getMessage());
            Log.w(str, adError3.getMessage());
            mediationAdLoadCallback.onFailure(adError3);
            return;
        }
        cVar.setHeadline(cVar.b.getAdHeadline());
        if (cVar.b.getAdCoverImage() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new c.a(cVar, Uri.parse(cVar.b.getAdCoverImage().getUrl())));
            cVar.setImages(arrayList);
        }
        cVar.setBody(cVar.b.getAdBodyText());
        if (cVar.b.getPreloadedIconViewDrawable() != null) {
            cVar.setIcon(new c.a(cVar, cVar.b.getPreloadedIconViewDrawable()));
        } else if (cVar.b.getAdIcon() == null) {
            cVar.setIcon(new c.a(cVar));
        } else {
            cVar.setIcon(new c.a(cVar, Uri.parse(cVar.b.getAdIcon().getUrl())));
        }
        cVar.setCallToAction(cVar.b.getAdCallToAction());
        cVar.setAdvertiser(cVar.b.getAdvertiserName());
        cVar.d.setListener(new g(cVar, 10));
        cVar.setHasVideoContent(true);
        cVar.setMediaView(cVar.d);
        Bundle bundle = new Bundle();
        bundle.putCharSequence("id", cVar.b.getId());
        bundle.putCharSequence(FacebookMediationAdapter.KEY_SOCIAL_CONTEXT_ASSET, cVar.b.getAdSocialContext());
        cVar.setExtras(bundle);
        cVar.setAdChoicesContent(new AdOptionsView(context, cVar.b, null));
        cVar.c = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(cVar);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, com.facebook.ads.AdError adError) {
        AdError adError2 = FacebookMediationAdapter.getAdError(adError);
        Log.w(FacebookMediationAdapter.TAG, adError2.getMessage());
        this.c.f2368a.onFailure(adError2);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }

    @Override // com.facebook.ads.NativeAdListener
    public final void onMediaDownloaded(Ad ad) {
        Log.d(FacebookMediationAdapter.TAG, "onMediaDownloaded");
    }
}
