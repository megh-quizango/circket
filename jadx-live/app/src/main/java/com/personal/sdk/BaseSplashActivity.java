package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.personal.sdk.AppSecure.CryptUtil;
import com.personal.sdk.AppSecure.SecureText;
import com.personal.sdk.BrowserCustomTab.CustomAppOpenViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomIntViewActivity;
import com.personal.sdk.BrowserCustomTab.CustomViewModel;
import com.personal.sdk.MoreApps.AdRedirectActivity;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class BaseSplashActivity extends AppCompatActivity {
    public static Dialog dialog;
    public static ActivityResultLauncher<Intent> launchSomeActivity;
    public static getDataListner mmyCallback1;
    public String FirebaseRemoteAppId;
    public Activity mactivity;
    private String packageName = "";
    private boolean status1;
    public String versionCode;
    public String versionName;

    public static void MoveToNext(Activity activity, boolean z10, getDataListner getdatalistner) {
        try {
            mmyCallback1 = getdatalistner;
            if (Ad_SharedPref.getInteger(AdConstValue.App_RedirectStatus, 0).intValue() == 1) {
                MyFileApp.isSplashAppOpenIsShowing = false;
                activity.startActivity(new Intent(activity, (Class<?>) AdRedirectActivity.class));
                return;
            }
            if (!z10 || Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() != 1) {
                MyFileApp.isSplashAppOpenIsShowing = false;
                MySplashCallBack(activity);
                return;
            }
            MyFileApp.isSplashAppOpenIsShowing = true;
            if (Ad_SharedPref.getInteger(AdConstValue.App_LaunchScreen, 0).intValue() == 1 && Ad_SharedPref.getInteger(AdConstValue.AppOpen_Status, 0).intValue() == 1 && Ad_SharedPref.getInteger(AdConstValue.AppOpen_Splash_Setting, 0).intValue() != 0 && Ad_SharedPref.getInteger(AdConstValue.AppOpen_Splash_Setting, 0).intValue() != 2) {
                isLoadAndShowAppOpenAdsFlow(activity, getdatalistner);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_LaunchScreen, 0).intValue() == 2) {
                isLoadAndShowAdmobInterAdsFlow(activity, getdatalistner);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_LaunchScreen, 0).intValue() == 3) {
                isLoadAndShowFBInterAds(activity, getdatalistner);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomAppOpenStatus, 0).intValue() != 1) {
                MyFileApp.isSplashAppOpenIsShowing = false;
                MySplashCallBack(activity);
            } else {
                if (FlowManage.myCustomViewList.size() == 0) {
                    MyFileApp.isSplashAppOpenIsShowing = false;
                    MySplashCallBack(activity);
                    return;
                }
                CustomViewModel myCustomViewSplash = FlowManage.getMyCustomViewSplash();
                if (myCustomViewSplash != null) {
                    CustomAppOpenViewActivity.newIntent(activity, Boolean.FALSE, mmyCallback1, myCustomViewSplash);
                } else {
                    MyFileApp.isSplashAppOpenIsShowing = false;
                    MySplashCallBack(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void MySplashCallBack(Activity activity) {
        try {
            r0.b(activity);
            getDataListner getdatalistner = mmyCallback1;
            if (getdatalistner != null) {
                getdatalistner.onSuccess();
                mmyCallback1 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkUpdate(int i10, String str) {
        try {
            return i10 < Integer.parseInt(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disPlayAds(Activity activity, JSONObject jSONObject, String str, getDataListner getdatalistner) {
        mmyCallback1 = getdatalistner;
        try {
            Log.e("===", "AdmobType: " + str);
            if (str.equalsIgnoreCase(FlowManage.ADMOB_1)) {
                Ad_SharedPref.putBoolean(AdConstValue.isAdmobType, true);
            } else {
                Ad_SharedPref.putBoolean(AdConstValue.isAdmobType, false);
            }
            MyFileApp.isSplashAppOpenIsShowing = true;
            if (Ad_SharedPref.getInteger(AdConstValue.app_adLiveMode, 0).intValue() == 1) {
                Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen, jSONObject.getString("AdMob_AppOpen"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Interstitial, jSONObject.getString("AdMob_Interstitial"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Banner, jSONObject.getString("AdMob_Banner"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Native, jSONObject.getString("AdMob_Native"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Rectangle, jSONObject.getString("AdMob_Rectangle"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Reward_Video, jSONObject.getString("AdMob_Reward_Video"));
                Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen1, jSONObject.getString("AdMob_AppOpen1"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Interstitial1, jSONObject.getString("AdMob_Interstitial1"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Banner1, jSONObject.getString("AdMob_Banner1"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Native1, jSONObject.getString("AdMob_Native1"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Rectangle1, jSONObject.getString("AdMob_Rectangle1"));
                Ad_SharedPref.putString(AdConstValue.AdMob_Reward_Video1, jSONObject.getString("AdMob_Reward_Video1"));
                Ad_SharedPref.putString(AdConstValue.Facebook_Interstitial, jSONObject.getString("Facebook_Interstitial"));
                Ad_SharedPref.putString(AdConstValue.Facebook_Banner, jSONObject.getString("Facebook_Banner"));
                Ad_SharedPref.putString(AdConstValue.Facebook_Native, jSONObject.getString("Facebook_Native"));
                Ad_SharedPref.putString(AdConstValue.Facebook_Rectangle, jSONObject.getString("Facebook_Rectangle"));
                Ad_SharedPref.putString(AdConstValue.Facebook_MediumNative, jSONObject.getString("Facebook_MediumNative"));
                Ad_SharedPref.putString(AdConstValue.Facebook_Reward_Video, jSONObject.getString("Facebook_Reward_Video"));
            } else {
                Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen, "ca-app-pub-3940256099942544/9257395921");
                Ad_SharedPref.putString(AdConstValue.AdMob_Interstitial, "ca-app-pub-3940256099942544/1033173712");
                Ad_SharedPref.putString(AdConstValue.AdMob_Banner, "ca-app-pub-3940256099942544/9214589741");
                Ad_SharedPref.putString(AdConstValue.AdMob_Native, "ca-app-pub-3940256099942544/2247696110");
                Ad_SharedPref.putString(AdConstValue.AdMob_Rectangle, "ca-app-pub-3940256099942544/9214589741");
                Ad_SharedPref.putString(AdConstValue.AdMob_Reward_Video, "ca-app-pub-3940256099942544/5224354917");
                Ad_SharedPref.putString(AdConstValue.AdMob_AppOpen1, "/6499/example/app-open");
                Ad_SharedPref.putString(AdConstValue.AdMob_Interstitial1, "/6499/example/interstitial");
                Ad_SharedPref.putString(AdConstValue.AdMob_Banner1, "/6499/example/banner");
                Ad_SharedPref.putString(AdConstValue.AdMob_Native1, "/6499/example/native");
                Ad_SharedPref.putString(AdConstValue.AdMob_Rectangle1, "/6499/example/banner");
                Ad_SharedPref.putString(AdConstValue.AdMob_Reward_Video1, "/6499/example/rewarded");
                Ad_SharedPref.putString(AdConstValue.Facebook_Interstitial, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID");
                Ad_SharedPref.putString(AdConstValue.Facebook_Banner, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID");
                Ad_SharedPref.putString(AdConstValue.Facebook_Native, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID");
                Ad_SharedPref.putString(AdConstValue.Facebook_Rectangle, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID");
                Ad_SharedPref.putString(AdConstValue.Facebook_MediumNative, "IMG_16_9_APP_INSTALL#YOUR_PLACEMENT_ID");
                Ad_SharedPref.putString(AdConstValue.Facebook_Reward_Video, "VID_HD_16_9_15S_APP_INSTALL#YOUR_PLACEMENT_ID");
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_RedirectStatus, 0).intValue() == 1) {
                FlowManage.getInstance(activity).SetRedirectAppsData(jSONObject.getJSONArray("myAppAd"));
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() == 1) {
                FlowManage.getInstance(activity).SetCustomViewData(jSONObject.getJSONArray("app_customAdData"));
            }
            if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() == 1) {
                FlowManage.getInstance(activity).SetAnimationViewData(jSONObject.getJSONArray("animationAdData"));
            }
            if (Ad_SharedPref.getInteger(AdConstValue.App_MyAppCustAdStatus, 0).intValue() == 1) {
                FlowManage.getInstance(activity).SetMoreAppsCustomNativeData(jSONObject.getJSONArray("myAppCustomeAd"));
            }
            MoveToNext(activity, true, getdatalistner);
        } catch (Exception e) {
            e.printStackTrace();
            MoveToNext(activity, false, getdatalistner);
            Toast.makeText(this, "" + e.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFirebaseRemoteConfig(Activity activity, String str, JSONObject jSONObject, getDataListner getdatalistner) {
        mmyCallback1 = getdatalistner;
        try {
            FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
            firebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(3600L).build());
            firebaseRemoteConfig.setDefaultsAsync(R$xml.remote_config_defaults);
            firebaseRemoteConfig.fetchAndActivate().addOnFailureListener(new g0(this, activity, jSONObject, getdatalistner)).addOnCompleteListener(activity, new d0(this, activity, jSONObject, str, getdatalistner));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowAdmobInterAdsFlow(Activity activity, getDataListner getdatalistner) {
        try {
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                isLoadAndShowInterAds(activity, getdatalistner);
            } else {
                isLoadAndShowInterAds1(activity, getdatalistner);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void isLoadAndShowAppOpenAds(Activity activity, getDataListner getdatalistner) {
        try {
            AppOpenAd.load(activity, Ad_SharedPref.getString(AdConstValue.AdMob_AppOpen, ""), new AdRequest.Builder().build(), new m0(activity, getdatalistner));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowAppOpenAds1(Activity activity, getDataListner getdatalistner) {
        try {
            AppOpenAd.load(activity, Ad_SharedPref.getString(AdConstValue.AdMob_AppOpen1, ""), new AdRequest.Builder().build(), new s0(activity, getdatalistner));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void isLoadAndShowAppOpenAdsFlow(Activity activity, getDataListner getdatalistner) {
        try {
            if (Ad_SharedPref.getBoolean(AdConstValue.isAdmobType, false)) {
                isLoadAndShowAppOpenAds(activity, getdatalistner);
            } else {
                isLoadAndShowAppOpenAds1(activity, getdatalistner);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowFBInterAds(Activity activity, getDataListner getdatalistner) {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Facebook_On_Off, 0).intValue() == 1) {
                InterstitialAd interstitialAd = new InterstitialAd(activity, Ad_SharedPref.getString(AdConstValue.Facebook_Interstitial, ""));
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new i(activity, getdatalistner, interstitialAd)).build());
            } else {
                if (Ad_SharedPref.getInteger(AdConstValue.App_CustomAdStatus, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.App_CustomInterstitialStatus, 0).intValue() != 1 || FlowManage.myCustomViewList.size() == 0) {
                    MyFileApp.isInterstitialAdsShowing = false;
                    MySplashCallBack(activity);
                    return;
                }
                CustomViewModel myCustomView = FlowManage.getMyCustomView();
                if (myCustomView != null) {
                    MyFileApp.isInterstitialAdsShowing = true;
                    CustomIntViewActivity.newIntent(activity, getdatalistner, myCustomView);
                } else {
                    MyFileApp.isInterstitialAdsShowing = false;
                    MySplashCallBack(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void isLoadAndShowInterAds(Activity activity, getDataListner getdatalistner) {
        try {
            com.google.android.gms.ads.interstitial.InterstitialAd.load(activity, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial, ""), new AdRequest.Builder().build(), new x0(activity, getdatalistner));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void isLoadAndShowInterAds1(Activity activity, getDataListner getdatalistner) {
        try {
            com.google.android.gms.ads.interstitial.InterstitialAd.load(activity, Ad_SharedPref.getString(AdConstValue.AdMob_Interstitial1, ""), new AdRequest.Builder().build(), new f(activity, getdatalistner));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ADSinit(Activity activity, String str, String str2, String str3, String str4, getDataListner getdatalistner) {
        this.mactivity = activity;
        this.versionCode = str;
        this.versionName = str2;
        this.packageName = str3;
        this.FirebaseRemoteAppId = str4;
        mmyCallback1 = getdatalistner;
        try {
            if (!FlowManage.isNetworkAvailable(activity)) {
                Dialog dialog2 = new Dialog(activity);
                dialog = dialog2;
                dialog2.setCancelable(false);
                View viewInflate = getLayoutInflater().inflate(R$layout.ad_no_internet_retry_layout, (ViewGroup) null);
                dialog.setContentView(viewInflate);
                Button button = (Button) viewInflate.findViewById(R$id.retry_buttton);
                ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_close);
                if (!activity.isFinishing()) {
                    dialog.show();
                }
                Window window = dialog.getWindow();
                window.setLayout(-1, -2);
                window.setBackgroundDrawable(new ColorDrawable(0));
                button.setOnClickListener(new o(activity, this, getdatalistner, str, str3, str4));
                imageView.setOnClickListener(new r(this));
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            SecureText secureText = new SecureText(getApplicationContext(), getResources().getString(R$string.word));
            ((APIInterface) APIClient.getClient(secureText.decrypt(this, secureText.EncryptToFinalTransferText(CryptUtil.decrypt(this, "2EHcYye1Jk97BVU7HTitH5vUlGzEMdQoE5yVxmZ6b0tA3DrevDRM8IwbX20Utr4dTLxwyvjifc8=")))).create(APIInterface.class)).doCall().enqueue(new a0(activity, this, getdatalistner, str, str4, str3));
        } catch (Exception e10) {
            e10.printStackTrace();
            Toast.makeText(this, "" + e10.getMessage(), 1).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            launchSomeActivity = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new l(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
