package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.app.Activity;
import android.os.Bundle;
import android.text.Html;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.CompoundButtonCompat;
import b4.c;
import b4.j;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.NativeAdLayout;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.FlowManage;
import java.util.concurrent.atomic.AtomicBoolean;
import n3.h;
import n3.i;
import n4.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Privacy_Policy_Activity extends Activity {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f1667u = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f1668j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TextView f1669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CheckBox f1670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f1671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f1672t = new AtomicBoolean(false);

    @Override // android.app.Activity
    public final void onBackPressed() {
        finishAffinity();
        System.exit(0);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 25));
        setContentView(R.layout.activity_ad_privacy_policy);
        FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        new h();
        i iVar = new i();
        zzj zzjVarZzb = zza.zza(this).zzb();
        zzjVarZzb.requestConsentInfoUpdate(this, iVar, new l0.h(this, this, zzjVarZzb, 6, false), new c(27));
        if (zzjVarZzb.canRequestAds() && !this.f1672t.getAndSet(true)) {
            MobileAds.initialize(this);
            AudienceNetworkAds.initialize(this);
        }
        this.l = (TextView) findViewById(R.id.tvCheck);
        this.f1671s = (LinearLayout) findViewById(R.id.llCheckBox);
        this.f1668j = (TextView) findViewById(R.id.ivTextPrivacy);
        this.k = (TextView) findViewById(R.id.tv_agree);
        this.f1670r = (CheckBox) findViewById(R.id.cb_check1);
        this.m = (TextView) findViewById(R.id.tvGooglePlayServices);
        this.n = (TextView) findViewById(R.id.tvAdmob);
        this.o = (TextView) findViewById(R.id.tvFirebase);
        this.p = (TextView) findViewById(R.id.tvFacebook);
        this.f1669q = (TextView) findViewById(R.id.tvOneSignal);
        this.f1668j.setText(Html.fromHtml("<u>.Privacy policy</u>"));
        if (AppSharedPref.getBoolean(AdConstValue.isCheckPrivacy, false)) {
            this.f1670r.setChecked(true);
            CompoundButtonCompat.setButtonTintList(this.f1670r, ContextCompat.getColorStateList(this, R.color.checkbox_filter_tint));
            this.l.setTextColor(getResources().getColor(R.color.white));
            this.f1670r.setClickable(false);
            this.f1670r.setEnabled(false);
            this.f1670r.setFocusable(false);
            this.k.setBackgroundResource(R.drawable.ic_ad_bg_btn_pressed);
            this.k.setTextColor(getResources().getColor(R.color.app_color));
        } else {
            this.f1670r.setChecked(false);
            CompoundButtonCompat.setButtonTintList(this.f1670r, ContextCompat.getColorStateList(this, R.color.checkbox_filter_tint));
            this.l.setTextColor(getResources().getColor(R.color.white));
            this.f1670r.setClickable(true);
            this.f1670r.setEnabled(true);
            this.f1670r.setFocusable(true);
            this.k.setBackgroundResource(R.drawable.ic_ad_bg_btn_normal);
            this.k.setTextColor(getResources().getColor(R.color.app_color));
        }
        this.f1668j.setOnClickListener(new f(this, 0));
        int i10 = 1;
        this.f1670r.setOnCheckedChangeListener(new j2.a(this, i10));
        this.m.setOnClickListener(new f(this, i10));
        this.n.setOnClickListener(new f(this, 2));
        this.o.setOnClickListener(new f(this, 3));
        this.p.setOnClickListener(new f(this, 4));
        this.f1669q.setOnClickListener(new f(this, 5));
        this.k.setOnClickListener(new j(this, 5));
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
    }
}
