package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity;

import a4.g;
import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import b4.h;
import b4.i;
import c4.a;
import com.facebook.ads.NativeAdLayout;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.MatchSummaryActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentCommentary;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentScoreCard;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentSummary;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.FlowManage;
import q4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"SetTextI18n"})
public class MatchSummaryActivity extends AppCompatActivity {
    public static boolean p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f1623j;
    public a k;
    public i l;
    public m4.c m;
    public g n;
    public m4.a o;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlowManage.showInterstitialBackView(this, new h(this, 1));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.ipl_activity_summary, (ViewGroup) null, false);
        int i10 = R.id.btn_back;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
        if (linearLayout != null) {
            i10 = R.id.btn_point_table;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
            if (linearLayout2 != null) {
                i10 = R.id.btn_refresh;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i10);
                if (linearLayout3 != null) {
                    i10 = R.id.match_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i10);
                    if (textView != null) {
                        i10 = R.id.small_native;
                        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                            i10 = R.id.tabs_home;
                            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewInflate, i10);
                            if (tabLayout != null) {
                                i10 = R.id.viewPager_summary;
                                ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewInflate, i10);
                                if (viewPager != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                    this.f1623j = new c(relativeLayout, linearLayout, linearLayout2, linearLayout3, textView, tabLayout, viewPager);
                                    setContentView(relativeLayout);
                                    j4.a.b = getIntent().getStringExtra("MatchId");
                                    j4.a.f2412a = getIntent().getStringExtra("CompetitionId");
                                    j4.a.d = getIntent().getStringExtra("title");
                                    j4.a.c = getIntent().getStringExtra("series_name");
                                    p = getIntent().getBooleanExtra("isLiveMatch", false);
                                    this.f1623j.o.setText(j4.a.d);
                                    FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
                                    a aVar = new a(getSupportFragmentManager());
                                    this.k = aVar;
                                    aVar.a(new FragmentSummary(), "Summary");
                                    this.k.a(new FragmentScoreCard(), "Scorecard");
                                    this.k.a(new FragmentCommentary(), "Commentary");
                                    ((ViewPager) this.f1623j.f2942q).setAdapter(this.k);
                                    ((ViewPager) this.f1623j.f2942q).setOffscreenPageLimit(3);
                                    c cVar = this.f1623j;
                                    ((TabLayout) cVar.p).setupWithViewPager((ViewPager) cVar.f2942q);
                                    Typeface font = ResourcesCompat.getFont(this, R.font.google_sans_medium);
                                    String[] strArr = {"Summary", "Scorecard", "Commentary"};
                                    for (int i11 = 0; i11 < 3; i11++) {
                                        TextView textView2 = (TextView) View.inflate(this, R.layout.ipl_col_typeface, null);
                                        textView2.setText(strArr[i11]);
                                        textView2.setTypeface(font);
                                        TabLayout.a aVarH = ((TabLayout) this.f1623j.p).h(i11);
                                        aVarH.e = textView2;
                                        aVarH.a();
                                    }
                                    ((ViewPager) this.f1623j.f2942q).addOnPageChangeListener(new b4.g(this));
                                    final int i12 = 0;
                                    this.f1623j.k.setOnClickListener(new View.OnClickListener(this) { // from class: b4.f
                                        public final /* synthetic */ MatchSummaryActivity k;

                                        {
                                            this.k = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i13 = i12;
                                            MatchSummaryActivity matchSummaryActivity = this.k;
                                            switch (i13) {
                                                case 0:
                                                    boolean z10 = MatchSummaryActivity.p;
                                                    matchSummaryActivity.onBackPressed();
                                                    break;
                                                case 1:
                                                    boolean z11 = MatchSummaryActivity.p;
                                                    FlowManage.showInterstitialView(matchSummaryActivity, new h(matchSummaryActivity, 0));
                                                    break;
                                                default:
                                                    m4.c cVar2 = matchSummaryActivity.m;
                                                    if (cVar2 != null) {
                                                        cVar2.a();
                                                    }
                                                    a4.g gVar = matchSummaryActivity.n;
                                                    if (gVar != null) {
                                                        gVar.f();
                                                    }
                                                    m4.a aVar2 = matchSummaryActivity.o;
                                                    if (aVar2 != null) {
                                                        aVar2.a();
                                                    }
                                                    matchSummaryActivity.r();
                                                    break;
                                            }
                                        }
                                    });
                                    final int i13 = 1;
                                    ((LinearLayout) this.f1623j.m).setOnClickListener(new View.OnClickListener(this) { // from class: b4.f
                                        public final /* synthetic */ MatchSummaryActivity k;

                                        {
                                            this.k = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i132 = i13;
                                            MatchSummaryActivity matchSummaryActivity = this.k;
                                            switch (i132) {
                                                case 0:
                                                    boolean z10 = MatchSummaryActivity.p;
                                                    matchSummaryActivity.onBackPressed();
                                                    break;
                                                case 1:
                                                    boolean z11 = MatchSummaryActivity.p;
                                                    FlowManage.showInterstitialView(matchSummaryActivity, new h(matchSummaryActivity, 0));
                                                    break;
                                                default:
                                                    m4.c cVar2 = matchSummaryActivity.m;
                                                    if (cVar2 != null) {
                                                        cVar2.a();
                                                    }
                                                    a4.g gVar = matchSummaryActivity.n;
                                                    if (gVar != null) {
                                                        gVar.f();
                                                    }
                                                    m4.a aVar2 = matchSummaryActivity.o;
                                                    if (aVar2 != null) {
                                                        aVar2.a();
                                                    }
                                                    matchSummaryActivity.r();
                                                    break;
                                            }
                                        }
                                    });
                                    final int i14 = 2;
                                    ((LinearLayout) this.f1623j.n).setOnClickListener(new View.OnClickListener(this) { // from class: b4.f
                                        public final /* synthetic */ MatchSummaryActivity k;

                                        {
                                            this.k = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i132 = i14;
                                            MatchSummaryActivity matchSummaryActivity = this.k;
                                            switch (i132) {
                                                case 0:
                                                    boolean z10 = MatchSummaryActivity.p;
                                                    matchSummaryActivity.onBackPressed();
                                                    break;
                                                case 1:
                                                    boolean z11 = MatchSummaryActivity.p;
                                                    FlowManage.showInterstitialView(matchSummaryActivity, new h(matchSummaryActivity, 0));
                                                    break;
                                                default:
                                                    m4.c cVar2 = matchSummaryActivity.m;
                                                    if (cVar2 != null) {
                                                        cVar2.a();
                                                    }
                                                    a4.g gVar = matchSummaryActivity.n;
                                                    if (gVar != null) {
                                                        gVar.f();
                                                    }
                                                    m4.a aVar2 = matchSummaryActivity.o;
                                                    if (aVar2 != null) {
                                                        aVar2.a();
                                                    }
                                                    matchSummaryActivity.r();
                                                    break;
                                            }
                                        }
                                    });
                                    r();
                                    return;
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
    public final void onPause() {
        super.onPause();
        i iVar = this.l;
        if (iVar != null) {
            long jElapsedRealtime = iVar.d;
            if (jElapsedRealtime > 0) {
                return;
            }
            if (jElapsedRealtime <= 0) {
                jElapsedRealtime = iVar.f - SystemClock.elapsedRealtime();
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
            }
            iVar.d = jElapsedRealtime;
            iVar.b.removeMessages(1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        i iVar = this.l;
        if (iVar != null) {
            iVar.b();
        }
    }

    public final void r() {
        if (p) {
            i iVar = this.l;
            if (iVar != null) {
                iVar.b.removeMessages(1);
                this.l = null;
            }
            i iVar2 = new i(this);
            this.l = iVar2;
            synchronized (iVar2) {
                try {
                    long j10 = iVar2.c;
                    if (j10 <= 0) {
                        iVar2.a();
                    } else {
                        iVar2.d = j10;
                    }
                    if (iVar2.e) {
                        iVar2.b();
                    }
                } finally {
                }
            }
        }
    }
}
