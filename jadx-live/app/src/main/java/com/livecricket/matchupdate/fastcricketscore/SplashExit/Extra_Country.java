package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;
import java.util.Collections;
import p4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Extra_Country extends AppCompatActivity {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f1662r = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f1663j;
    public ArrayList k;
    public ArrayList m;
    public ArrayList n;
    public ImageView o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1664q;
    public String l = "";
    public long p = 0;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new n4.a(this, 2));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 22));
        setContentView(R.layout.activity_country);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rvList);
        this.f1663j = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.k = new ArrayList();
        d dVar = new d();
        dVar.f2877a = R.drawable.ic_ic_usa;
        dVar.b = "USA";
        dVar.c = false;
        this.k.add(dVar);
        d dVar2 = new d();
        dVar2.f2877a = R.drawable.ic_ic_germany;
        dVar2.b = "Germany";
        dVar2.c = false;
        this.k.add(dVar2);
        d dVar3 = new d();
        dVar3.f2877a = R.drawable.ic_ic_india;
        dVar3.b = "India";
        dVar3.c = false;
        this.k.add(dVar3);
        d dVar4 = new d();
        dVar4.f2877a = R.drawable.ic_ic_france;
        dVar4.b = "France";
        dVar4.c = false;
        this.k.add(dVar4);
        d dVar5 = new d();
        dVar5.f2877a = R.drawable.ic_ic_russia;
        dVar5.b = "Russia";
        dVar5.c = false;
        this.k.add(dVar5);
        d dVar6 = new d();
        dVar6.f2877a = R.drawable.ic_ic_china;
        dVar6.b = "China";
        dVar6.c = false;
        this.k.add(dVar6);
        d dVar7 = new d();
        dVar7.f2877a = R.drawable.ic_ic_japan;
        dVar7.b = "Japan";
        dVar7.c = false;
        this.k.add(dVar7);
        d dVar8 = new d();
        dVar8.f2877a = R.drawable.ic_ic_spain;
        dVar8.b = "Spain";
        dVar8.c = false;
        this.k.add(dVar8);
        d dVar9 = new d();
        dVar9.f2877a = R.drawable.ic_ic_perish;
        dVar9.b = "Perish";
        dVar9.c = false;
        this.k.add(dVar9);
        d dVar10 = new d();
        dVar10.f2877a = R.drawable.ic_ic_portugal;
        dVar10.b = "Portugal";
        dVar10.c = false;
        this.k.add(dVar10);
        d dVar11 = new d();
        dVar11.f2877a = R.drawable.ic_ic_turki;
        dVar11.b = "Turki";
        dVar11.c = false;
        this.k.add(dVar11);
        d dVar12 = new d();
        dVar12.f2877a = R.drawable.ic_ic_korea;
        dVar12.b = "Korea";
        dVar12.c = false;
        this.k.add(dVar12);
        this.f1663j.setAdapter(new o4.d(this, this.k, new n4.a(this, 0)));
        findViewById(R.id.ivContinueBtn).setOnClickListener(new b4.a(this, 2));
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = (ImageView) findViewById(R.id.ivAnimationAd);
        this.f1664q = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            this.f1664q.setVisibility(4);
            return;
        }
        this.f1664q.setVisibility(0);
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
        this.o.setOnClickListener(new b4.b(this, 3, this));
        this.n.remove(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
