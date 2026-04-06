package com.livecricket.matchupdate.fastcricketscore.Activity;

import a4.o;
import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b4.j;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;
import java.util.Collections;
import o3.x;
import q.a;
import z3.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class TournamentListActivity extends Activity {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1597t = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f1598j;
    public o k;
    public TextView l;
    public LinearLayout m;
    public ProgressBar n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ImageView f1599q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RelativeLayout f1601s;
    public final ArrayList o = new ArrayList();
    public final ArrayList p = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1600r = 0;

    @Override // android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new x(this, 22));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        DatabaseReference reference;
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 11));
        setContentView(R.layout.activity_tournament_list);
        TextView textView = (TextView) findViewById(R.id.titlename);
        this.l = textView;
        textView.setSelected(true);
        this.n = (ProgressBar) findViewById(R.id.progressbar);
        this.m = (LinearLayout) findViewById(R.id.llBanner);
        findViewById(R.id.backapp).setOnClickListener(new j(this, 6));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvList);
        this.f1598j = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.n.setVisibility(0);
        try {
            reference = FirebaseDatabase.getInstance(Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api, "")).getReference(Ad_SharedPref.getString(AdConstValue.App_Live_Streaming_Api_Name, ""));
        } catch (Exception e) {
            e.printStackTrace();
            reference = null;
        }
        if (reference != null) {
            reference.addListenerForSingleValueEvent(new l(this));
        }
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 0) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
        ArrayList arrayList2 = this.o;
        arrayList2.clear();
        ArrayList arrayList3 = this.p;
        arrayList3.clear();
        this.f1599q = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1601s = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1601s.setVisibility(4);
        } else {
            this.f1601s.setVisibility(0);
            while (arrayList2.size() < 4) {
                ArrayList<AnimationViewModel> arrayList4 = FlowManage.myAnimationViewList;
                int size = arrayList4.size();
                int i10 = 0;
                while (i10 < size) {
                    AnimationViewModel animationViewModel = arrayList4.get(i10);
                    i10++;
                    arrayList2.add(animationViewModel);
                    if (arrayList2.size() >= 4) {
                        break;
                    }
                }
            }
            Collections.shuffle(arrayList2);
            arrayList3.addAll(arrayList2);
            c.e(getApplicationContext()).m(((AnimationViewModel) arrayList2.get(0)).getAnima_logourl()).x(this.f1599q);
            this.f1599q.setOnClickListener(new e4.a(2, this, this));
        }
        p4.c.b(this);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 0) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
            FlowManage.getInstance(this).showOnResumeBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
    }
}
