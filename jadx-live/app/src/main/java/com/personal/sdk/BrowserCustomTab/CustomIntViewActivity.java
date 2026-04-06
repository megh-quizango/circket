package com.personal.sdk.BrowserCustomTab;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.webkit.ProxyConfig;
import com.bumptech.glide.c;
import com.bumptech.glide.m;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import com.personal.sdk.MyCallback;
import com.personal.sdk.MyFileApp;
import com.personal.sdk.R$id;
import com.personal.sdk.R$layout;
import com.personal.sdk.getDataListner;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CustomIntViewActivity extends AppCompatActivity {
    public static CustomViewModel customViewModel;
    public static int isCountDownTime;
    public static MyCallback myCallback;
    public static getDataListner myCallback1;
    private LinearLayout ImgClose;
    private ImageView intImage;
    private RelativeLayout int_bg;

    public static void closeAd(Activity activity) {
        try {
            MyFileApp.isInterstitialAdsShowing = false;
            MyCallback myCallback2 = myCallback;
            if (myCallback2 != null) {
                myCallback2.callbackCall();
                myCallback = null;
            } else {
                getDataListner getdatalistner = myCallback1;
                if (getdatalistner != null) {
                    getdatalistner.onSuccess();
                }
            }
            activity.finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void newIntent(Activity activity, MyCallback myCallback2, CustomViewModel customViewModel2) {
        try {
            customViewModel = customViewModel2;
            myCallback = myCallback2;
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Inter_Redirect, 0).intValue() != 1) {
                activity.startActivity(new Intent(activity, (Class<?>) CustomIntViewActivity.class));
            } else if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                activity.startActivity(new Intent(activity, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            } else {
                activity.startActivity(new Intent(activity, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showQurecaLink(Activity activity) {
        try {
            if (customViewModel.getC_url().contains(ProxyConfig.MATCH_HTTP)) {
                FlowManage.openChromeCustomTabUrl(activity, customViewModel.getC_url());
                return;
            }
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + customViewModel.getC_url())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Link_Showing, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.Qureca_Inter_Redirect, 0).intValue() != 0) {
                closeAd(this);
                return;
            }
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                startActivity(new Intent(this, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            } else {
                startActivity(new Intent(this, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        if (Build.VERSION.SDK_INT < 26) {
            setRequestedOrientation(1);
        }
        setContentView(R$layout.ad_custom_inter);
        try {
            if (customViewModel == null) {
                closeAd(this);
                return;
            }
            try {
                this.int_bg = (RelativeLayout) findViewById(R$id.int_bg);
                this.intImage = (ImageView) findViewById(R$id.intImage);
                this.ImgClose = (LinearLayout) findViewById(R$id.ImgClose);
                ((m) c.b(this).c(this).m(customViewModel.get_C_interstitial_image()).d(p.f2525a)).x(this.intImage);
                findViewById(R$id.int_bg).setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.BrowserCustomTab.CustomIntViewActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        CustomIntViewActivity.showQurecaLink(CustomIntViewActivity.this);
                    }
                });
                findViewById(R$id.ImgClose).setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.BrowserCustomTab.CustomIntViewActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Link_Showing, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.Qureca_Inter_Redirect, 0).intValue() != 0) {
                            CustomIntViewActivity.closeAd(CustomIntViewActivity.this);
                            return;
                        }
                        if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                            CustomIntViewActivity.this.startActivity(new Intent(CustomIntViewActivity.this, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", CustomIntViewActivity.customViewModel.getC_url()));
                        } else {
                            CustomIntViewActivity.this.startActivity(new Intent(CustomIntViewActivity.this, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", CustomIntViewActivity.customViewModel.getC_url()));
                        }
                        CustomIntViewActivity.this.finish();
                    }
                });
            } catch (Exception unused) {
                closeAd(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            MyFileApp.isInterstitialAdsShowing = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void newIntent(Activity activity, getDataListner getdatalistner, CustomViewModel customViewModel2) {
        try {
            customViewModel = customViewModel2;
            myCallback1 = getdatalistner;
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Inter_Redirect, 0).intValue() == 1) {
                if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                    activity.startActivity(new Intent(activity, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
                    return;
                } else {
                    activity.startActivity(new Intent(activity, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
                    return;
                }
            }
            activity.startActivity(new Intent(activity, (Class<?>) CustomIntViewActivity.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
