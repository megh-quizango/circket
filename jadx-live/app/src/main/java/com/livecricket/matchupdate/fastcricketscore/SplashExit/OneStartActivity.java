package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import a4.g;
import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.ads.NativeAdLayout;
import com.google.android.material.bottomsheet.e;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import com.personal.sdk.R$style;
import d0.c;
import k3.h;
import n4.d;
import p4.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class OneStartActivity extends AppCompatActivity {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1666j = false;
    public LottieAnimationView k;
    public RelativeLayout l;

    public static void r(OneStartActivity oneStartActivity) {
        e eVar = new e(oneStartActivity, R$style.AD_CustomBottomSheetDialogTheme);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(eVar.getWindow().getAttributes());
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.windowAnimations = R$style.AD_DialogAnimation;
        eVar.getWindow().setAttributes(layoutParams);
        eVar.setCancelable(true);
        eVar.setCancelable(true);
        eVar.getWindow().setBackgroundDrawableResource(R.color.transparent);
        if (eVar.f1174j == null) {
            eVar.d();
        }
        eVar.f1174j.q(3);
        eVar.setContentView(com.livecricket.matchupdate.fastcricketscore.R.layout.ad_exit_dialog);
        if (!oneStartActivity.isFinishing()) {
            eVar.show();
        }
        TextView textView = (TextView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.tvExit);
        TextView textView2 = (TextView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.btn_exit);
        TextView textView3 = (TextView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.no);
        LinearLayout linearLayout = (LinearLayout) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.llExit1);
        LinearLayout linearLayout2 = (LinearLayout) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.llExit);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(0);
        if (Ad_SharedPref.getInteger(AdConstValue.Exit_Dialog_Ads_Status, 0).intValue() == 1) {
            if (Ad_SharedPref.getInteger(AdConstValue.Native_Banner_OnCreate_Resume_Status, 0).intValue() == 1) {
                FlowManage.getInstance(oneStartActivity).showOnResumeNativeView(oneStartActivity, (NativeAdLayout) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_container), (ImageView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_space_img), false, FlowManage.NATIVE_BIG);
            } else {
                FlowManage.getInstance(oneStartActivity).showNativeView(oneStartActivity, (NativeAdLayout) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_container), (ImageView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_space_img), false, FlowManage.NATIVE_BIG);
            }
        } else if (Ad_SharedPref.getInteger(AdConstValue.Exit_Dialog_Ads_Status, 0).intValue() == 2) {
            FlowManage.showMoreAppsCustomNativeAd(oneStartActivity, (NativeAdLayout) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_container), (ImageView) eVar.findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_space_img), false, FlowManage.NATIVE_BIG);
        } else {
            linearLayout.setVisibility(0);
            linearLayout2.setVisibility(8);
        }
        textView2.setOnClickListener(new n4.e(eVar, oneStartActivity, 0));
        textView3.setOnClickListener(new e2.e(eVar, 1));
        textView.setOnClickListener(new n4.e(eVar, oneStartActivity, 1));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.f1666j) {
            r(this);
            return;
        }
        if (AppSharedPref.getBoolean(AdConstValue.isPlayStoreRateDialogCheck, false)) {
            s();
            return;
        }
        this.f1666j = true;
        AppSharedPref.putBoolean(AdConstValue.isPlayStoreRateDialogCheck, true);
        g gVar = new g(this, 23);
        Context applicationContext = getApplicationContext();
        if (applicationContext == null) {
            applicationContext = this;
        }
        c cVar = new c(new h(applicationContext));
        cVar.q().addOnCompleteListener(new l0.h(cVar, this, gVar, 8));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(com.livecricket.matchupdate.fastcricketscore.R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 24));
        setContentView(com.livecricket.matchupdate.fastcricketscore.R.layout.activity_one_start);
        p4.c.b(this);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_container), (ImageView) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_space_img), true, FlowManage.NATIVE_BIG);
        this.k = (LottieAnimationView) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.ivAnimationAd);
        this.l = (RelativeLayout) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.llAnimationAd);
        if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            this.l.setVisibility(0);
        } else {
            this.l.setVisibility(4);
        }
        this.k.setOnClickListener(new d(this, 0));
        findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.ivStart).setOnClickListener(new d(this, 1));
        findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.ivRate).setOnClickListener(new d(this, 2));
        findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.ivPrivacy).setOnClickListener(new d(this, 3));
        findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.ivShare).setOnClickListener(new d(this, 4));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_container), (ImageView) findViewById(com.livecricket.matchupdate.fastcricketscore.R.id.native_space_img), true, FlowManage.NATIVE_BIG);
    }

    public final void s() {
        if (Ad_SharedPref.getInteger(AdConstValue.RatingDialog_Count, 0).intValue() == 0 || AppSharedPref.getBoolean(AdConstValue.isRateDialogCheck, false)) {
            this.f1666j = true;
            r(this);
            return;
        }
        this.f1666j = true;
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.RatingDialog_Count, 0).intValue();
        int iIntValue2 = AppSharedPref.getInteger(AdConstValue.App_RatingDialogCurrentCount, 0).intValue();
        if (iIntValue2 <= 0 || iIntValue2 % iIntValue != 0) {
            AppSharedPref.putInteger(AdConstValue.App_RatingDialogCurrentCount, Integer.valueOf(iIntValue2 + 1));
            r(this);
        } else {
            try {
                AppSharedPref.putInteger(AdConstValue.App_RatingDialogCurrentCount, 0);
                j.b(this);
            } catch (Exception unused) {
            }
        }
    }
}
