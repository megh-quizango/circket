package com.personal.sdk.BrowserCustomTab;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.BaseSplashActivity;
import com.personal.sdk.FlowManage;
import com.personal.sdk.MyCallback;
import com.personal.sdk.MyFileApp;
import com.personal.sdk.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CustomTabActivity extends Activity {
    public static final String REFRESH_ACTION = "CustomTabActivity.action_refresh";
    private BroadcastReceiver redirectReceiver;
    private boolean shouldCloseCustomTab = true;
    private String browseUrl = "";
    private boolean isMoveToNext = false;

    private void unregisterAndFinish() {
        try {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.redirectReceiver);
            if (this.isMoveToNext) {
                CustomIntViewActivity.isCountDownTime = 0;
                this.isMoveToNext = false;
                MyFileApp.isInterstitialAdsShowing = false;
                MyFileApp.isSplashAppOpenIsShowing = false;
                MyFileApp.visibleCustomView = false;
                MyCallback myCallback = FlowManage.myCallback1;
                if (myCallback != null) {
                    myCallback.callbackCall();
                    FlowManage.myCallback1 = null;
                } else if (BaseSplashActivity.mmyCallback1 != null) {
                    r0.b(this);
                    BaseSplashActivity.mmyCallback1.onSuccess();
                    BaseSplashActivity.mmyCallback1 = null;
                }
            } else {
                CustomViewModel myCustomView = FlowManage.getMyCustomView();
                if (myCustomView != null) {
                    startActivity(new Intent(this, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", myCustomView.getC_url()));
                } else {
                    startActivity(new Intent(this, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", this.browseUrl));
                }
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (getIntent().getExtras() != null) {
                this.browseUrl = getIntent().getExtras().getString("browseUrl");
                if (Ad_SharedPref.getInteger(AdConstValue.Qureca_PageShowCount, 0).intValue() != 0) {
                    int iIntValue = Ad_SharedPref.getInteger(AdConstValue.Qureca_PageShowCount, 0).intValue();
                    int i10 = CustomIntViewActivity.isCountDownTime;
                    if (iIntValue == i10) {
                        CustomIntViewActivity.isCountDownTime = 0;
                        this.isMoveToNext = true;
                    } else {
                        CustomIntViewActivity.isCountDownTime = i10 + 1;
                        this.isMoveToNext = false;
                    }
                } else {
                    CustomIntViewActivity.isCountDownTime = 0;
                    this.isMoveToNext = true;
                }
            } else {
                CustomIntViewActivity.isCountDownTime = 0;
                this.isMoveToNext = true;
            }
            String str = RedirectActivity.CUSTOM_TAB_REDIRECT_ACTION;
            if (str.equals(getIntent().getAction())) {
                finish();
                return;
            }
            if (bundle == null) {
                if (FlowManage.isAppInstalled(this, "com.android.chrome")) {
                    CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                    builder.setToolbarColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "66bb6a")));
                    CustomTabsIntent customTabsIntentBuild = builder.build();
                    customTabsIntentBuild.intent.setPackage("com.android.chrome");
                    customTabsIntentBuild.intent.setFlags(268435456);
                    customTabsIntentBuild.launchUrl(this, Uri.parse(this.browseUrl));
                } else {
                    CustomTabsIntent.Builder builder2 = new CustomTabsIntent.Builder();
                    builder2.setToolbarColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Toolbar_Color, "66bb6a")));
                    CustomTabsIntent customTabsIntentBuild2 = builder2.build();
                    customTabsIntentBuild2.intent.setFlags(268435456);
                    customTabsIntentBuild2.launchUrl(this, Uri.parse(this.browseUrl));
                }
                this.shouldCloseCustomTab = false;
                this.redirectReceiver = new BroadcastReceiver() { // from class: com.personal.sdk.BrowserCustomTab.CustomTabActivity.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        Intent intent2 = new Intent(CustomTabActivity.this, (Class<?>) CustomTabActivity.class);
                        intent2.setAction(CustomTabActivity.REFRESH_ACTION);
                        intent2.addFlags(603979776);
                        CustomTabActivity.this.startActivity(intent2);
                    }
                };
                LocalBroadcastManager.getInstance(this).registerReceiver(this.redirectReceiver, new IntentFilter(str));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        try {
            if (REFRESH_ACTION.equals(intent.getAction())) {
                LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(RedirectActivity.DESTROY_ACTION));
                unregisterAndFinish();
            } else if (RedirectActivity.CUSTOM_TAB_REDIRECT_ACTION.equals(intent.getAction())) {
                unregisterAndFinish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            if (this.shouldCloseCustomTab) {
                unregisterAndFinish();
            }
            this.shouldCloseCustomTab = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
