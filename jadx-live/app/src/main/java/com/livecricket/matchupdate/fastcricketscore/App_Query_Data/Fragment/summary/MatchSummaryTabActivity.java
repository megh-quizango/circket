package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.MatchSummaryTabActivity;
import com.livecricket.matchupdate.fastcricketscore.R;
import l0.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MatchSummaryTabActivity extends AppCompatActivity {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f1652j;
    public ProgressDialog k;
    public LinearLayout l;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.dark_background));
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.ipl_activity_match_summary_tab2, (ViewGroup) null, false);
        int i10 = R.id.MT_iv_flag1;
        if (((ImageView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
            i10 = R.id.MT_iv_flag2;
            if (((ImageView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                i10 = R.id.MT_result_tv;
                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                    i10 = R.id.MT_Series_name_tv;
                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                        i10 = R.id.MT_T1_name;
                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                            i10 = R.id.MT_T1_ovs;
                            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                i10 = R.id.MT_T1_score;
                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                    i10 = R.id.MT_T1_score_00;
                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                        i10 = R.id.MT_T2_name;
                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                            i10 = R.id.MT_T2_ovs;
                                            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                i10 = R.id.MT_T2_score;
                                                if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                    i10 = R.id.MT_T2_score_00;
                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                        i10 = R.id.MT_type;
                                                        if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                            i10 = R.id.MT_won_tv;
                                                            if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                i10 = R.id.appbar;
                                                                if (((AppBarLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                    i10 = R.id.banner;
                                                                    if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                        i10 = R.id.collapsing_toolbar;
                                                                        if (((CollapsingToolbarLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                            i10 = R.id.ly_btn_back;
                                                                            if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                i10 = R.id.ly_btn_refresh;
                                                                                if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                    i10 = R.id.ly_current_mt;
                                                                                    if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                        i10 = R.id.ly_top;
                                                                                        if (((LinearLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                            i10 = R.id.main_content;
                                                                                            if (((CoordinatorLayout) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                i10 = R.id.tabs;
                                                                                                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                if (tabLayout != null) {
                                                                                                    i10 = R.id.textView_match_header;
                                                                                                    if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                        i10 = R.id.toolbar;
                                                                                                        if (((Toolbar) ViewBindings.findChildViewById(viewInflate, i10)) != null) {
                                                                                                            i10 = R.id.vpager;
                                                                                                            ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(viewInflate, i10);
                                                                                                            if (viewPager != null) {
                                                                                                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                                                                                                this.f1652j = new h(relativeLayout, tabLayout, viewPager, 9);
                                                                                                                setContentView(relativeLayout);
                                                                                                                this.l = (LinearLayout) findViewById(R.id.ly_btn_refresh);
                                                                                                                h hVar = this.f1652j;
                                                                                                                ((TabLayout) hVar.l).setupWithViewPager((ViewPager) hVar.m);
                                                                                                                ProgressDialog progressDialog = new ProgressDialog(this);
                                                                                                                this.k = progressDialog;
                                                                                                                progressDialog.setMessage("Loading...");
                                                                                                                this.k.setCancelable(false);
                                                                                                                final int i11 = 0;
                                                                                                                findViewById(R.id.ly_btn_back).setOnClickListener(new View.OnClickListener(this) { // from class: m4.f
                                                                                                                    public final /* synthetic */ MatchSummaryTabActivity k;

                                                                                                                    {
                                                                                                                        this.k = this;
                                                                                                                    }

                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view) {
                                                                                                                        int i12 = i11;
                                                                                                                        MatchSummaryTabActivity matchSummaryTabActivity = this.k;
                                                                                                                        switch (i12) {
                                                                                                                            case 0:
                                                                                                                                int i13 = MatchSummaryTabActivity.m;
                                                                                                                                matchSummaryTabActivity.finish();
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                matchSummaryTabActivity.k.show();
                                                                                                                                break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                });
                                                                                                                final int i12 = 1;
                                                                                                                this.l.setOnClickListener(new View.OnClickListener(this) { // from class: m4.f
                                                                                                                    public final /* synthetic */ MatchSummaryTabActivity k;

                                                                                                                    {
                                                                                                                        this.k = this;
                                                                                                                    }

                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view) {
                                                                                                                        int i122 = i12;
                                                                                                                        MatchSummaryTabActivity matchSummaryTabActivity = this.k;
                                                                                                                        switch (i122) {
                                                                                                                            case 0:
                                                                                                                                int i13 = MatchSummaryTabActivity.m;
                                                                                                                                matchSummaryTabActivity.finish();
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                matchSummaryTabActivity.k.show();
                                                                                                                                break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                });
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
