package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.webkit.ProxyConfig;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedVideoAd;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.common.internal.ImagesContract;
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;
import com.personal.sdk.MoreApps.RedirectAppsModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FlowManage {
    public static Activity activity = null;
    public static Dialog isInterstitialAdDialog = null;
    public static boolean isNativeOrRectangleAdAlternative = true;
    private static FlowManage mInstance;
    public static long mLastClickTime;
    public static MyCallback myCallback1;
    public static RewardedAd rewardedAd;
    private static int totalAdInc;
    public static List<CustomViewModel> myCustomViewList = new ArrayList();
    public static ArrayList<AnimationViewModel> myAnimationViewList = new ArrayList<>();
    public static ArrayList<RedirectAppsModel> myRedirectAppsList = new ArrayList<>();
    public static ArrayList<RedirectAppsModel> myMoreAppsCustomNativeAdList = new ArrayList<>();
    public static int NATIVE_BIG = 1;
    public static int NATIVE_MEDIUM = 2;
    public static int NATIVE_RECTANGLE = 3;
    public static int NATIVE_SMALL = 4;
    public static int app_updateAppDialogStatus = 0;
    public static String app_versionCode = "";
    public static String ADMOB_1 = "ADMOB_1";
    public static String ADMOB_2 = "ADMOB_2";
    public static long FrontTotalCount = 0;
    public static long BackTotalCount = 0;
    public static boolean isNativeTimerFinish = true;
    public static boolean isNativeTimerStart = false;
    public static boolean FrontAdsTimerStatus = false;
    public static boolean isFontClickCountDone = false;
    public static boolean isBackClickCountDone = false;
    public static boolean BackAdsTimerStatus = false;
    public static int front_inter_in_counter = 0;
    public static int back_inter_in_counter = 0;
    public static int front_custom_inter_in_counter = 0;
    public static int back_custom_inter_in_counter = 0;
    public static String isNativeLoading = "";
    public static String isRectangleLoading = "";
    public static String isBannerLoading = "";
    public static NativeAd preloadNative = null;
    public static AdView preloadBanner = null;
    public static AdView preloadBigRectangle = null;
    public static AdView preloadMidRectangle = null;
    public static AdView preloadSmallRectangle = null;
    public static String isFbNativeLoading = "";
    public static String isFbBigRectangleLoading = "";
    public static String isFbMidRectangleLoading = "";
    public static String isFbNativeMediumLoading = "";
    public static String isFbBannerLoading = "";
    public static com.facebook.ads.NativeAd preloadNativeFb = null;
    public static NativeBannerAd preloadNativeMediumFb = null;
    public static com.facebook.ads.AdView preloadBannerFb = null;
    public static com.facebook.ads.AdView preloadBigRectangleFb = null;
    public static com.facebook.ads.AdView preloadMidRectangleFb = null;
    public static int isNativeHeight = 35;

    public FlowManage(Activity activity2) {
        activity = activity2;
    }

    public static void MyCallBackMethod() {
        try {
            MyCallback myCallback = myCallback1;
            if (myCallback != null) {
                myCallback.callbackCall();
                myCallback1 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PopulateMediumNativeAdViewFBInflate(Activity activity2, NativeBannerAd nativeBannerAd, NativeAdLayout nativeAdLayout, ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setVisibility(8);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        nativeBannerAd.unregisterView();
        int i10 = 0;
        View view = (LinearLayout) LayoutInflater.from(activity2).inflate(R$layout.ad_mid_facebook_native_layout, (ViewGroup) nativeAdLayout, false);
        nativeAdLayout.removeAllViews();
        nativeAdLayout.addView(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ad_choices_container);
        AdOptionsView adOptionsView = new AdOptionsView(activity2, nativeBannerAd, nativeAdLayout);
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            linearLayout.addView(adOptionsView, 0);
        }
        TextView textView = (TextView) view.findViewById(R$id.native_ad_title);
        TextView textView2 = (TextView) view.findViewById(R$id.native_ad_social_context);
        TextView textView3 = (TextView) view.findViewById(R$id.native_ad_sponsored_label);
        MediaView mediaView = (MediaView) view.findViewById(R$id.native_icon_view);
        Button button = (Button) view.findViewById(R$id.native_ad_call_to_action);
        button.setText(nativeBannerAd.getAdCallToAction());
        if (!nativeBannerAd.hasCallToAction()) {
            i10 = 4;
        }
        button.setVisibility(i10);
        textView.setText(nativeBannerAd.getAdvertiserName());
        textView2.setText(nativeBannerAd.getAdSocialContext());
        textView3.setText(nativeBannerAd.getSponsoredTranslation());
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        arrayList.add(button);
        nativeBannerAd.registerViewForInteraction(view, mediaView, arrayList);
        isFbNativeMediumLoading = "showing";
        preloadNativeMediumFb = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void PopulateNativeAdViewFBInflate(Activity activity2, com.facebook.ads.NativeAd nativeAd, NativeAdLayout nativeAdLayout, ImageView imageView) {
        if (imageView != null) {
            try {
                imageView.setVisibility(8);
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        nativeAd.unregisterView();
        int i10 = 0;
        View view = (LinearLayout) LayoutInflater.from(activity2).inflate(R$layout.ad_big_facebook_native_layout, (ViewGroup) nativeAdLayout, false);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
        nativeAdLayout.removeAllViews();
        nativeAdLayout.addView(view);
        LinearLayout linearLayout = (LinearLayout) activity2.findViewById(R$id.ad_choices_container);
        AdOptionsView adOptionsView = new AdOptionsView(activity2, nativeAd, nativeAdLayout);
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            linearLayout.addView(adOptionsView, 0);
        }
        MediaView mediaView = (MediaView) view.findViewById(R$id.native_ad_icon);
        TextView textView = (TextView) view.findViewById(R$id.native_ad_title);
        MediaView mediaView2 = (MediaView) view.findViewById(R$id.native_ad_media);
        ((LinearLayout) view.findViewById(R$id.llMediaView)).setLayoutParams(new LinearLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * 20) / 100));
        TextView textView2 = (TextView) view.findViewById(R$id.native_ad_social_context);
        TextView textView3 = (TextView) view.findViewById(R$id.native_ad_body);
        TextView textView4 = (TextView) view.findViewById(R$id.native_ad_sponsored_label);
        Button button = (Button) view.findViewById(R$id.native_ad_call_to_action);
        textView.setText(nativeAd.getAdvertiserName());
        textView3.setText(nativeAd.getAdBodyText());
        textView2.setText(nativeAd.getAdSocialContext());
        if (!nativeAd.hasCallToAction()) {
            i10 = 4;
        }
        button.setVisibility(i10);
        button.setText(nativeAd.getAdCallToAction());
        textView4.setText(nativeAd.getSponsoredTranslation());
        ArrayList arrayList = new ArrayList();
        arrayList.add(textView);
        arrayList.add(button);
        nativeAd.registerViewForInteraction(view, mediaView2, mediaView, arrayList);
        isFbNativeLoading = "showing";
        preloadNativeFb = null;
    }

    private AdSize getAdSize(Activity activity2) {
        if (Ad_SharedPref.getInteger(AdConstValue.Collapsible_Banner_Status, 0).intValue() != 1) {
            Display defaultDisplay = activity2.getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity2, (int) (displayMetrics.widthPixels / displayMetrics.density));
        }
        DisplayMetrics displayMetrics2 = activity2.getResources().getDisplayMetrics();
        int iWidth = displayMetrics2.widthPixels;
        if (Build.VERSION.SDK_INT >= 30) {
            iWidth = activity2.getWindowManager().getCurrentWindowMetrics().getBounds().width();
        }
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity2, (int) (iWidth / displayMetrics2.density));
    }

    private View getCustomView(Activity activity2, ViewGroup viewGroup, int i10) {
        if (i10 != 1) {
            return i10 != 2 ? i10 != 4 ? activity2.getLayoutInflater().inflate(R$layout.ad_custom_mid_native, (ViewGroup) null) : activity2.getLayoutInflater().inflate(R$layout.ad_custom_banner, (ViewGroup) null) : activity2.getLayoutInflater().inflate(R$layout.ad_custom_mid_native, (ViewGroup) null);
        }
        View viewInflate = activity2.getLayoutInflater().inflate(R$layout.ad_custom_big_native, (ViewGroup) null);
        viewGroup.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
        return viewInflate;
    }

    public static FlowManage getInstance(Activity activity2) {
        activity = activity2;
        if (mInstance == null) {
            mInstance = new FlowManage(activity2);
        }
        return mInstance;
    }

    public static CustomViewModel getMyCustomView() {
        if (totalAdInc == myCustomViewList.size()) {
            totalAdInc = 0;
        } else {
            totalAdInc = new Random().nextInt(myCustomViewList.size());
        }
        CustomViewModel customViewModel = myCustomViewList.get(totalAdInc);
        totalAdInc++;
        return customViewModel;
    }

    public static CustomViewModel getMyCustomViewSplash() {
        if (totalAdInc == myCustomViewList.size()) {
            totalAdInc = 0;
        } else {
            totalAdInc = new Random().nextInt(myCustomViewList.size());
        }
        return myCustomViewList.get(totalAdInc);
    }

    public static String getPlayStoreUrl(String str) {
        return a5.a.j("https://play.google.com/store/apps/details?id=", str);
    }

    public static boolean isAppInstalled(Context context, String str) {
        try {
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void isBackAdsTimerStart() {
        try {
            if (BackAdsTimerStatus || Ad_SharedPref.getInteger(AdConstValue.BackTimer, 0).intValue() == 0) {
                return;
            }
            BackAdsTimerStatus = true;
            new b0(Ad_SharedPref.getInteger(AdConstValue.BackTimer, 0).intValue() * 1000).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void isDismissInterstitialAdDialog(Activity activity2) {
        Dialog dialog;
        if (activity2 != null) {
            try {
                if (activity2.isFinishing() || activity2.isDestroyed() || (dialog = isInterstitialAdDialog) == null || !dialog.isShowing()) {
                    return;
                }
                isInterstitialAdDialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void isFrontAdsTimerStart() {
        try {
            if (FrontAdsTimerStatus || Ad_SharedPref.getInteger(AdConstValue.ForwardTimer, 0).intValue() == 0) {
                return;
            }
            FrontAdsTimerStatus = true;
            new y(Ad_SharedPref.getInteger(AdConstValue.ForwardTimer, 0).intValue() * 1000).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowAdmobInterAdsBackFlow(Activity activity2) {
        try {
            isShowingInterstitialAdDialog(activity2);
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                showBackAdmobInterAd(activity2);
            } else {
                showBackAdmobInterAd1(activity2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowAdmobInterAdsFrontFlow(Activity activity2) {
        try {
            isShowingInterstitialAdDialog(activity2);
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                showFrontAdmobInterAd(activity2);
            } else {
                showFrontAdmobInterAd1(activity2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isNativeAdsTimerCountDown() {
        try {
            if (!isNativeTimerStart) {
                isNativeTimerStart = true;
                new e0(Ad_SharedPref.getInteger(AdConstValue.Native_Timer, 0).intValue() * 1000).start();
            }
            return isNativeTimerFinish;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    public static void isSettingAppOpenShowing() {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.AppOpen_Splash_Setting, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.AppOpen_Splash_Setting, 0).intValue() == 1) {
                MyFileApp.isShowDeviceSetting = true;
            } else {
                MyFileApp.isShowDeviceSetting = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void isShowingInterstitialAdDialog(Activity activity2) {
        if (activity2 != null) {
            try {
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    Dialog dialog = isInterstitialAdDialog;
                    if (dialog == null || !dialog.isShowing()) {
                        isInterstitialAdDialog = new Dialog(activity2);
                        isInterstitialAdDialog.setContentView(LayoutInflater.from(activity2).inflate(R$layout.ad_progress_dialog, (ViewGroup) null));
                        isInterstitialAdDialog.setCancelable(false);
                        isInterstitialAdDialog.getWindow().setLayout(-2, -2);
                        isInterstitialAdDialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        if (activity2.isFinishing() || activity2.isDestroyed() || !isNetworkAvailable(activity2)) {
                            return;
                        }
                        isInterstitialAdDialog.show();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void openChromeCustomTabUrl(Context context, String str) {
        try {
            if (!isAppInstalled(context, "com.android.chrome")) {
                CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                builder.setToolbarColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "66bb6a")));
                builder.setUrlBarHidingEnabled(true);
                builder.setShowTitle(true);
                builder.setStartAnimations(context, R$anim.fade_in, R$anim.fade_out);
                builder.setExitAnimations(context, R$anim.fade_in, R$anim.fade_out);
                CustomTabsIntent customTabsIntentBuild = builder.build();
                customTabsIntentBuild.intent.setFlags(268435456);
                customTabsIntentBuild.launchUrl(context, Uri.parse(str));
                return;
            }
            CustomTabsIntent.Builder builder2 = new CustomTabsIntent.Builder();
            builder2.setToolbarColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "66bb6a")));
            builder2.setUrlBarHidingEnabled(true);
            builder2.setShowTitle(true);
            builder2.setStartAnimations(context, R$anim.fade_in, R$anim.fade_out);
            builder2.setExitAnimations(context, R$anim.fade_in, R$anim.fade_out);
            CustomTabsIntent customTabsIntentBuild2 = builder2.build();
            customTabsIntentBuild2.intent.setPackage("com.android.chrome");
            customTabsIntentBuild2.intent.setFlags(268435456);
            customTabsIntentBuild2.launchUrl(context, Uri.parse(str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void populateNativeAdView(NativeAd nativeAd, NativeAdView nativeAdView, boolean z10, int i10) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                ((LinearLayout) nativeAdView.findViewById(R$id.btnInstall1)).setVisibility(0);
                ((LinearLayout) nativeAdView.findViewById(R$id.btnInstall)).setVisibility(8);
            } else {
                ((LinearLayout) nativeAdView.findViewById(R$id.btnInstall1)).setVisibility(8);
                ((LinearLayout) nativeAdView.findViewById(R$id.btnInstall)).setVisibility(0);
            }
            ((TextView) nativeAdView.findViewById(R$id.ad_call_to_action)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) nativeAdView.findViewById(R$id.ad_call_to_action2)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) nativeAdView.findViewById(R$id.adText)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) nativeAdView.findViewById(R$id.adText)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) nativeAdView.findViewById(R$id.ad_call_to_action)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) nativeAdView.findViewById(R$id.ad_call_to_action2)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) nativeAdView.findViewById(R$id.ad_headline)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeTitleColor, "000000")));
            ((TextView) nativeAdView.findViewById(R$id.ad_body)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeDisColor, "000000")));
            if (i10 == NATIVE_BIG) {
                nativeAdView.setMediaView((com.google.android.gms.ads.nativead.MediaView) nativeAdView.findViewById(R$id.ad_media));
            }
            nativeAdView.setHeadlineView(nativeAdView.findViewById(R$id.ad_headline));
            nativeAdView.setBodyView(nativeAdView.findViewById(R$id.ad_body));
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                nativeAdView.setCallToActionView(nativeAdView.findViewById(R$id.ad_call_to_action2));
            } else {
                nativeAdView.setCallToActionView(nativeAdView.findViewById(R$id.ad_call_to_action));
            }
            nativeAdView.setIconView(nativeAdView.findViewById(R$id.ad_app_icon));
            nativeAdView.setPriceView(nativeAdView.findViewById(R$id.ad_price));
            nativeAdView.setStarRatingView(nativeAdView.findViewById(R$id.ad_stars));
            nativeAdView.setStoreView(nativeAdView.findViewById(R$id.ad_store));
            nativeAdView.setAdvertiserView(nativeAdView.findViewById(R$id.ad_advertiser));
            ((TextView) nativeAdView.getHeadlineView()).setText(nativeAd.getHeadline());
            if (nativeAdView.getMediaView() != null) {
                nativeAdView.getMediaView().setMediaContent(nativeAd.getMediaContent());
            }
            if (nativeAd.getBody() == null) {
                nativeAdView.getBodyView().setVisibility(4);
            } else {
                nativeAdView.getBodyView().setVisibility(0);
                ((TextView) nativeAdView.getBodyView()).setText(nativeAd.getBody());
            }
            if (nativeAd.getCallToAction() == null) {
                nativeAdView.getCallToActionView().setVisibility(4);
            } else {
                nativeAdView.getCallToActionView().setVisibility(0);
                ((TextView) nativeAdView.getCallToActionView()).setText(nativeAd.getCallToAction());
            }
            if (nativeAd.getIcon() == null) {
                nativeAdView.getIconView().setVisibility(8);
            } else {
                ((ImageView) nativeAdView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
                nativeAdView.getIconView().setVisibility(0);
            }
            if (nativeAd.getPrice() == null) {
                nativeAdView.getPriceView().setVisibility(4);
            } else {
                nativeAdView.getPriceView().setVisibility(0);
                ((TextView) nativeAdView.getPriceView()).setText(nativeAd.getPrice());
            }
            if (nativeAd.getStore() == null) {
                nativeAdView.getStoreView().setVisibility(4);
            } else {
                nativeAdView.getStoreView().setVisibility(0);
                ((TextView) nativeAdView.getStoreView()).setText(nativeAd.getStore());
            }
            if (nativeAd.getStarRating() == null) {
                nativeAdView.getStarRatingView().setVisibility(4);
            } else {
                ((RatingBar) nativeAdView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
                nativeAdView.getStarRatingView().setVisibility(0);
            }
            if (nativeAd.getAdvertiser() == null) {
                nativeAdView.getAdvertiserView().setVisibility(4);
            } else {
                ((TextView) nativeAdView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
                nativeAdView.getAdvertiserView().setVisibility(0);
            }
            nativeAdView.setNativeAd(nativeAd);
            VideoController videoController = nativeAd.getMediaContent().getVideoController();
            if (nativeAd.getMediaContent() == null || !nativeAd.getMediaContent().hasVideoContent()) {
                return;
            }
            videoController.setVideoLifecycleCallbacks(new i1());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAdmobBanner(Activity activity2, NativeAdLayout nativeAdLayout) {
        try {
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                showAdmobBannerFlow(activity2, nativeAdLayout);
            } else {
                showAdmobBannerFlow1(activity2, nativeAdLayout);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAdmobBannerFlow(Activity activity2, NativeAdLayout nativeAdLayout) {
        AdRequest adRequestBuild;
        try {
            if (!isBannerLoading.equalsIgnoreCase("loading")) {
                isBannerLoading = "loading";
                FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false);
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                AdView adView = new AdView(activity2);
                adView.setAdUnitId(Ad_SharedPref.getString(AdConstValue.AdMob_Banner, ""));
                AdSize adSize = getAdSize(activity2);
                if (Ad_SharedPref.getInteger(AdConstValue.Collapsible_Banner_Status, 0).intValue() == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("collapsible", "bottom");
                    adRequestBuild = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, bundle).build();
                } else {
                    adRequestBuild = new AdRequest.Builder().build();
                }
                adView.setAdSize(adSize);
                adView.loadAd(adRequestBuild);
                adView.setAdListener(new b1(this, activity2, nativeAdLayout, adView));
                return;
            }
            if (preloadBanner != null) {
                nativeAdLayout.setVisibility(0);
                isBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBanner);
                preloadBanner = null;
                return;
            }
            if (preloadBannerFb != null) {
                nativeAdLayout.setVisibility(0);
                isFbBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBannerFb);
                preloadBannerFb = null;
                return;
            }
            if (preloadSmallRectangle == null) {
                showAdmobBannerFlow1(activity2, nativeAdLayout);
                return;
            }
            nativeAdLayout.removeAllViews();
            isRectangleLoading = "showing";
            nativeAdLayout.addView(preloadSmallRectangle);
            preloadSmallRectangle = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAdmobBannerFlow1(Activity activity2, NativeAdLayout nativeAdLayout) {
        AdRequest adRequestBuild;
        try {
            if (!isBannerLoading.equalsIgnoreCase("loading")) {
                isBannerLoading = "loading";
                FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false);
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                AdView adView = new AdView(activity2);
                adView.setAdUnitId(Ad_SharedPref.getString(AdConstValue.AdMob_Banner1, ""));
                AdSize adSize = getAdSize(activity2);
                if (Ad_SharedPref.getInteger(AdConstValue.Collapsible_Banner_Status, 0).intValue() == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("collapsible", "bottom");
                    adRequestBuild = new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, bundle).build();
                } else {
                    adRequestBuild = new AdRequest.Builder().build();
                }
                adView.setAdSize(adSize);
                adView.loadAd(adRequestBuild);
                adView.setAdListener(new k(this, activity2, nativeAdLayout, adView));
                return;
            }
            if (preloadBanner != null) {
                nativeAdLayout.setVisibility(0);
                isBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBanner);
                preloadBanner = null;
                return;
            }
            if (preloadBannerFb != null) {
                nativeAdLayout.setVisibility(0);
                isFbBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBannerFb);
                preloadBannerFb = null;
                return;
            }
            if (preloadSmallRectangle == null) {
                showFbBanner(activity2, nativeAdLayout);
                return;
            }
            nativeAdLayout.removeAllViews();
            isRectangleLoading = "showing";
            nativeAdLayout.addView(preloadSmallRectangle);
            preloadSmallRectangle = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showAdmobInterAd(Activity activity2) {
        try {
            String string = Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false) ? Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial, "") : Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial1, "");
            isShowingInterstitialAdDialog(activity2);
            InterstitialAd.load(activity2, string, new AdRequest.Builder().build(), new n1(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAdmobNativeAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() != 1 || (i10 != NATIVE_BIG && i10 != NATIVE_MEDIUM)) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() == 2) {
                    if (isNativeOrRectangleAdAlternative) {
                        if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                            showAdmobNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
                            return;
                        } else {
                            showAdmobNativeFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                            return;
                        }
                    }
                    if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                        showAdmobRectangleFlow(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    } else {
                        showAdmobRectangleFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    }
                }
                if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                    if (i10 == NATIVE_SMALL && Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() == 1) {
                        showAdmobRectangleFlow(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    } else {
                        showAdmobNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    }
                }
                if (i10 == NATIVE_SMALL && Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() == 1) {
                    showAdmobRectangleFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                } else {
                    showAdmobNativeFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
            }
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                showAdmobRectangleFlow(activity2, nativeAdLayout, imageView, z10, i10);
            } else {
                showAdmobRectangleFlow1(activity2, nativeAdLayout, imageView, z10, i10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAdmobNativeFlow(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        try {
            if (!isNativeLoading.equalsIgnoreCase("loading")) {
                if (!isNativeAdsTimerCountDown()) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (isNativeLoading.equalsIgnoreCase("loading")) {
                    return;
                }
                if (i10 == NATIVE_BIG) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else if (i10 == NATIVE_MEDIUM) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
                } else if (i10 == NATIVE_SMALL) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false);
                } else {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                }
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                isNativeLoading = "loading";
                AdLoader.Builder builder = new AdLoader.Builder(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Native, ""));
                builder.forNativeAd(new a1(this, activity2, nativeAdLayout, imageView, z10, i10));
                builder.withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().build()).setAdChoicesPlacement(1).build());
                builder.withAdListener(new c1(this, activity2, nativeAdLayout, imageView, z10, i10)).build().loadAd(new AdRequest.Builder().build());
                return;
            }
            isNativeOrRectangleAdAlternative = false;
            if (preloadNative == null) {
                com.facebook.ads.NativeAd nativeAd = preloadNativeFb;
                if (nativeAd != null && i10 == NATIVE_BIG) {
                    PopulateNativeAdViewFBInflate(activity2, nativeAd, nativeAdLayout, imageView);
                    return;
                }
                NativeBannerAd nativeBannerAd = preloadNativeMediumFb;
                if (nativeBannerAd != null && i10 == NATIVE_MEDIUM) {
                    PopulateMediumNativeAdViewFBInflate(activity2, nativeBannerAd, nativeAdLayout, imageView);
                    return;
                }
                if (preloadBannerFb == null || i10 != NATIVE_SMALL) {
                    showAdmobNativeFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                nativeAdLayout.setVisibility(0);
                isFbBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBannerFb);
                preloadBannerFb = null;
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i10 == NATIVE_BIG) {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            } else {
                if (i10 == NATIVE_MEDIUM) {
                    linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_medium_native, (ViewGroup) nativeAdLayout, false);
                } else if (i10 == NATIVE_SMALL) {
                    linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_small_native, (ViewGroup) nativeAdLayout, false);
                } else {
                    linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                }
                linearLayout = linearLayout2;
            }
            ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
            populateNativeAdView(preloadNative, (NativeAdView) linearLayout.findViewById(R$id.adview), z10, i10);
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(linearLayout);
            isNativeLoading = "showing";
            preloadNative = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAdmobNativeFlow1(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        try {
            if (!isNativeLoading.equalsIgnoreCase("loading")) {
                if (!isNativeAdsTimerCountDown()) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (isNativeLoading.equalsIgnoreCase("loading")) {
                    return;
                }
                if (i10 == NATIVE_BIG) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else if (i10 == NATIVE_MEDIUM) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
                } else if (i10 == NATIVE_SMALL) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false);
                } else {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                }
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                isNativeLoading = "loading";
                AdLoader.Builder builder = new AdLoader.Builder(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Native1, ""));
                builder.forNativeAd(new e1(this, activity2, nativeAdLayout, imageView, z10, i10));
                builder.withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().build()).setAdChoicesPlacement(1).build());
                builder.withAdListener(new g1(this, activity2, nativeAdLayout, imageView, z10, i10)).build().loadAd(new AdRequest.Builder().build());
                return;
            }
            isNativeOrRectangleAdAlternative = false;
            if (preloadNative != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (i10 == NATIVE_BIG) {
                    linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else {
                    if (i10 == NATIVE_MEDIUM) {
                        linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_medium_native, (ViewGroup) nativeAdLayout, false);
                    } else if (i10 == NATIVE_SMALL) {
                        linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_small_native, (ViewGroup) nativeAdLayout, false);
                    } else {
                        linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                    }
                    linearLayout = linearLayout2;
                }
                ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
                populateNativeAdView(preloadNative, (NativeAdView) linearLayout.findViewById(R$id.adview), z10, i10);
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(linearLayout);
                isNativeLoading = "showing";
                preloadNative = null;
                return;
            }
            com.facebook.ads.NativeAd nativeAd = preloadNativeFb;
            if (nativeAd != null && i10 == NATIVE_BIG) {
                PopulateNativeAdViewFBInflate(activity2, nativeAd, nativeAdLayout, imageView);
                return;
            }
            NativeBannerAd nativeBannerAd = preloadNativeMediumFb;
            if (nativeBannerAd != null && i10 == NATIVE_MEDIUM) {
                PopulateMediumNativeAdViewFBInflate(activity2, nativeBannerAd, nativeAdLayout, imageView);
                return;
            }
            if (preloadBannerFb != null && i10 == NATIVE_SMALL) {
                nativeAdLayout.setVisibility(0);
                isFbBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBannerFb);
                preloadBannerFb = null;
                return;
            }
            if (i10 == NATIVE_BIG) {
                showFBNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (i10 == NATIVE_MEDIUM) {
                showFBNativeMediumAd(activity2, nativeAdLayout, imageView, z10, i10);
            } else if (i10 == NATIVE_SMALL) {
                showFbBanner(activity2, nativeAdLayout);
            } else {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAdmobRectangleFlow(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        FrameLayout frameLayout;
        try {
            if (!isRectangleLoading.equalsIgnoreCase("loading")) {
                if (!isNativeAdsTimerCountDown()) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (isRectangleLoading.equalsIgnoreCase("loading")) {
                    return;
                }
                if (i10 == NATIVE_BIG) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else {
                    frameLayout = (i10 != NATIVE_MEDIUM && i10 == NATIVE_SMALL) ? (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false) : (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
                }
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                AdSize adSize = i10 == NATIVE_BIG ? AdSize.MEDIUM_RECTANGLE : (i10 != NATIVE_MEDIUM && i10 == NATIVE_SMALL) ? AdSize.BANNER : AdSize.LARGE_BANNER;
                AdView adView = new AdView(activity2);
                AdRequest adRequestBuild = new AdRequest.Builder().build();
                adView.setAdUnitId(Ad_SharedPref.getString(AdConstValue.AdMob_Rectangle, ""));
                adView.setAdSize(adSize);
                isRectangleLoading = "loading";
                adView.loadAd(adRequestBuild);
                adView.setAdListener(new z(this, i10, activity2, nativeAdLayout, imageView, z10, adView));
                return;
            }
            isNativeOrRectangleAdAlternative = true;
            int i11 = NATIVE_BIG;
            if (i10 == i11 && preloadBigRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadBigRectangle);
                preloadBigRectangle = null;
                return;
            }
            int i12 = NATIVE_MEDIUM;
            if (i10 == i12 && preloadMidRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadMidRectangle);
                preloadMidRectangle = null;
                return;
            }
            if (i10 == NATIVE_SMALL && preloadSmallRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadSmallRectangle);
                preloadSmallRectangle = null;
                return;
            }
            if (i10 == i11 && preloadBigRectangleFb != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.setVisibility(0);
                isFbBigRectangleLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBigRectangleFb);
                preloadBigRectangleFb = null;
                return;
            }
            if (i10 != i12 || preloadMidRectangleFb == null) {
                showAdmobRectangleFlow1(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            nativeAdLayout.setVisibility(0);
            isFbMidRectangleLoading = "showing";
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(preloadMidRectangleFb);
            preloadMidRectangleFb = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAdmobRectangleFlow1(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        FrameLayout frameLayout;
        try {
            if (!isRectangleLoading.equalsIgnoreCase("loading")) {
                if (!isNativeAdsTimerCountDown()) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (isRectangleLoading.equalsIgnoreCase("loading")) {
                    return;
                }
                if (i10 == NATIVE_BIG) {
                    frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else {
                    frameLayout = (i10 != NATIVE_MEDIUM && i10 == NATIVE_SMALL) ? (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false) : (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
                }
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                AdSize adSize = i10 == NATIVE_BIG ? AdSize.MEDIUM_RECTANGLE : (i10 != NATIVE_MEDIUM && i10 == NATIVE_SMALL) ? AdSize.BANNER : AdSize.LARGE_BANNER;
                AdView adView = new AdView(activity2);
                AdRequest adRequestBuild = new AdRequest.Builder().build();
                adView.setAdUnitId(Ad_SharedPref.getString(AdConstValue.AdMob_Rectangle1, ""));
                adView.setAdSize(adSize);
                isRectangleLoading = "loading";
                adView.loadAd(adRequestBuild);
                adView.setAdListener(new c0(this, i10, activity2, nativeAdLayout, imageView, z10, adView));
                return;
            }
            isNativeOrRectangleAdAlternative = true;
            int i11 = NATIVE_BIG;
            if (i10 == i11 && preloadBigRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadBigRectangle);
                preloadBigRectangle = null;
                return;
            }
            int i12 = NATIVE_MEDIUM;
            if (i10 == i12 && preloadMidRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadMidRectangle);
                preloadMidRectangle = null;
                return;
            }
            if (i10 == NATIVE_SMALL && preloadSmallRectangle != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadSmallRectangle);
                preloadSmallRectangle = null;
                return;
            }
            if (i10 == i11 && preloadBigRectangleFb != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.setVisibility(0);
                isFbBigRectangleLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBigRectangleFb);
                preloadBigRectangleFb = null;
                return;
            }
            if (i10 != i12 || preloadMidRectangleFb == null) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            nativeAdLayout.setVisibility(0);
            isFbMidRectangleLoading = "showing";
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(preloadMidRectangleFb);
            preloadMidRectangleFb = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showAdmobRewardVideoAd(Activity activity2) {
        try {
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                showRewardedVideoAd(activity2);
            } else {
                showRewardedVideoAd1(activity2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showBackAdmobInterAd(Activity activity2) {
        try {
            InterstitialAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial, ""), new AdRequest.Builder().build(), new m(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showBackAdmobInterAd1(Activity activity2) {
        try {
            InterstitialAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial1, ""), new AdRequest.Builder().build(), new v(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showBackClickFlows(Activity activity2) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Back_Inter_Status, 0).intValue() == 1) {
                isLoadAndShowAdmobInterAdsBackFlow(activity2);
            } else if (Ad_SharedPref.getInteger(AdConstValue.Back_Inter_Status, 0).intValue() == 2) {
                showBackFBInterAd(activity2);
            } else {
                showCustomInterAd(activity2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showBackFBInterAd(Activity activity2) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1) {
                isDismissInterstitialAdDialog(activity2);
                showCustomInterAd(activity2);
                isBackAdsTimerStart();
            } else {
                isShowingInterstitialAdDialog(activity2);
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Interstitial, ""));
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new g(activity2, interstitialAd)).build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showCustomInterAd(Activity activity2) {
        try {
            if (myCustomViewList.size() == 0) {
                MyFileApp.isInterstitialAdsShowing = false;
                MyCallBackMethod();
                return;
            }
            CustomViewModel myCustomView = getMyCustomView();
            if (myCustomView != null && Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() == 1 && Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0).intValue() == 1) {
                MyFileApp.isInterstitialAdsShowing = true;
                CustomIntViewActivity.newIntent(activity2, myCallback1, myCustomView);
            } else {
                MyFileApp.isInterstitialAdsShowing = false;
                MyCallBackMethod();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showCustomViewNative(Activity activity2, ViewGroup viewGroup, ImageView imageView, boolean z10, int i10) {
        FrameLayout frameLayout;
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomNativeBannerStatus, 0).intValue() != 1 || myCustomViewList.size() == 0) {
                viewGroup.setVisibility(8);
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            CustomViewModel myCustomView = getMyCustomView();
            if (myCustomView == null) {
                viewGroup.setVisibility(8);
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            View customView = getCustomView(activity2, viewGroup, i10);
            if (i10 == NATIVE_BIG) {
                frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, viewGroup, false);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            } else if (i10 == NATIVE_MEDIUM) {
                frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, viewGroup, false);
            } else if (i10 == NATIVE_SMALL) {
                frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, viewGroup, false);
            } else {
                viewGroup.setVisibility(8);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                frameLayout = null;
            }
            if (frameLayout != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                viewGroup.removeAllViews();
                viewGroup.addView(frameLayout);
                ImageView imageView2 = (ImageView) customView.findViewById(R$id.bannerImg);
                try {
                    ((com.bumptech.glide.m) com.bumptech.glide.c.d(activity).m(i10 == 1 ? myCustomView.get_C_native_image() : i10 == 2 ? myCustomView.get_C_small_native_image() : myCustomView.get_C_banner_image()).d(l0.p.f2525a)).z(new n0(viewGroup, (RelativeLayout) customView.findViewById(R$id.rv1))).x(imageView2);
                } catch (Exception unused) {
                }
                imageView2.setOnClickListener(new q0(myCustomView, activity2));
                if (viewGroup.getChildCount() > 0) {
                    viewGroup.removeAllViews();
                }
                viewGroup.addView(customView);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showFBBigNativeFlow(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        try {
            if (isFbNativeLoading.equalsIgnoreCase("loading")) {
                isNativeOrRectangleAdAlternative = false;
                com.facebook.ads.NativeAd nativeAd = preloadNativeFb;
                if (nativeAd != null) {
                    PopulateNativeAdViewFBInflate(activity2, nativeAd, nativeAdLayout, imageView);
                    return;
                }
                if (preloadNative == null) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (i10 == NATIVE_BIG) {
                    linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                } else {
                    if (i10 == NATIVE_MEDIUM) {
                        linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_medium_native, (ViewGroup) nativeAdLayout, false);
                    } else if (i10 == NATIVE_SMALL) {
                        linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_small_native, (ViewGroup) nativeAdLayout, false);
                    } else {
                        linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                    }
                    linearLayout = linearLayout2;
                }
                ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
                populateNativeAdView(preloadNative, (NativeAdView) linearLayout.findViewById(R$id.adview), z10, i10);
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(linearLayout);
                isNativeLoading = "showing";
                preloadNative = null;
                return;
            }
            if (!isNativeAdsTimerCountDown()) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1 || isFbNativeLoading.equalsIgnoreCase("loading")) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                } else {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                }
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(frameLayout);
            com.facebook.ads.NativeAd nativeAd2 = new com.facebook.ads.NativeAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Native, ""));
            isFbNativeLoading = "loading";
            nativeAd2.loadAd(nativeAd2.buildLoadAdConfig().withAdListener(new t(this, activity2, nativeAdLayout, imageView, z10, i10, nativeAd2)).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showFBInterAd(Activity activity2) {
        try {
            isShowingInterstitialAdDialog(activity2);
            com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Interstitial, ""));
            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new b(activity2, interstitialAd)).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showFBMediumNativeFlow(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        try {
            if (!isFbNativeMediumLoading.equalsIgnoreCase("loading")) {
                if (!isNativeAdsTimerCountDown()) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1 || isFbNativeMediumLoading.equalsIgnoreCase("loading")) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
                if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                    } else {
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                        ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                    }
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                NativeBannerAd nativeBannerAd = new NativeBannerAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_MediumNative, ""));
                isFbNativeMediumLoading = "loading";
                nativeBannerAd.loadAd(nativeBannerAd.buildLoadAdConfig().withAdListener(new n(this, activity2, nativeAdLayout, imageView, z10, i10, nativeBannerAd)).build());
                return;
            }
            isNativeOrRectangleAdAlternative = false;
            NativeBannerAd nativeBannerAd2 = preloadNativeMediumFb;
            if (nativeBannerAd2 != null) {
                PopulateMediumNativeAdViewFBInflate(activity2, nativeBannerAd2, nativeAdLayout, imageView);
                return;
            }
            if (preloadNative == null) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i10 == NATIVE_BIG) {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            } else {
                if (i10 == NATIVE_MEDIUM) {
                    linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_medium_native, (ViewGroup) nativeAdLayout, false);
                } else if (i10 == NATIVE_SMALL) {
                    linearLayout2 = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_small_native, (ViewGroup) nativeAdLayout, false);
                } else {
                    linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_admob_big_native, (ViewGroup) nativeAdLayout, false);
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
                }
                linearLayout = linearLayout2;
            }
            ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
            populateNativeAdView(preloadNative, (NativeAdView) linearLayout.findViewById(R$id.adview), z10, i10);
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(linearLayout);
            isNativeLoading = "showing";
            preloadNative = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFBNativeAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() == 1) {
                showFBRectangleBigAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() != 2) {
                showFBBigNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
            } else if (isNativeOrRectangleAdAlternative) {
                showFBBigNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
            } else {
                showFBRectangleBigAd(activity2, nativeAdLayout, imageView, z10, i10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFBNativeMediumAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() == 1) {
                showFBRectangleMediumAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Rectangle_Status, 0).intValue() != 2) {
                showFBMediumNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
            } else if (isNativeOrRectangleAdAlternative) {
                showFBMediumNativeFlow(activity2, nativeAdLayout, imageView, z10, i10);
            } else {
                showFBRectangleMediumAd(activity2, nativeAdLayout, imageView, z10, i10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFBRectangleBigAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (isFbBigRectangleLoading.equalsIgnoreCase("loading")) {
                isNativeOrRectangleAdAlternative = true;
                if (preloadBigRectangleFb != null) {
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    nativeAdLayout.setVisibility(0);
                    isFbBigRectangleLoading = "showing";
                    nativeAdLayout.removeAllViews();
                    nativeAdLayout.addView(preloadBigRectangleFb);
                    preloadBigRectangleFb = null;
                    return;
                }
                if (preloadBigRectangle == null) {
                    isFbBigRectangleLoading = "showing";
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadBigRectangle);
                preloadBigRectangle = null;
                return;
            }
            if (!isNativeAdsTimerCountDown()) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1 || isFbBigRectangleLoading.equalsIgnoreCase("loading")) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_big_native, (ViewGroup) nativeAdLayout, false);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                } else {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                }
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(frameLayout);
            com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Rectangle, ""), com.facebook.ads.AdSize.RECTANGLE_HEIGHT_250);
            isFbBigRectangleLoading = "loading";
            adView.loadAd(adView.buildLoadAdConfig().withAdListener(new w(this, activity2, nativeAdLayout, imageView, z10, i10, adView)).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFBRectangleMediumAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (isFbMidRectangleLoading.equalsIgnoreCase("loading")) {
                isNativeOrRectangleAdAlternative = true;
                if (preloadMidRectangleFb != null) {
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    nativeAdLayout.setVisibility(0);
                    isFbMidRectangleLoading = "showing";
                    nativeAdLayout.removeAllViews();
                    nativeAdLayout.addView(preloadMidRectangleFb);
                    preloadMidRectangleFb = null;
                    return;
                }
                if (preloadMidRectangle == null) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                nativeAdLayout.removeAllViews();
                isRectangleLoading = "showing";
                nativeAdLayout.addView(preloadMidRectangle);
                preloadMidRectangle = null;
                return;
            }
            if (!isNativeAdsTimerCountDown()) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1 || isFbMidRectangleLoading.equalsIgnoreCase("loading")) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_medium_native, (ViewGroup) nativeAdLayout, false);
            if (((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)) != null && ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)) != null) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(8);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(0);
                } else {
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn)).setVisibility(0);
                    ((RelativeLayout) frameLayout.findViewById(R$id.rlEffectBtn1)).setVisibility(8);
                }
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(frameLayout);
            com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Rectangle, ""), com.facebook.ads.AdSize.BANNER_HEIGHT_90);
            isFbMidRectangleLoading = "loading";
            adView.loadAd(adView.buildLoadAdConfig().withAdListener(new q(this, activity2, nativeAdLayout, imageView, z10, i10, adView)).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showFbBanner(Activity activity2, NativeAdLayout nativeAdLayout) {
        try {
            if (!isFbBannerLoading.equalsIgnoreCase("loading")) {
                if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, null, false, NATIVE_SMALL);
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) activity2.getLayoutInflater().inflate(R$layout.ad_layout_shimmer_banner, (ViewGroup) nativeAdLayout, false);
                ((CardView) frameLayout.findViewById(R$id.ll_space_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_spaceBoxColor, "000000")));
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(frameLayout);
                com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Banner, ""), com.facebook.ads.AdSize.BANNER_HEIGHT_50);
                isFbBannerLoading = "loading";
                adView.loadAd(adView.buildLoadAdConfig().withAdListener(new p(this, activity2, nativeAdLayout, adView)).build());
                return;
            }
            if (preloadBannerFb != null) {
                nativeAdLayout.setVisibility(0);
                isFbBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBannerFb);
                preloadBannerFb = null;
                return;
            }
            if (preloadBanner != null) {
                nativeAdLayout.setVisibility(0);
                isBannerLoading = "showing";
                nativeAdLayout.removeAllViews();
                nativeAdLayout.addView(preloadBanner);
                preloadBanner = null;
                return;
            }
            if (preloadSmallRectangle == null) {
                showMoreAppsCustomNativeAd(activity2, nativeAdLayout, null, false, NATIVE_SMALL);
                return;
            }
            nativeAdLayout.removeAllViews();
            isRectangleLoading = "showing";
            nativeAdLayout.addView(preloadSmallRectangle);
            preloadSmallRectangle = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showFbRewardedVideoAd(Activity activity2) {
        try {
            MyFileApp.isInterstitialAdsShowing = true;
            isShowingInterstitialAdDialog(activity2);
            RewardedVideoAd rewardedVideoAd = new RewardedVideoAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Reward_Video, ""));
            rewardedVideoAd.loadAd(rewardedVideoAd.buildLoadAdConfig().withAdListener(new j1(activity2, rewardedVideoAd)).build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showFrontAdmobInterAd(Activity activity2) {
        try {
            InterstitialAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial, ""), new AdRequest.Builder().build(), new o1(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showFrontAdmobInterAd1(Activity activity2) {
        try {
            InterstitialAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial1, ""), new AdRequest.Builder().build(), new d(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showFrontClickFlows(Activity activity2) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Forward_Inter_Status, 0).intValue() == 1) {
                isLoadAndShowAdmobInterAdsFrontFlow(activity2);
            } else if (Ad_SharedPref.getInteger(AdConstValue.Forward_Inter_Status, 0).intValue() == 2) {
                showFrontFBInterAd(activity2);
            } else {
                showCustomInterAd(activity2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showFrontFBInterAd(Activity activity2) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() != 1) {
                isDismissInterstitialAdDialog(activity2);
                showCustomInterAd(activity2);
                isFrontAdsTimerStart();
            } else {
                isShowingInterstitialAdDialog(activity2);
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(activity2, Ad_SharedPref.getString(AdConstValue.Facebook_Interstitial, ""));
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new k1(activity2, interstitialAd)).build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showInternetDialog(Activity activity2) {
        try {
            if (isNetworkAvailable(activity2)) {
                return;
            }
            Dialog dialog = new Dialog(activity2);
            dialog.setCancelable(false);
            View viewInflate = activity2.getLayoutInflater().inflate(R$layout.ad_no_internet_retry_layout, (ViewGroup) null);
            dialog.setContentView(viewInflate);
            Button button = (Button) viewInflate.findViewById(R$id.retry_buttton);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_close);
            Window window = dialog.getWindow();
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            button.setOnClickListener(new e(activity2, dialog));
            imageView.setOnClickListener(new h(dialog));
            if (activity2.isFinishing() || activity2.isDestroyed()) {
                return;
            }
            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showInterstitialBackView(Activity activity2, MyCallback myCallback) {
        try {
            myCallback1 = myCallback;
            if (!isNetworkAvailable(activity2)) {
                MyCallBackMethod();
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Back_Inter_Status, 0).intValue() != 0) {
                if (Ad_SharedPref.getInteger(AdConstValue.BackClick, 0).intValue() == 0) {
                    showBackClickFlows(activity2);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.BackTimer, 0).intValue() == 0) {
                    if (back_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.BackClick, 0).intValue() == 0) {
                        showBackClickFlows(activity2);
                    } else if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdBackClick, 0).intValue() != 0) {
                        if (back_custom_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.App_CustomAdBackClick, 0).intValue() == 0) {
                            showCustomInterAd(activity2);
                        } else {
                            MyCallBackMethod();
                        }
                        back_custom_inter_in_counter++;
                    } else {
                        MyCallBackMethod();
                    }
                    back_inter_in_counter++;
                    return;
                }
                if (!isBackClickCountDone) {
                    if (back_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.BackClick, 0).intValue() == 0) {
                        isBackClickCountDone = true;
                    }
                    back_inter_in_counter++;
                }
                if (isBackClickCountDone && BackTotalCount == 0) {
                    isBackClickCountDone = false;
                    showBackClickFlows(activity2);
                    return;
                } else {
                    if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdBackClick, 0).intValue() == 0) {
                        MyCallBackMethod();
                        return;
                    }
                    if (back_custom_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.App_CustomAdBackClick, 0).intValue() == 0) {
                        showCustomInterAd(activity2);
                    } else {
                        MyCallBackMethod();
                    }
                    back_custom_inter_in_counter++;
                    return;
                }
            }
            MyCallBackMethod();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showInterstitialView(Activity activity2, MyCallback myCallback) {
        try {
            myCallback1 = myCallback;
            if (!isNetworkAvailable(activity2)) {
                MyCallBackMethod();
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Forward_Inter_Status, 0).intValue() != 0) {
                if (Ad_SharedPref.getInteger(AdConstValue.ForwardClick, 0).intValue() == 0) {
                    showFrontClickFlows(activity2);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.ForwardTimer, 0).intValue() == 0) {
                    if (front_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.ForwardClick, 0).intValue() == 0) {
                        showFrontClickFlows(activity2);
                    } else if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdFrontClick, 0).intValue() != 0) {
                        if (front_custom_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.App_CustomAdFrontClick, 0).intValue() == 0) {
                            showCustomInterAd(activity2);
                        } else {
                            MyCallBackMethod();
                        }
                        front_custom_inter_in_counter++;
                    } else {
                        MyCallBackMethod();
                    }
                    front_inter_in_counter++;
                    return;
                }
                if (!isFontClickCountDone) {
                    if (front_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.ForwardClick, 0).intValue() == 0) {
                        isFontClickCountDone = true;
                    }
                    front_inter_in_counter++;
                }
                if (isFontClickCountDone && FrontTotalCount == 0) {
                    isFontClickCountDone = false;
                    showFrontClickFlows(activity2);
                    return;
                } else {
                    if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdFrontClick, 0).intValue() == 0) {
                        MyCallBackMethod();
                        return;
                    }
                    if (front_custom_inter_in_counter % Ad_SharedPref.getInteger(AdConstValue.App_CustomAdFrontClick, 0).intValue() == 0) {
                        showCustomInterAd(activity2);
                    } else {
                        MyCallBackMethod();
                    }
                    front_custom_inter_in_counter++;
                    return;
                }
            }
            MyCallBackMethod();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showMoreAppsCustomNativeAd(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        ArrayList<RedirectAppsModel> arrayList;
        LinearLayout linearLayout;
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.App_MyAppCustAdStatus, 0).intValue() != 1 || (arrayList = myMoreAppsCustomNativeAdList) == null || arrayList.isEmpty()) {
                nativeAdLayout.setVisibility(8);
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i10 == NATIVE_BIG) {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_more_app_big_native_layout, (ViewGroup) nativeAdLayout, false);
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            } else if (i10 == NATIVE_MEDIUM) {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_more_app_med_native_layout, (ViewGroup) nativeAdLayout, false);
            } else if (i10 == NATIVE_SMALL) {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_more_app_small_native_layout, (ViewGroup) nativeAdLayout, false);
                ((LinearLayout) linearLayout.findViewById(R$id.btnInstall)).setVisibility(0);
            } else {
                linearLayout = (LinearLayout) activity2.getLayoutInflater().inflate(R$layout.ad_more_app_big_native_layout, (ViewGroup) nativeAdLayout, false);
                linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, (activity2.getResources().getDisplayMetrics().heightPixels * isNativeHeight) / 100));
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Button_Status, 0).intValue() != 1 && z10) {
                ((LinearLayout) linearLayout.findViewById(R$id.btnInstall1)).setVisibility(0);
                ((LinearLayout) linearLayout.findViewById(R$id.btnInstall)).setVisibility(8);
            } else {
                ((LinearLayout) linearLayout.findViewById(R$id.btnInstall1)).setVisibility(8);
                ((LinearLayout) linearLayout.findViewById(R$id.btnInstall)).setVisibility(0);
            }
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action2)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action2)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) linearLayout.findViewById(R$id.adText)).setBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonColor, "000000")));
            ((TextView) linearLayout.findViewById(R$id.adText)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeButtonTextColor, "FFFFFF")));
            ((TextView) linearLayout.findViewById(R$id.adTitle)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeTitleColor, "000000")));
            ((CardView) linearLayout.findViewById(R$id.adview_card)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeBGColor, "FFFFFF")));
            ((TextView) linearLayout.findViewById(R$id.adDic)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.app_nativeDisColor, "000000")));
            RedirectAppsModel redirectAppsModel = myMoreAppsCustomNativeAdList.get(new Random().nextInt(myMoreAppsCustomNativeAdList.size()));
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action)).setText(redirectAppsModel.getMy_custAd_buttonText());
            ((TextView) linearLayout.findViewById(R$id.ad_call_to_action2)).setText(redirectAppsModel.getMy_custAd_buttonText());
            com.bumptech.glide.c.d(activity2).m(redirectAppsModel.getMy_appLogo()).x((ImageView) linearLayout.findViewById(R$id.adAppLogo));
            com.bumptech.glide.c.e(activity2.getApplicationContext()).m(redirectAppsModel.getMy_appBanner()).x((ImageView) linearLayout.findViewById(R$id.ad_media));
            ((TextView) linearLayout.findViewById(R$id.adTitle)).setText(redirectAppsModel.getMy_appName());
            ((TextView) linearLayout.findViewById(R$id.adDic)).setText(redirectAppsModel.getMy_appShortDesc());
            ((RatingBar) linearLayout.findViewById(R$id.rbAppsRating)).setRating(Float.parseFloat(redirectAppsModel.getMy_appRatting()));
            ((CardView) linearLayout.findViewById(R$id.adview_card)).setOnClickListener(new t0(redirectAppsModel, activity2));
            nativeAdLayout.removeAllViews();
            nativeAdLayout.addView(linearLayout);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showPrivacyPolicyLink(Context context) {
        try {
            if (Ad_SharedPref.getString(AdConstValue.PrivacyPolicy_URL, "").isEmpty()) {
                Toast.makeText(context, "Privacy policy not frond..!!", 0).show();
            } else {
                if (Ad_SharedPref.getString(AdConstValue.PrivacyPolicy_URL, "").contains(ProxyConfig.MATCH_HTTP)) {
                    openChromeCustomTabUrl(context, Ad_SharedPref.getString(AdConstValue.PrivacyPolicy_URL, ""));
                    return;
                }
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + Ad_SharedPref.getString(AdConstValue.PrivacyPolicy_URL, ""))));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void showRewardedVideoAd(Activity activity2) {
        try {
            isShowingInterstitialAdDialog(activity2);
            RewardedAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Reward_Video, ""), new AdRequest.Builder().build(), new z0(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showRewardedVideoAd1(Activity activity2) {
        try {
            isShowingInterstitialAdDialog(activity2);
            RewardedAd.load(activity2, Ad_SharedPref.getString(AdConstValue.AdMob_Reward_Video1, ""), new AdRequest.Builder().build(), new h1(activity2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showRewardedVideoView(Activity activity2, MyCallback myCallback) {
        try {
            myCallback1 = myCallback;
            if (!isNetworkAvailable(activity2)) {
                Toast.makeText(activity2, "Please check your connection status and try again...", 0).show();
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Reward_Video_Status, 0).intValue() != 0) {
                if (Ad_SharedPref.getInteger(AdConstValue.Reward_Video_Status, 0).intValue() == 1) {
                    showAdmobRewardVideoAd(activity2);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Reward_Video_Status, 0).intValue() == 2) {
                    showFbRewardedVideoAd(activity2);
                    return;
                } else if (Ad_SharedPref.getInteger(AdConstValue.Reward_Video_Status, 0).intValue() == 3) {
                    showAdmobInterAd(activity2);
                    return;
                } else {
                    showCustomInterAd(activity2);
                    return;
                }
            }
            MyCallBackMethod();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void SetAnimationViewData(JSONArray jSONArray) {
        try {
            ArrayList<AnimationViewModel> arrayList = myAnimationViewList;
            if (arrayList != null) {
                arrayList.clear();
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                AnimationViewModel animationViewModel = new AnimationViewModel();
                animationViewModel.setAnima_id(jSONObject.getString("anima_id"));
                animationViewModel.setAnima_logourl(jSONObject.getString("anima_logourl"));
                animationViewModel.setAnima_name(jSONObject.getString("anima_name"));
                animationViewModel.setAnima_url(jSONObject.getString("anima_url"));
                myAnimationViewList.add(animationViewModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void SetCustomViewData(JSONArray jSONArray) {
        try {
            List<CustomViewModel> list = myCustomViewList;
            if (list != null) {
                list.clear();
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                CustomViewModel customViewModel = new CustomViewModel();
                customViewModel.setC_id(jSONObject.getInt("id"));
                customViewModel.setC_name(jSONObject.getString("name"));
                customViewModel.setC_url(jSONObject.getString(ImagesContract.URL));
                customViewModel.setC_appopen_image(jSONObject.getString("appopen_image"));
                customViewModel.set_C_interstitial_image(jSONObject.getString("interstitial_image"));
                customViewModel.set_C_small_native_image(jSONObject.getString("small_native_image"));
                customViewModel.set_C_native_image(jSONObject.getString("native_image"));
                customViewModel.set_C_banner_image(jSONObject.getString("banner_native_image"));
                customViewModel.set_app_logo(jSONObject.getString("app_logo"));
                myCustomViewList.add(customViewModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void SetMoreAppsCustomNativeData(JSONArray jSONArray) {
        try {
            ArrayList<RedirectAppsModel> arrayList = myMoreAppsCustomNativeAdList;
            if (arrayList != null) {
                arrayList.clear();
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                RedirectAppsModel redirectAppsModel = new RedirectAppsModel();
                redirectAppsModel.setMy_appId(jSONObject.getString("my_custAd_appId"));
                redirectAppsModel.setMy_appName(jSONObject.getString("my_custAd_appName"));
                redirectAppsModel.setMy_appPkg(jSONObject.getString("my_custAd_appPkg"));
                redirectAppsModel.setMy_appLogo(jSONObject.getString("my_custAd_appLogo"));
                redirectAppsModel.setMy_appBanner(jSONObject.getString("my_custAd_appBanner"));
                redirectAppsModel.setMy_appShortDesc(jSONObject.getString("my_custAd_appShortDesc"));
                redirectAppsModel.setMy_appRatting(jSONObject.getString("my_custAd_appRatting"));
                redirectAppsModel.setMy_custAd_buttonText(jSONObject.getString("my_custAd_buttonText"));
                myMoreAppsCustomNativeAdList.add(redirectAppsModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void SetRedirectAppsData(JSONArray jSONArray) {
        try {
            ArrayList<RedirectAppsModel> arrayList = myRedirectAppsList;
            if (arrayList != null) {
                arrayList.clear();
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                RedirectAppsModel redirectAppsModel = new RedirectAppsModel();
                redirectAppsModel.setMy_appId(jSONObject.getString("my_appId"));
                redirectAppsModel.setMy_appName(jSONObject.getString("my_appName"));
                redirectAppsModel.setMy_appPkg(jSONObject.getString("my_appPkg"));
                redirectAppsModel.setMy_appLogo(jSONObject.getString("my_appLogo"));
                redirectAppsModel.setMy_appBanner(jSONObject.getString("my_appBanner"));
                redirectAppsModel.setMy_appShortDesc(jSONObject.getString("my_appShortDesc"));
                redirectAppsModel.setMy_appRatting(jSONObject.getString("my_appRatting"));
                myRedirectAppsList.add(redirectAppsModel);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void showBannerAds(Activity activity2, NativeAdLayout nativeAdLayout) {
        try {
            if (isNetworkAvailable(activity2) && Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() != 1) {
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 1) {
                    showAdmobBanner(activity2, nativeAdLayout);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 2) {
                    showFbBanner(activity2, nativeAdLayout);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 3) {
                    showCustomViewNative(activity2, nativeAdLayout, null, false, NATIVE_SMALL);
                } else if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 4) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, null, true, NATIVE_SMALL);
                } else if (nativeAdLayout != null) {
                    nativeAdLayout.setVisibility(8);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showNativeView(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (isNetworkAvailable(activity2) && Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() != 1) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 1) {
                    showAdmobNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() != 2) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 3) {
                        showCustomViewNative(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    } else {
                        showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    }
                }
                if (i10 == NATIVE_BIG) {
                    showFBNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (i10 == NATIVE_MEDIUM) {
                    showFBNativeMediumAd(activity2, nativeAdLayout, imageView, z10, i10);
                } else if (i10 == NATIVE_SMALL) {
                    showFbBanner(activity2, nativeAdLayout);
                } else {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showOnResumeBannerAds(Activity activity2, NativeAdLayout nativeAdLayout) {
        try {
            if (isNetworkAvailable(activity2) && Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() != 0) {
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 1) {
                    showAdmobBanner(activity2, nativeAdLayout);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 2) {
                    showFbBanner(activity2, nativeAdLayout);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 3) {
                    showCustomViewNative(activity2, nativeAdLayout, null, false, NATIVE_SMALL);
                } else if (Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 4) {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, null, true, NATIVE_SMALL);
                } else if (nativeAdLayout != null) {
                    nativeAdLayout.setVisibility(8);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showOnResumeNativeView(Activity activity2, NativeAdLayout nativeAdLayout, ImageView imageView, boolean z10, int i10) {
        try {
            if (isNetworkAvailable(activity2) && Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() != 0) {
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 1) {
                    showAdmobNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() != 2) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 3) {
                        showCustomViewNative(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    } else {
                        showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                        return;
                    }
                }
                if (i10 == NATIVE_BIG) {
                    showFBNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                    return;
                }
                if (i10 == NATIVE_MEDIUM) {
                    showFBNativeMediumAd(activity2, nativeAdLayout, imageView, z10, i10);
                } else if (i10 == NATIVE_SMALL) {
                    showFbBanner(activity2, nativeAdLayout);
                } else {
                    showMoreAppsCustomNativeAd(activity2, nativeAdLayout, imageView, z10, i10);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showUpdateDialog(String str, Activity activity2) {
        try {
            Dialog dialog = new Dialog(activity2);
            dialog.setCancelable(false);
            View viewInflate = activity2.getLayoutInflater().inflate(R$layout.ad_update_dialog, (ViewGroup) null);
            dialog.setContentView(viewInflate);
            Button button = (Button) viewInflate.findViewById(R$id.update);
            ((ImageView) viewInflate.findViewById(R$id.iv_close)).setOnClickListener(new h0(activity2, dialog));
            button.setOnClickListener(new k0(str, activity2));
            dialog.create();
            if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                dialog.show();
            }
            Window window = dialog.getWindow();
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
