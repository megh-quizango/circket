package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity;

import a4.g;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import b4.b;
import b4.d;
import b4.e;
import c4.a;
import com.bumptech.glide.m;
import com.facebook.ads.NativeAdLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentLiveMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentRecentMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.home.FragmentUpcomingMatch;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home.MatchFix;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import d0.c;
import java.util.ArrayList;
import java.util.Collections;
import l0.p;
import retrofit2.Call;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class HomeCricActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f1613j;
    public ApiInterface k;
    public c l;
    public Call m;
    public g n;
    public g o;
    public g p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f1614q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f1618u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f1619v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageView f1620w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RelativeLayout f1622y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f1615r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f1616s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f1617t = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f1621x = 0;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new e(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.ipl_activity_cric_start, (ViewGroup) null, false);
        int i10 = R.id.app_bar_start;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i10);
        if (viewFindChildViewById == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewFindChildViewById;
        int i11 = R.id.contain_cric_start;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(viewFindChildViewById, i11);
        if (viewFindChildViewById2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i11)));
        }
        int i12 = R.id.img_loading_spinner;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i12);
        if (imageView != null) {
            i12 = R.id.ivAnimationAd;
            if (((ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                i12 = R.id.ivBack;
                if (((ImageView) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                    i12 = R.id.llAnimationAd;
                    if (((RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                        i12 = R.id.small_native;
                        if (((LinearLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                            i12 = R.id.tabs_home;
                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i12);
                            if (tabLayout != null) {
                                i12 = R.id.titlename;
                                if (((TextView) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                                    i12 = R.id.toolbar;
                                    if (((RelativeLayout) ViewBindings.findChildViewById(viewFindChildViewById2, i12)) != null) {
                                        i12 = R.id.viewPager;
                                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewFindChildViewById2, i12);
                                        if (viewPager != null) {
                                            RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                            this.l = new c(17, relativeLayout, new c(18, coordinatorLayout, new q4.a((RelativeLayout) viewFindChildViewById2, imageView, tabLayout, viewPager, 1)));
                                            setContentView(relativeLayout);
                                            this.f1618u = new ArrayList();
                                            this.f1619v = new ArrayList();
                                            this.f1620w = (ImageView) findViewById(R.id.ivAnimationAd);
                                            this.f1622y = (RelativeLayout) findViewById(R.id.llAnimationAd);
                                            if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
                                                this.f1622y.setVisibility(4);
                                            } else {
                                                this.f1622y.setVisibility(0);
                                                while (this.f1618u.size() < 4) {
                                                    ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                                                    int size = arrayList2.size();
                                                    int i13 = 0;
                                                    while (i13 < size) {
                                                        AnimationViewModel animationViewModel = arrayList2.get(i13);
                                                        i13++;
                                                        this.f1618u.add(animationViewModel);
                                                        if (this.f1618u.size() >= 4) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                Collections.shuffle(this.f1618u);
                                                this.f1619v.addAll(this.f1618u);
                                                com.bumptech.glide.c.e(getApplicationContext()).m(((AnimationViewModel) this.f1618u.get(0)).getAnima_logourl()).x(this.f1620w);
                                                this.f1620w.setOnClickListener(new b(this, 0, this));
                                                this.f1619v.remove(0);
                                            }
                                            this.k = (ApiInterface) i4.a.a().create(ApiInterface.class);
                                            this.f1614q = getIntent().getStringExtra("type");
                                            a aVar = new a(getSupportFragmentManager());
                                            this.f1613j = aVar;
                                            aVar.a(new FragmentRecentMatch(), "Recent");
                                            this.f1613j.a(new FragmentLiveMatch(), "Live");
                                            this.f1613j.a(new FragmentUpcomingMatch(), "Upcoming");
                                            q4.a aVar2 = (q4.a) ((c) this.l.l).l;
                                            ViewPager viewPager2 = aVar2.n;
                                            viewPager2.setAdapter(this.f1613j);
                                            viewPager2.setOffscreenPageLimit(3);
                                            aVar2.m.setupWithViewPager(viewPager2);
                                            Typeface font = ResourcesCompat.getFont(this, R.font.google_sans_medium);
                                            String[] strArr = {"Recent", "Live", "Upcoming"};
                                            for (int i14 = 0; i14 < 3; i14++) {
                                                TextView textView = (TextView) View.inflate(this, R.layout.ipl_col_typeface, null);
                                                textView.setText(strArr[i14]);
                                                textView.setTypeface(font);
                                                TabLayout.a aVarH = ((q4.a) ((c) this.l.l).l).m.h(i14);
                                                aVarH.e = textView;
                                                aVarH.a();
                                            }
                                            r();
                                            viewPager2.addOnPageChangeListener(new d(this));
                                            if (FirebaseAnalytics.Param.SCORE.equals(this.f1614q)) {
                                                ((q4.a) ((c) this.l.l).l).n.setCurrentItem(0);
                                            } else if ("live".equals(this.f1614q)) {
                                                ((q4.a) ((c) this.l.l).l).n.setCurrentItem(1);
                                            } else if ("upcoming".equals(this.f1614q)) {
                                                ((q4.a) ((c) this.l.l).l).n.setCurrentItem(2);
                                            }
                                            r();
                                            findViewById(R.id.ivBack).setOnClickListener(new b4.a(this, 0));
                                            FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById2.getResources().getResourceName(i12)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.cric_start, menu);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Call call = this.m;
        if (call != null) {
            call.cancel();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_refresh) {
            return super.onOptionsItemSelected(menuItem);
        }
        r();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }

    public final void r() {
        ((q4.a) ((c) this.l.l).l).l.setVisibility(0);
        ((m) com.bumptech.glide.c.b(this).c(this).l(Integer.valueOf(R.drawable.loading_spinner)).d(p.f2525a)).x(((q4.a) ((c) this.l.l).l).l);
        Call<MatchFix> fixturesList = this.k.getFixturesList("30", "30", "30");
        this.m = fixturesList;
        fixturesList.enqueue(new e(this));
    }
}
