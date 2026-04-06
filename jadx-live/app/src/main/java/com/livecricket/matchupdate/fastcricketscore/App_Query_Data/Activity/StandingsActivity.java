package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import b4.n;
import com.bumptech.glide.m;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.StandingsActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ApiClient.ApiInterface;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import h4.c;
import i4.a;
import java.util.ArrayList;
import java.util.Collections;
import l0.p;
import q4.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class StandingsActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f1631s = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1632j;
    public ArrayList k;
    public ImageView l;
    public RelativeLayout n;
    public c o;
    public ApiInterface p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f1634r;
    public long m = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f1633q = "";

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new n(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.ipl_activity_standings, (ViewGroup) null, false);
        int i10 = R.id.btn_try_again;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(viewInflate, i10);
        if (appCompatButton != null) {
            i10 = R.id.card_match_item;
            if (((CardView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                i10 = R.id.img_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i10);
                if (imageView != null) {
                    i10 = R.id.img_loading_spinner;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i10);
                    if (appCompatImageView != null) {
                        i10 = R.id.ivAnimationAd;
                        if (((ImageView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                            i10 = R.id.layout_action_bar;
                            if (((RelativeLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                i10 = R.id.layout_no_internet;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                                if (linearLayout != null) {
                                    i10 = R.id.layout_not_available;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                                    if (linearLayout2 != null) {
                                        i10 = R.id.layout_point_table;
                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                                        if (linearLayout3 != null) {
                                            i10 = R.id.llAnimationAd;
                                            if (((RelativeLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                i10 = R.id.recyclerView_standings;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i10);
                                                if (recyclerView != null) {
                                                    i10 = R.id.small_native;
                                                    if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                        i10 = R.id.tv_bounce_point;
                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                        if (appCompatTextView != null) {
                                                            i10 = R.id.tv_draw;
                                                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                            if (appCompatTextView2 != null) {
                                                                i10 = R.id.tv_lost;
                                                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                if (appCompatTextView3 != null) {
                                                                    i10 = R.id.tv_matches;
                                                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                    if (appCompatTextView4 != null) {
                                                                        i10 = R.id.tv_net_runrate;
                                                                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                        if (appCompatTextView5 != null) {
                                                                            i10 = R.id.tv_no_result;
                                                                            AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                            if (appCompatTextView6 != null) {
                                                                                i10 = R.id.tv_team_nm;
                                                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                    i10 = R.id.tv_team_point;
                                                                                    AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                    if (appCompatTextView7 != null) {
                                                                                        i10 = R.id.tv_tied;
                                                                                        AppCompatTextView appCompatTextView8 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                        if (appCompatTextView8 != null) {
                                                                                            i10 = R.id.tv_won;
                                                                                            AppCompatTextView appCompatTextView9 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                            if (appCompatTextView9 != null) {
                                                                                                i10 = R.id.txt_title;
                                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                if (textView != null) {
                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                                                                                    this.f1634r = new b(relativeLayout, appCompatButton, imageView, appCompatImageView, linearLayout, linearLayout2, linearLayout3, recyclerView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9, textView);
                                                                                                    setContentView(relativeLayout);
                                                                                                    this.p = (ApiInterface) a.a().create(ApiInterface.class);
                                                                                                    this.f1633q = getIntent().getStringExtra("competitionId");
                                                                                                    this.f1634r.A.setText(getIntent().getStringExtra("series_name"));
                                                                                                    RecyclerView recyclerView2 = this.f1634r.f2931q;
                                                                                                    recyclerView2.setLayoutManager(new LinearLayoutManager(this, 1, false));
                                                                                                    recyclerView2.setItemAnimator(new DefaultItemAnimator());
                                                                                                    recyclerView2.setHasFixedSize(true);
                                                                                                    c cVar = new c(this);
                                                                                                    this.o = cVar;
                                                                                                    recyclerView2.setAdapter(cVar);
                                                                                                    final int i11 = 0;
                                                                                                    this.f1634r.l.setOnClickListener(new View.OnClickListener(this) { // from class: b4.l
                                                                                                        public final /* synthetic */ StandingsActivity k;

                                                                                                        {
                                                                                                            this.k = this;
                                                                                                        }

                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                        public final void onClick(View view) {
                                                                                                            int i12 = i11;
                                                                                                            StandingsActivity standingsActivity = this.k;
                                                                                                            switch (i12) {
                                                                                                                case 0:
                                                                                                                    int i13 = StandingsActivity.f1631s;
                                                                                                                    standingsActivity.onBackPressed();
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    standingsActivity.f1634r.n.setVisibility(8);
                                                                                                                    standingsActivity.r();
                                                                                                                    break;
                                                                                                            }
                                                                                                        }
                                                                                                    });
                                                                                                    final int i12 = 1;
                                                                                                    this.f1634r.k.setOnClickListener(new View.OnClickListener(this) { // from class: b4.l
                                                                                                        public final /* synthetic */ StandingsActivity k;

                                                                                                        {
                                                                                                            this.k = this;
                                                                                                        }

                                                                                                        @Override // android.view.View.OnClickListener
                                                                                                        public final void onClick(View view) {
                                                                                                            int i122 = i12;
                                                                                                            StandingsActivity standingsActivity = this.k;
                                                                                                            switch (i122) {
                                                                                                                case 0:
                                                                                                                    int i13 = StandingsActivity.f1631s;
                                                                                                                    standingsActivity.onBackPressed();
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    standingsActivity.f1634r.n.setVisibility(8);
                                                                                                                    standingsActivity.r();
                                                                                                                    break;
                                                                                                            }
                                                                                                        }
                                                                                                    });
                                                                                                    this.f1634r.n.setVisibility(8);
                                                                                                    r();
                                                                                                    this.f1632j = new ArrayList();
                                                                                                    this.k = new ArrayList();
                                                                                                    this.l = (ImageView) findViewById(R.id.ivAnimationAd);
                                                                                                    this.n = (RelativeLayout) findViewById(R.id.llAnimationAd);
                                                                                                    if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
                                                                                                        this.n.setVisibility(4);
                                                                                                    } else {
                                                                                                        this.n.setVisibility(0);
                                                                                                        while (this.f1632j.size() < 4) {
                                                                                                            ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                                                                                                            int size = arrayList2.size();
                                                                                                            int i13 = 0;
                                                                                                            while (i13 < size) {
                                                                                                                AnimationViewModel animationViewModel = arrayList2.get(i13);
                                                                                                                i13++;
                                                                                                                this.f1632j.add(animationViewModel);
                                                                                                                if (this.f1632j.size() >= 4) {
                                                                                                                    break;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        Collections.shuffle(this.f1632j);
                                                                                                        this.k.addAll(this.f1632j);
                                                                                                        com.bumptech.glide.c.e(getApplicationContext()).m(((AnimationViewModel) this.f1632j.get(0)).getAnima_logourl()).x(this.l);
                                                                                                        this.l.setOnClickListener(new b4.b(this, 2, this));
                                                                                                        this.k.remove(0);
                                                                                                    }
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
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public final void r() {
        this.f1634r.m.setVisibility(0);
        ((m) com.bumptech.glide.c.b(this).c(this).l(Integer.valueOf(R.drawable.loading_spinner)).d(p.f2525a)).x(this.f1634r.m);
        this.p.getStandings(this.f1633q).enqueue(new n(this));
    }
}
