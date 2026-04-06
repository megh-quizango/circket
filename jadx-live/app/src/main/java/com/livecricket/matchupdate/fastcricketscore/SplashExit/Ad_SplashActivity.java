package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import a4.g;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.BaseSplashActivity;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Ad_SplashActivity extends BaseSplashActivity {
    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void gotoHome() {
        if (AppSharedPref.getBoolean(AdConstValue.IsAppPurchase, false) && Ad_SharedPref.getString(AdConstValue.InApp_Purchase_AdsShow_Status, "").equalsIgnoreCase("0")) {
            Ad_SharedPref.putInteger(AdConstValue.app_adShowStatus, 0);
            Ad_SharedPref.putInteger(AdConstValue.AnimationAdStatus, 0);
            Ad_SharedPref.putInteger(AdConstValue.App_MyAppCustAdStatus, 0);
            Ad_SharedPref.putString(AdConstValue.InApp_Purchase_Status, "0");
            Ad_SharedPref.putString(AdConstValue.App_Screen, "0");
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 0);
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 0);
        } else if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_AdsShow_Status, "").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            Ad_SharedPref.putString(AdConstValue.App_Screen, "123");
            Ad_SharedPref.putInteger(AdConstValue.Exit_Dialog_Ads_Status, 1);
            Ad_SharedPref.putInteger(AdConstValue.Extra_Screen_Status, 1);
        }
        if (Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) && !AppSharedPref.getBoolean(AdConstValue.isCheckPrivacy, false)) {
            startActivity(new Intent(this, (Class<?>) Privacy_Policy_Activity.class));
        } else if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            startActivity(new Intent(this, (Class<?>) InApp_Purchase_Activity.class).putExtra("isActivityFinishToBack", ExifInterface.GPS_MEASUREMENT_2D));
        } else if (Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains(ExifInterface.GPS_MEASUREMENT_2D)) {
            startActivity(new Intent(this, (Class<?>) SwipeScreenActivity.class));
        } else if (Ad_SharedPref.getInteger(AdConstValue.Extra_Screen_Status, 0).intValue() == 1) {
            startActivity(new Intent(this, (Class<?>) Extra_Country.class));
        } else {
            startActivity(new Intent(this, (Class<?>) OneStartActivity.class));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        setRequestedOrientation(1);
    }

    public int getCurrentVersionCode() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public String getCurrentVersionName() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.personal.sdk.BaseSplashActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 21));
        setContentView(R.layout.ad_activity_splash);
        AppSharedPref.init(this);
        ADSinit(this, String.valueOf(getCurrentVersionCode()), getCurrentVersionName(), getPackageName(), getResources().getString(R.string.firebase_remote_appId), new g(this, 19));
    }

    public void setLocale(String str) {
        Locale locale = new Locale(str);
        Locale.setDefault(locale);
        Configuration configuration = new Configuration();
        configuration.locale = locale;
        Resources resources = getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
