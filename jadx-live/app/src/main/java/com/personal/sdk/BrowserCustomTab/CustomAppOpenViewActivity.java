package com.personal.sdk.BrowserCustomTab;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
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
import l0.o;
import l0.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CustomAppOpenViewActivity extends AppCompatActivity {
    public static Activity activity;
    private static Boolean callback = Boolean.FALSE;
    public static CustomViewModel customViewModel;
    public static MyCallback myCallback;
    private static getDataListner myCallback1;
    private int ResentAdShowing = 0;
    private ImageView appOpenImg;
    private LinearLayout appOpen_bg;
    private ImageView iv_myapp_logo;
    private LinearLayout ll_continue_app;
    private TextView txt_myapp_name;

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAd() {
        try {
            MyFileApp.isSplashAppOpenIsShowing = false;
            MyFileApp.visibleCustomView = false;
            finish();
            if (this.ResentAdShowing != 1) {
                if (callback.booleanValue()) {
                    myCallback1.onSuccess();
                    callback = Boolean.FALSE;
                }
                MyCallback myCallback2 = myCallback;
                if (myCallback2 != null) {
                    myCallback2.callbackCall();
                    myCallback = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void newIntent(Activity activity2, Boolean bool, getDataListner getdatalistner, CustomViewModel customViewModel2) {
        try {
            activity = activity2;
            customViewModel = customViewModel2;
            myCallback1 = getdatalistner;
            callback = Boolean.TRUE;
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_AppOpen_Redirect, 0).intValue() != 1) {
                activity.startActivity(new Intent(activity, (Class<?>) CustomAppOpenViewActivity.class).putExtra("ResentAdShowing", 0));
            } else if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                activity2.startActivity(new Intent(activity2, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            } else {
                activity2.startActivity(new Intent(activity2, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", customViewModel.getC_url()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showQrecaLink(Activity activity2) {
        try {
            String c_url = customViewModel.getC_url();
            if (!c_url.contains(ProxyConfig.MATCH_HTTP)) {
                activity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(c_url))));
            } else {
                FlowManage.getInstance(activity2);
                FlowManage.openChromeCustomTabUrl(activity2, customViewModel.getC_url());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Link_Showing, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.Qureca_AppOpen_Redirect, 0).intValue() != 0) {
                closeAd();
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
        setContentView(R$layout.ad_custom_appopen);
        try {
            this.appOpen_bg = (LinearLayout) findViewById(R$id.appOpen_bg);
            this.ll_continue_app = (LinearLayout) findViewById(R$id.ll_continue_app);
            this.iv_myapp_logo = (ImageView) findViewById(R$id.iv_myapp_logo);
            this.txt_myapp_name = (TextView) findViewById(R$id.txt_myapp_name);
            this.appOpenImg = (ImageView) findViewById(R$id.appOpenImg);
            if (getIntent().getExtras() != null) {
                this.ResentAdShowing = getIntent().getExtras().getInt("ResentAdShowing", 0);
            }
            m mVarM = c.b(this).c(this).m(customViewModel.get_app_logo());
            o oVar = p.f2525a;
            ((m) mVarM.d(oVar)).x(this.iv_myapp_logo);
            this.txt_myapp_name.setText(customViewModel.getC_Name());
            ((m) c.b(this).c(this).m(customViewModel.getC_appopen_image()).d(oVar)).x(this.appOpenImg);
            this.appOpen_bg.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.BrowserCustomTab.CustomAppOpenViewActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CustomAppOpenViewActivity.showQrecaLink(CustomAppOpenViewActivity.this);
                }
            });
            this.ll_continue_app.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.BrowserCustomTab.CustomAppOpenViewActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Link_Showing, 0).intValue() != 1 || Ad_SharedPref.getInteger(AdConstValue.Qureca_AppOpen_Redirect, 0).intValue() != 0) {
                        CustomAppOpenViewActivity.this.closeAd();
                        return;
                    }
                    if (Ad_SharedPref.getInteger(AdConstValue.Qureca_WebView_Redirect, 0).intValue() == 1) {
                        CustomAppOpenViewActivity.this.startActivity(new Intent(CustomAppOpenViewActivity.this, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", CustomAppOpenViewActivity.customViewModel.getC_url()));
                    } else {
                        CustomAppOpenViewActivity.this.startActivity(new Intent(CustomAppOpenViewActivity.this, (Class<?>) CustomTabActivity.class).putExtra("browseUrl", CustomAppOpenViewActivity.customViewModel.getC_url()));
                    }
                    CustomAppOpenViewActivity.this.finish();
                }
            });
            MyFileApp.visibleCustomView = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            MyFileApp.isSplashAppOpenIsShowing = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void newIntent(Activity activity2, CustomViewModel customViewModel2, int i10) {
        try {
            activity = activity2;
            customViewModel = customViewModel2;
            activity2.startActivity(new Intent(activity, (Class<?>) CustomAppOpenViewActivity.class).putExtra("ResentAdShowing", i10));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
