package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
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
public class PredictionViewActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f1593s = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1594j;
    public String k;
    public ImageView l;
    public TextView m;
    public ArrayList n;
    public ArrayList o;
    public ImageView p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f1595q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RelativeLayout f1596r;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 21));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 10));
        setContentView(R.layout.don_activity_prediction_view);
        findViewById(R.id.img_back).setOnClickListener(new b4.a(this, 11));
        this.f1594j = getIntent().getStringExtra("prediction_image");
        this.k = getIntent().getStringExtra("prediction_name");
        this.l = (ImageView) findViewById(R.id.img_banner);
        this.m = (TextView) findViewById(R.id.txt_title);
        c.b(this).c(this).m(this.f1594j).x(this.l);
        this.m.setText(this.k);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1596r = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1596r.setVisibility(4);
            return;
        }
        this.f1596r.setVisibility(0);
        while (this.n.size() < 4) {
            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                AnimationViewModel animationViewModel = arrayList2.get(i10);
                i10++;
                this.n.add(animationViewModel);
                if (this.n.size() >= 4) {
                    break;
                }
            }
        }
        Collections.shuffle(this.n);
        this.o.addAll(this.n);
        c.e(getApplicationContext()).m(((AnimationViewModel) this.n.get(0)).getAnima_logourl()).x(this.p);
        this.p.setOnClickListener(new b(this, 12, this));
        this.o.remove(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
