package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity;

import a4.g;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import b4.b;
import b4.j;
import b4.k;
import c4.a;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.squads.FragmentAwaySquad;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.squads.FragmentHomeSquad;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SquadsActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f1624v = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1625j;
    public ArrayList k;
    public ImageView l;
    public long m = 0;
    public RelativeLayout n;
    public int o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f1626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f1627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1628s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f1629t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public q4.a f1630u;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new g(this, 5));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.ipl_activity_squads, (ViewGroup) null, false);
        int i10 = R.id.banner;
        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
            i10 = R.id.img_back;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i10);
            if (imageView != null) {
                i10 = R.id.ivAnimationAd;
                if (((ImageView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                    i10 = R.id.llAnimationAd;
                    if (((RelativeLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                        i10 = R.id.tabs_home;
                        TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewInflate, i10);
                        if (tabLayout != null) {
                            i10 = R.id.toolbar;
                            if (((RelativeLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                i10 = R.id.txt_title;
                                if (((TextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                    i10 = R.id.viewPager_summary;
                                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewInflate, i10);
                                    if (viewPager != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                        this.f1630u = new q4.a(relativeLayout, imageView, tabLayout, viewPager, 0);
                                        setContentView(relativeLayout);
                                        this.f1626q = getIntent().getStringExtra("HomeName");
                                        this.f1627r = getIntent().getStringExtra("AwayName");
                                        this.o = getIntent().getIntExtra("HomeId", 0);
                                        this.p = getIntent().getIntExtra("AwayId", 0);
                                        this.f1628s = (ArrayList) getIntent().getSerializableExtra("PlayerList");
                                        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
                                        a aVar = new a(getSupportFragmentManager());
                                        this.f1629t = aVar;
                                        FragmentHomeSquad fragmentHomeSquad = new FragmentHomeSquad();
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putInt("homeId", this.o);
                                        bundle2.putSerializable("playerList", this.f1628s);
                                        fragmentHomeSquad.setArguments(bundle2);
                                        aVar.a(fragmentHomeSquad, this.f1626q);
                                        a aVar2 = this.f1629t;
                                        FragmentAwaySquad fragmentAwaySquad = new FragmentAwaySquad();
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putInt("awayId", this.p);
                                        bundle3.putSerializable("playerList", this.f1628s);
                                        fragmentAwaySquad.setArguments(bundle3);
                                        aVar2.a(fragmentAwaySquad, this.f1627r);
                                        this.f1630u.n.setOffscreenPageLimit(2);
                                        this.f1630u.n.setAdapter(this.f1629t);
                                        q4.a aVar3 = this.f1630u;
                                        aVar3.m.setupWithViewPager(aVar3.n);
                                        this.f1630u.m.setTabTextColors(TabLayout.f(ContextCompat.getColor(this, R.color.white), ContextCompat.getColor(this, R.color.white)));
                                        this.f1630u.n.addOnPageChangeListener(new k(this));
                                        this.f1630u.l.setOnClickListener(new j(this, 0));
                                        Typeface font = ResourcesCompat.getFont(this, R.font.google_sans_medium);
                                        TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.ipl_col_typeface, (ViewGroup) null);
                                        textView.setText(this.f1626q);
                                        textView.setTypeface(font);
                                        TabLayout.a aVarH = this.f1630u.m.h(0);
                                        aVarH.e = textView;
                                        aVarH.a();
                                        TextView textView2 = (TextView) LayoutInflater.from(this).inflate(R.layout.ipl_col_typeface, (ViewGroup) null);
                                        textView2.setText(this.f1627r);
                                        textView2.setTypeface(font);
                                        TabLayout.a aVarH2 = this.f1630u.m.h(1);
                                        aVarH2.e = textView2;
                                        aVarH2.a();
                                        this.f1625j = new ArrayList();
                                        this.k = new ArrayList();
                                        this.l = (ImageView) findViewById(R.id.ivAnimationAd);
                                        this.n = (RelativeLayout) findViewById(R.id.llAnimationAd);
                                        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
                                            this.n.setVisibility(4);
                                            return;
                                        }
                                        this.n.setVisibility(0);
                                        while (this.f1625j.size() < 4) {
                                            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                                            int size = arrayList2.size();
                                            int i11 = 0;
                                            while (i11 < size) {
                                                AnimationViewModel animationViewModel = arrayList2.get(i11);
                                                i11++;
                                                this.f1625j.add(animationViewModel);
                                                if (this.f1625j.size() >= 4) {
                                                    break;
                                                }
                                            }
                                        }
                                        Collections.shuffle(this.f1625j);
                                        this.k.addAll(this.f1625j);
                                        c.e(getApplicationContext()).m(((AnimationViewModel) this.f1625j.get(0)).getAnima_logourl()).x(this.l);
                                        this.l.setOnClickListener(new b(this, 1, this));
                                        this.k.remove(0);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
