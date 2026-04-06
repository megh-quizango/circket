package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import b4.b;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;
import java.util.Collections;
import o3.x;
import q.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class FirstPageActivity extends AppCompatActivity {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1566j;
    public ArrayList k;
    public ImageView l;
    public long m = 0;
    public RelativeLayout n;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 18));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 6));
        setContentView(R.layout.activity_start);
        this.f1566j = new ArrayList();
        this.k = new ArrayList();
        this.l = (ImageView) findViewById(R.id.ivAnimationAd);
        this.n = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.n.setVisibility(4);
        } else {
            this.n.setVisibility(0);
            while (this.f1566j.size() < 4) {
                ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    AnimationViewModel animationViewModel = arrayList2.get(i10);
                    i10++;
                    this.f1566j.add(animationViewModel);
                    if (this.f1566j.size() >= 4) {
                        break;
                    }
                }
            }
            Collections.shuffle(this.f1566j);
            this.k.addAll(this.f1566j);
            c.e(getApplicationContext()).m(((AnimationViewModel) this.f1566j.get(0)).getAnima_logourl()).x(this.l);
            this.l.setOnClickListener(new b(this, 7, this));
            this.k.remove(0);
        }
        if (Ad_SharedPref.getString(AdConstValue.App_Fantasy_Screen, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            findViewById(R.id.ivFantasy).setVisibility(0);
        } else {
            findViewById(R.id.ivFantasy).setVisibility(8);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_Live_Streaming_Status, 0).intValue() >= 1) {
            findViewById(R.id.liveTv).setVisibility(0);
        } else {
            findViewById(R.id.liveTv).setVisibility(8);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_Live_Streaming_Status, 0).intValue() < 1 || !Ad_SharedPref.getString(AdConstValue.App_Fantasy_Screen, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            findViewById(R.id.ad_main2).setVisibility(8);
            findViewById(R.id.llBottomBanner).setVisibility(8);
            findViewById(R.id.llBottomNative).setVisibility(0);
            FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        } else {
            findViewById(R.id.ad_main2).setVisibility(0);
            findViewById(R.id.llBottomBanner).setVisibility(0);
            findViewById(R.id.llBottomNative).setVisibility(8);
            FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container2), (ImageView) findViewById(R.id.native_space_img2), false, FlowManage.NATIVE_MEDIUM);
            FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
        findViewById(R.id.liveTv).setOnClickListener(new z3.b(this, 0));
        findViewById(R.id.livescore).setOnClickListener(new z3.b(this, 1));
        findViewById(R.id.ivFantasy).setOnClickListener(new z3.b(this, 2));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (Ad_SharedPref.getInteger(AdConstValue.App_Live_Streaming_Status, 0).intValue() < 1 || !Ad_SharedPref.getString(AdConstValue.App_Fantasy_Screen, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            findViewById(R.id.ad_main2).setVisibility(8);
            findViewById(R.id.llBottomBanner).setVisibility(8);
            findViewById(R.id.llBottomNative).setVisibility(0);
            FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
            return;
        }
        findViewById(R.id.ad_main2).setVisibility(0);
        findViewById(R.id.llBottomBanner).setVisibility(0);
        findViewById(R.id.llBottomNative).setVisibility(8);
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container2), (ImageView) findViewById(R.id.native_space_img2), false, FlowManage.NATIVE_MEDIUM);
        FlowManage.getInstance(this).showOnResumeBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
    }
}
