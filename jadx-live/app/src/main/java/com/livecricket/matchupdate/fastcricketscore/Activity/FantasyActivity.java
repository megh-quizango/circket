package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b4.b;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.Service.ApiServicesFantasy;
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
public class FantasyActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f1563r = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f1564j;
    public TextView k;
    public ProgressBar l;
    public ArrayList m;
    public ArrayList n;
    public ImageView o;
    public long p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1565q;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 11));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 5));
        setContentView(R.layout.don_activity_fantasy);
        if (Ad_SharedPref.getString(AdConstValue.Extra_App_Ads, "").contains(ExifInterface.GPS_MEASUREMENT_3D)) {
            findViewById(R.id.frame_banner).setVisibility(0);
            FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        } else {
            findViewById(R.id.frame_banner).setVisibility(8);
        }
        findViewById(R.id.ivBack).setOnClickListener(new b4.a(this, 9));
        this.f1564j = (RecyclerView) findViewById(R.id.predictionRecyclerView);
        this.k = (TextView) findViewById(R.id.placeHolder);
        this.l = (ProgressBar) findViewById(R.id.progress_circular);
        this.f1564j.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.l.setVisibility(0);
        try {
            ApiServicesFantasy.getPrediction().subscribeWith(new z3.a(this));
        } catch (Exception e) {
            e.printStackTrace();
            this.l.setVisibility(8);
            this.k.setVisibility(0);
            this.f1564j.setVisibility(8);
        }
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1565q = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1565q.setVisibility(4);
            return;
        }
        this.f1565q.setVisibility(0);
        while (this.m.size() < 4) {
            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                AnimationViewModel animationViewModel = arrayList2.get(i10);
                i10++;
                this.m.add(animationViewModel);
                if (this.m.size() >= 4) {
                    break;
                }
            }
        }
        Collections.shuffle(this.m);
        this.n.addAll(this.m);
        c.e(getApplicationContext()).m(((AnimationViewModel) this.m.get(0)).getAnima_logourl()).x(this.o);
        this.o.setOnClickListener(new b(this, 6, this));
        this.n.remove(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (!Ad_SharedPref.getString(AdConstValue.Extra_App_Ads, "").contains(ExifInterface.GPS_MEASUREMENT_3D)) {
            findViewById(R.id.frame_banner).setVisibility(8);
        } else {
            findViewById(R.id.frame_banner).setVisibility(0);
            FlowManage.getInstance(this).showOnResumeBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
    }
}
