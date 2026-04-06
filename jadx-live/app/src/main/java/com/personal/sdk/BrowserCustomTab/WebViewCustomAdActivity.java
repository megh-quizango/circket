package com.personal.sdk.BrowserCustomTab;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.BaseSplashActivity;
import com.personal.sdk.FlowManage;
import com.personal.sdk.MyCallback;
import com.personal.sdk.MyFileApp;
import com.personal.sdk.R$id;
import com.personal.sdk.R$layout;
import com.personal.sdk.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class WebViewCustomAdActivity extends AppCompatActivity {
    private LinearLayout ImgClose;
    private String browseUrl = "";
    private boolean isCountDown = false;
    private boolean isCountDownFinish = false;
    private boolean isMoveToNext = false;
    private ImageView ivClose;
    private LinearLayout llClose;
    private RelativeLayout rlClose;
    private TextView textViewTimer;
    private WebView webView;

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAd() {
        try {
            if (!this.isCountDownFinish && Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0).intValue() != 0) {
                return;
            }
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
                    startActivity(new Intent(this, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", myCustomView.getC_url()));
                } else {
                    startActivity(new Intent(this, (Class<?>) WebViewCustomAdActivity.class).putExtra("browseUrl", this.browseUrl));
                }
            }
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initView() {
        try {
            this.ImgClose = (LinearLayout) findViewById(R$id.ImgClose);
            this.webView = (WebView) findViewById(R$id.webView);
            this.textViewTimer = (TextView) findViewById(R$id.textViewTimer);
            this.ivClose = (ImageView) findViewById(R$id.ivClose);
            this.llClose = (LinearLayout) findViewById(R$id.llClose);
            this.rlClose = (RelativeLayout) findViewById(R$id.rlClose);
            ((TextView) findViewById(R$id.tvAd)).setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Background_Color, "FFFFFF"))));
            ((CardView) findViewById(R$id.Card1)).setCardBackgroundColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Background_Color, "FFFFFF")));
            ((TextView) findViewById(R$id.tvAd)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Text_Color, "000000")));
            ((TextView) findViewById(R$id.textViewTimer)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Text_Color, "000000")));
            ((TextView) findViewById(R$id.tvSkip)).setTextColor(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Text_Color, "000000")));
            ((ImageView) findViewById(R$id.ivClose)).setColorFilter(Color.parseColor("#" + Ad_SharedPref.getString(AdConstValue.Qureca_Text_Color, "000000")), PorterDuff.Mode.SRC_IN);
            if (Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0).intValue() != 0) {
                this.rlClose.setVisibility(0);
                this.llClose.setVisibility(8);
            } else {
                this.rlClose.setVisibility(8);
                this.llClose.setVisibility(0);
            }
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
                WebSettings settings = this.webView.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setUseWideViewPort(true);
                settings.setLoadWithOverviewMode(true);
                settings.setBuiltInZoomControls(true);
                settings.setDisplayZoomControls(false);
                settings.setDomStorageEnabled(true);
                this.webView.setWebViewClient(new WebViewClient());
                this.webView.loadUrl(this.browseUrl);
                this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.personal.sdk.BrowserCustomTab.WebViewCustomAdActivity.1
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i11) {
                        if (i11 != 100) {
                            WebViewCustomAdActivity.this.ImgClose.setVisibility(4);
                            FlowManage.isShowingInterstitialAdDialog(WebViewCustomAdActivity.this);
                        } else {
                            FlowManage.isDismissInterstitialAdDialog(WebViewCustomAdActivity.this);
                            WebViewCustomAdActivity.this.ImgClose.setVisibility(0);
                            WebViewCustomAdActivity.this.startCountdown();
                        }
                    }
                });
            } else {
                CustomIntViewActivity.isCountDownTime = 0;
                this.isMoveToNext = true;
                this.isCountDownFinish = true;
                closeAd();
            }
            this.ImgClose.setOnClickListener(new View.OnClickListener() { // from class: com.personal.sdk.BrowserCustomTab.WebViewCustomAdActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WebViewCustomAdActivity.this.closeAd();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCountdown() {
        try {
            if (this.isCountDown || this.isCountDownFinish || Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0).intValue() == 0) {
                return;
            }
            this.ivClose.setVisibility(8);
            this.textViewTimer.setVisibility(0);
            this.rlClose.setVisibility(0);
            this.llClose.setVisibility(8);
            new CountDownTimer(Ad_SharedPref.getInteger(AdConstValue.Qureca_Countdown, 0).intValue() * 1000, 1000L) { // from class: com.personal.sdk.BrowserCustomTab.WebViewCustomAdActivity.3
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    WebViewCustomAdActivity.this.isCountDown = false;
                    WebViewCustomAdActivity.this.isCountDownFinish = true;
                    WebViewCustomAdActivity.this.ivClose.setVisibility(0);
                    WebViewCustomAdActivity.this.textViewTimer.setVisibility(8);
                    WebViewCustomAdActivity.this.rlClose.setVisibility(8);
                    WebViewCustomAdActivity.this.llClose.setVisibility(0);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j10) {
                    WebViewCustomAdActivity.this.isCountDown = true;
                    WebViewCustomAdActivity.this.isCountDownFinish = false;
                    WebViewCustomAdActivity.this.textViewTimer.setText(String.valueOf(j10 / 1000));
                }
            }.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        closeAd();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        if (Build.VERSION.SDK_INT < 26) {
            setRequestedOrientation(1);
        }
        setContentView(R$layout.activity_web_view_custom_ad);
        initView();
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
}
