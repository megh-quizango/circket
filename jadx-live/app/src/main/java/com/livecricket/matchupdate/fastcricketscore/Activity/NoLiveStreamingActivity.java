package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;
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
import z3.h;
import z3.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class NoLiveStreamingActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1583t = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ProgressBar f1584j;
    public ImageView k;
    public TextView n;
    public ImageView o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1585q;
    public String l = "";
    public String m = "";
    public long p = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f1586r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1587s = new ArrayList();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 19));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 8));
        setContentView(R.layout.activity_no_live_streaming);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        this.k = (ImageView) findViewById(R.id.ivMoreAppBanner);
        this.f1584j = (ProgressBar) findViewById(R.id.probar);
        this.n = (TextView) findViewById(R.id.titlename);
        this.f1586r = new ArrayList();
        this.f1587s = new ArrayList();
        this.o = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1585q = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1585q.setVisibility(4);
        } else {
            this.f1585q.setVisibility(0);
            while (this.f1586r.size() < 4) {
                ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    AnimationViewModel animationViewModel = arrayList2.get(i10);
                    i10++;
                    this.f1586r.add(animationViewModel);
                    if (this.f1586r.size() >= 4) {
                        break;
                    }
                }
            }
            Collections.shuffle(this.f1586r);
            this.f1587s.addAll(this.f1586r);
            c.e(getApplicationContext()).m(((AnimationViewModel) this.f1586r.get(0)).getAnima_logourl()).x(this.o);
            this.o.setOnClickListener(new b(this, 10, this));
            this.f1587s.remove(0);
        }
        if (getIntent().getExtras() != null) {
            this.l = getIntent().getExtras().getString("league_name") + "";
            this.m = getIntent().getExtras().getString("league_banner") + "";
            this.n.setText(this.l);
        }
        if (this.m.isEmpty()) {
            this.f1584j.setVisibility(8);
            c.b(this).c(this).l(Integer.valueOf(R.drawable.dk_no_more_banner)).x(this.k);
        } else {
            c.b(this).c(this).m(this.m).z(new h(this, 1)).x(this.k);
        }
        findViewById(R.id.tv_continue).setOnClickListener(new k(this, 0));
        findViewById(R.id.backapp).setOnClickListener(new k(this, 1));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
