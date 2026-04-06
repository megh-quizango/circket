package com.personal.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.google.gson.JsonObject;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f1707j;
    public final /* synthetic */ Activity k;
    public final /* synthetic */ String l;
    public final /* synthetic */ getDataListner m;
    public final /* synthetic */ String n;
    public final /* synthetic */ BaseSplashActivity o;

    public a0(Activity activity, BaseSplashActivity baseSplashActivity, getDataListner getdatalistner, String str, String str2, String str3) {
        this.o = baseSplashActivity;
        this.f1707j = str;
        this.k = activity;
        this.l = str2;
        this.m = getdatalistner;
        this.n = str3;
    }

    @Override // retrofit2.Callback
    public final void onFailure(Call call, Throwable th) {
        BaseSplashActivity baseSplashActivity = this.o;
        boolean zIsNetworkAvailable = FlowManage.isNetworkAvailable(baseSplashActivity);
        Activity activity = this.k;
        if (zIsNetworkAvailable) {
            BaseSplashActivity.MoveToNext(activity, false, this.m);
            return;
        }
        Dialog dialog = new Dialog(activity);
        BaseSplashActivity.dialog = dialog;
        dialog.setCancelable(false);
        View viewInflate = baseSplashActivity.getLayoutInflater().inflate(R$layout.ad_no_internet_retry_layout, (ViewGroup) null);
        BaseSplashActivity.dialog.setContentView(viewInflate);
        Button button = (Button) viewInflate.findViewById(R$id.retry_buttton);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_close);
        BaseSplashActivity.dialog.show();
        Window window = BaseSplashActivity.dialog.getWindow();
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        button.setOnClickListener(new u(this));
        imageView.setOnClickListener(new x(this));
    }

    @Override // retrofit2.Callback
    public final void onResponse(Call call, Response response) {
        BaseSplashActivity baseSplashActivity = this.o;
        try {
            baseSplashActivity.status1 = ((JsonObject) response.body()).get(NotificationCompat.CATEGORY_STATUS).getAsBoolean();
            JSONObject jSONObject = new JSONObject(((JsonObject) response.body()).get("data").toString());
            String string = "0";
            FlowManage.app_updateAppDialogStatus = Integer.parseInt(jSONObject.getString("app_updateAppDialogStatus").isEmpty() ? "0" : jSONObject.getString("app_updateAppDialogStatus"));
            FlowManage.app_versionCode = jSONObject.getString("app_versionCode").isEmpty() ? "0" : jSONObject.getString("app_versionCode");
            int i10 = FlowManage.app_updateAppDialogStatus;
            Activity activity = this.k;
            if (i10 == 1 && baseSplashActivity.checkUpdate(Integer.parseInt(this.f1707j), FlowManage.app_versionCode)) {
                FlowManage.getInstance(baseSplashActivity).showUpdateDialog("https://play.google.com/store/apps/details?id=" + activity.getPackageName(), baseSplashActivity);
                return;
            }
            String str = AdConstValue.app_adShowStatus;
            if (!jSONObject.getString("app_adShowStatus").isEmpty()) {
                string = jSONObject.getString("app_adShowStatus");
            }
            Ad_SharedPref.putInteger(str, Integer.valueOf(Integer.parseInt(string)));
            Ad_SharedPref.putInteger(AdConstValue.app_adLiveMode, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_adLiveMode"))));
            Ad_SharedPref.putInteger(AdConstValue.App_LaunchScreen, Integer.valueOf(Integer.parseInt(jSONObject.getString("App_LaunchScreen"))));
            Ad_SharedPref.putInteger(AdConstValue.AppOpen_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("AppOpen_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.AppOpen_Splash_Setting, Integer.valueOf(Integer.parseInt(jSONObject.getString("AppOpen_Splash_Setting"))));
            Ad_SharedPref.putInteger(AdConstValue.Forward_Inter_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Forward_Inter_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.ForwardClick, Integer.valueOf(Integer.parseInt(jSONObject.getString("ForwardClick"))));
            Ad_SharedPref.putInteger(AdConstValue.ForwardTimer, Integer.valueOf(Integer.parseInt(jSONObject.getString("ForwardTimer"))));
            Ad_SharedPref.putInteger(AdConstValue.Back_Inter_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Back_Inter_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.BackClick, Integer.valueOf(Integer.parseInt(jSONObject.getString("BackClick"))));
            Ad_SharedPref.putInteger(AdConstValue.BackTimer, Integer.valueOf(Integer.parseInt(jSONObject.getString("BackTimer"))));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdFrontClick, Integer.valueOf(Integer.parseInt(jSONObject.getString("App_CustomAdFrontClick"))));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdBackClick, Integer.valueOf(Integer.parseInt(jSONObject.getString("App_CustomAdBackClick"))));
            Ad_SharedPref.putInteger(AdConstValue.Native_Rectangle_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Native_Rectangle_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Native_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Native_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Native_Timer, Integer.valueOf(Integer.parseInt(jSONObject.getString("Native_Timer"))));
            Ad_SharedPref.putInteger(AdConstValue.Banner_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Banner_Status"))));
            Ad_SharedPref.putString(AdConstValue.PrivacyPolicy_URL, jSONObject.getString("PrivacyPolicy_URL"));
            Ad_SharedPref.putInteger(AdConstValue.RatingDialog_Count, Integer.valueOf(Integer.parseInt(jSONObject.getString("RatingDialog_Count"))));
            Ad_SharedPref.putInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Native_Banner_OnCreate_Resume_Status"))));
            Ad_SharedPref.putString(AdConstValue.app_nativeBGColor, jSONObject.getString("app_nativeBGColor"));
            Ad_SharedPref.putString(AdConstValue.app_nativeTitleColor, jSONObject.getString("app_nativeTitleColor"));
            Ad_SharedPref.putString(AdConstValue.app_nativeDisColor, jSONObject.getString("app_nativeDisColor"));
            Ad_SharedPref.putString(AdConstValue.app_nativeButtonColor, jSONObject.getString("app_nativeButtonColor"));
            Ad_SharedPref.putString(AdConstValue.app_nativeButtonTextColor, jSONObject.getString("app_nativeButtonTextColor"));
            Ad_SharedPref.putString(AdConstValue.app_spaceBoxColor, jSONObject.getString("app_spaceBoxColor"));
            Ad_SharedPref.putString(AdConstValue.App_Screen, jSONObject.getString("App_Screen"));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAdStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_customAdStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomAppOpenStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_customAppOpenStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomInterstitialStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_customInterstitialStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.App_CustomNativeBannerStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_customNativeBannerStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.Native_Button_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Native_Button_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.AnimationAdStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("animationAdStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.App_RedirectStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_redirectStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.Redirect_Skip, Integer.valueOf(Integer.parseInt(jSONObject.getString("Redirect_Skip"))));
            Ad_SharedPref.putInteger(AdConstValue.App_MyAppCustAdStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("app_myAppCustAdStatus"))));
            Ad_SharedPref.putInteger(AdConstValue.Review_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Review_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Exit_Dialog_Ads_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Inter_Redirect, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_Inter_Redirect"))));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_AppOpen_Redirect, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_AppOpen_Redirect"))));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Link_Showing, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_Link_Showing"))));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_WebView_Redirect, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_WebView_Redirect"))));
            Ad_SharedPref.putString(AdConstValue.Qureca_Background_Color, jSONObject.getString("Qureca_Background_Color"));
            Ad_SharedPref.putString(AdConstValue.Qureca_Text_Color, jSONObject.getString("Qureca_Text_Color"));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_Countdown, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_Countdown"))));
            Ad_SharedPref.putString(AdConstValue.Qureca_Toolbar_Color, jSONObject.getString("Qureca_Toolbar_Color"));
            Ad_SharedPref.putInteger(AdConstValue.Qureca_PageShowCount, Integer.valueOf(Integer.parseInt(jSONObject.getString("Qureca_PageShowCount"))));
            Ad_SharedPref.putInteger(AdConstValue.FirebaseRemoteConfigStatus, Integer.valueOf(Integer.parseInt(jSONObject.getString("FirebaseRemoteConfigStatus"))));
            Ad_SharedPref.putString(AdConstValue.AdmobType, jSONObject.getString("AdmobType"));
            Ad_SharedPref.putInteger(AdConstValue.Facebook_On_Off, Integer.valueOf(Integer.parseInt(jSONObject.getString("Facebook_On_Off"))));
            Ad_SharedPref.putInteger(AdConstValue.FacebookFailToAdmob, Integer.valueOf(Integer.parseInt(jSONObject.getString("FacebookFailToAdmob"))));
            Ad_SharedPref.putInteger(AdConstValue.Reward_Video_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Reward_Video_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Collapsible_Banner_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Collapsible_Banner_Status"))));
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("Extra_Screen_Status"))));
            Ad_SharedPref.putString(AdConstValue.Cricket_Players, jSONObject.getString("Cricket_Players"));
            Ad_SharedPref.putString(AdConstValue.Cricket_Tournament, jSONObject.getString("Cricket_Tournament"));
            Ad_SharedPref.putString(AdConstValue.Extra_App_Ads, jSONObject.getString("Extra_App_Ads"));
            Ad_SharedPref.putString(AdConstValue.Start_Screen_Status, jSONObject.getString("Start_Screen_Status"));
            Ad_SharedPref.putString(AdConstValue.App_Fantasy_Screen, jSONObject.getString("App_Fantasy_Screen"));
            Ad_SharedPref.putString(AdConstValue.App_Fantasy_Base_Url, jSONObject.getString("App_Fantasy_Base_Url"));
            Ad_SharedPref.putString(AdConstValue.App_Not_Streaming_Status, jSONObject.getString("App_Not_Streaming_Status"));
            Ad_SharedPref.putInteger(AdConstValue.App_Live_Streaming_Status, Integer.valueOf(Integer.parseInt(jSONObject.getString("App_Live_Streaming_Status"))));
            Ad_SharedPref.putString(AdConstValue.App_Live_Streaming_Api, jSONObject.getString("App_Live_Streaming_Api"));
            Ad_SharedPref.putString(AdConstValue.App_Live_Streaming_Api_Name, jSONObject.getString("App_Live_Streaming_Api_Name"));
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Status, jSONObject.getString("InApp_Purchase_Status"));
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Product_Id, jSONObject.getString("InApp_Purchase_Product_Id"));
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_AdsShow_Status, jSONObject.getString("InApp_Purchase_AdsShow_Status"));
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Amount, jSONObject.getString("InApp_Purchase_Amount"));
            int iIntValue = Ad_SharedPref.getInteger(AdConstValue.FirebaseRemoteConfigStatus, 0).intValue();
            getDataListner getdatalistner = this.m;
            if (iIntValue == 1) {
                baseSplashActivity.getFirebaseRemoteConfig(activity, this.l, jSONObject, getdatalistner);
            } else {
                baseSplashActivity.disPlayAds(activity, jSONObject, Ad_SharedPref.getString(AdConstValue.AdmobType, ""), getdatalistner);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(baseSplashActivity, "" + e.getMessage(), 0).show();
        }
    }
}
