package com.livecricket.matchupdate.fastcricketscore.SplashExit;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.viewpager.widget.ViewPager;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.FlowManage;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import n4.l;
import n4.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SwipeScreenActivity extends Activity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f1683s = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewPager f1684j;
    public DotsIndicator n;
    public TextView o;
    public TextView p;
    public final int[] k = {R.drawable.ic_ad_img1, R.drawable.ic_ad_img2, R.drawable.ic_ad_img3};
    public final String[] l = {"Stay connected to the game with our real-\ntime sports score app, offering the latest\nupdates from matches worldwide.", "With our app, you’re always in the know\nabout sports scores and match\ninformation", "Engage with the electrifying world of sports\nthrough our app, offering an experience\nyou won’t forget."};
    public final String[] m = {"Welcome to the sports score", "Live sports score tracking", "Real time sports score updates"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1685q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f1686r = "0";

    @Override // android.app.Activity
    public final void onBackPressed() {
        String str = this.f1686r;
        if (str != null && str.equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            finish();
        } else {
            finishAffinity();
            System.exit(0);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new androidx.compose.material.ripple.a(this, 28));
        setContentView(R.layout.ad_activity_swipe_screen);
        FlowManage.getInstance(this).showNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
        if (getIntent().getExtras() != null) {
            this.f1686r = getIntent().getExtras().getString("isSwip");
        }
        this.f1684j = (ViewPager) findViewById(R.id.innerguidePager);
        this.n = (DotsIndicator) findViewById(R.id.dots_indicator);
        this.o = (TextView) findViewById(R.id.tv_continue);
        this.p = (TextView) findViewById(R.id.tvSkip);
        this.f1684j.setAdapter(new o4.a(this, this.k, this.l, this.m));
        this.f1684j.setCurrentItem(0);
        this.n.setViewPager(this.f1684j);
        this.f1684j.addOnPageChangeListener(new l(this));
        this.o.setOnClickListener(new m(this, 0));
        this.p.setOnClickListener(new m(this, 1));
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        FlowManage.getInstance(this).showOnResumeNativeView(this, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), false, FlowManage.NATIVE_MEDIUM);
    }
}
