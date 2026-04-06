package com.livecricket.matchupdate.fastcricketscore.Activity;

import a4.e;
import a4.f;
import a4.k;
import android.os.Bundle;
import android.widget.ImageView;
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
public class PredictionListActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1588t = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1589j;
    public String k;
    public TextView l;
    public RecyclerView m;
    public TextView n;
    public ArrayList o;
    public ArrayList p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f1590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1591r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RelativeLayout f1592s;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 20));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 9));
        setContentView(R.layout.don_activity_prediction_list);
        if (Ad_SharedPref.getString(AdConstValue.Extra_App_Ads, "").contains(ExifInterface.GPS_MEASUREMENT_3D)) {
            findViewById(R.id.frame_banner).setVisibility(0);
            FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        } else {
            findViewById(R.id.frame_banner).setVisibility(8);
        }
        findViewById(R.id.img_back).setOnClickListener(new b4.a(this, 10));
        this.f1589j = getIntent().getStringExtra("prediction_list");
        this.k = getIntent().getStringExtra("prediction_title");
        this.l = (TextView) findViewById(R.id.txt_title);
        this.m = (RecyclerView) findViewById(R.id.predictionRecyclerView);
        this.n = (TextView) findViewById(R.id.placeHolder);
        this.l.setText(this.k);
        String[] strArrSplit = this.f1589j.split(",");
        this.m.setLayoutManager(new LinearLayoutManager(this, 1, false));
        if (strArrSplit.length != 0) {
            this.n.setVisibility(8);
            this.m.setVisibility(0);
            k kVar = new k(this, strArrSplit, this.k);
            e eVar = new e();
            eVar.b = R.layout.don_item_facebook_native_ad_outline;
            eVar.c = R.id.ad_container;
            eVar.f135a = 2;
            f fVar = new f(kVar);
            f.b = eVar;
            this.m.setAdapter(fVar);
        } else {
            this.n.setVisibility(0);
            this.m.setVisibility(8);
        }
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.f1590q = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1592s = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1592s.setVisibility(4);
            return;
        }
        this.f1592s.setVisibility(0);
        while (this.o.size() < 4) {
            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                AnimationViewModel animationViewModel = arrayList2.get(i10);
                i10++;
                this.o.add(animationViewModel);
                if (this.o.size() >= 4) {
                    break;
                }
            }
        }
        Collections.shuffle(this.o);
        this.p.addAll(this.o);
        c.e(getApplicationContext()).m(((AnimationViewModel) this.o.get(0)).getAnima_logourl()).x(this.f1590q);
        this.f1590q.setOnClickListener(new b(this, 11, this));
        this.p.remove(0);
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
