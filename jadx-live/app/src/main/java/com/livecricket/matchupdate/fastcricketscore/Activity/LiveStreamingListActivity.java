package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.webkit.internal.AssetHelper;
import b4.b;
import com.bumptech.glide.c;
import com.facebook.ads.NativeAdLayout;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Models.UrlModel;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.AnimationViewModel;
import com.personal.sdk.FlowManage;
import com.personal.sdk.R$style;
import java.util.ArrayList;
import java.util.Collections;
import q.a;
import z3.d;
import z3.e;
import z3.g;
import z3.h;
import z3.i;
import z3.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class LiveStreamingListActivity extends Activity {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f1567e0 = 0;
    public TextView A;
    public TextView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public ImageView N;
    public ImageView O;
    public ProgressBar P;
    public LinearLayout Q;
    public String R;
    public String S;
    public LinearLayout T;
    public TextView U;
    public ArrayList V;
    public RelativeLayout W;
    public PlayerView X;
    public ExoPlayer Y;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ImageView f1569b0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public RelativeLayout f1571d0;
    public String k;
    public String l;
    public String m;
    public WebView o;
    public ProgressBar p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public VideoView f1573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f1574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RelativeLayout f1575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f1576t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ImageView f1577u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public LinearLayout f1578v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayout f1579w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f1580x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f1581y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f1582z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1572j = "";
    public boolean n = false;
    public long J = 0;
    public ArrayList Z = new ArrayList();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ArrayList f1568a0 = new ArrayList();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f1570c0 = 0;

    public final void a(int i10) {
        if (SystemClock.elapsedRealtime() - this.J < 1000) {
            return;
        }
        this.J = SystemClock.elapsedRealtime();
        this.f1572j = Ad_SharedPref.getString(AdConstValue.Common_Streaming_Link, "").isEmpty() ? ((UrlModel) this.V.get(i10)).getLink() : Ad_SharedPref.getString(AdConstValue.Common_Streaming_Link, "");
        this.k = ((UrlModel) this.V.get(i10)).getHideLogo();
        this.l = ((UrlModel) this.V.get(i10)).getHideBottomLogo();
        this.m = ((UrlModel) this.V.get(i10)).getName();
        if (Ad_SharedPref.getInteger(AdConstValue.App_Direct_TV_Mode, 0).intValue() != 1) {
            FlowManage.showInterstitialView(this, new g(this, 1));
            return;
        }
        String str = this.f1572j;
        if (this.n) {
            Toast.makeText(this, "Please wait... Because previous " + this.m + "... is loading...!!", 1).show();
            return;
        }
        this.f1576t.setVisibility(8);
        this.f1577u.setVisibility(0);
        String string = Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "");
        if (string.equals("0")) {
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.L);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.M);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.K);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.N);
        } else {
            c.e(getApplicationContext()).m(string).x(this.L);
            c.e(getApplicationContext()).m(string).x(this.M);
            c.e(getApplicationContext()).m(string).x(this.K);
            c.e(getApplicationContext()).m(string).x(this.N);
        }
        int iIntValue = Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    String str2 = this.k;
                    str2.getClass();
                    switch (str2) {
                        case "1":
                            this.K.setVisibility(0);
                            this.L.setVisibility(8);
                            break;
                        case "2":
                            this.K.setVisibility(8);
                            this.L.setVisibility(0);
                            break;
                        case "3":
                            this.K.setVisibility(0);
                            this.L.setVisibility(0);
                            break;
                        default:
                            this.K.setVisibility(8);
                            this.L.setVisibility(8);
                            break;
                    }
                } else {
                    this.K.setVisibility(0);
                    this.L.setVisibility(0);
                }
            } else {
                this.K.setVisibility(8);
                this.L.setVisibility(0);
            }
        } else {
            this.K.setVisibility(0);
            this.L.setVisibility(8);
        }
        int iIntValue2 = Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0).intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 != 2) {
                if (iIntValue2 != 3) {
                    String str3 = this.l;
                    str3.getClass();
                    switch (str3) {
                        case "1":
                            this.N.setVisibility(0);
                            this.M.setVisibility(8);
                            break;
                        case "2":
                            this.N.setVisibility(8);
                            this.M.setVisibility(0);
                            break;
                        case "3":
                            this.N.setVisibility(0);
                            this.M.setVisibility(0);
                            break;
                        default:
                            this.N.setVisibility(8);
                            this.M.setVisibility(8);
                            break;
                    }
                } else {
                    this.M.setVisibility(0);
                    this.N.setVisibility(0);
                }
            } else {
                this.M.setVisibility(0);
                this.N.setVisibility(8);
            }
        } else {
            this.N.setVisibility(0);
            this.M.setVisibility(8);
        }
        int iIntValue3 = Ad_SharedPref.getInteger(AdConstValue.App_Streaming_Player_Status, 0).intValue();
        if (iIntValue3 == 1) {
            WebView webView = this.o;
            if (webView != null) {
                webView.clearCache(true);
                this.o.clearFormData();
                this.o.clearHistory();
            }
            this.f1574r.setVisibility(0);
            this.f1575s.setVisibility(8);
            this.W.setVisibility(8);
            this.o.getSettings().setJavaScriptEnabled(true);
            this.o.setWebViewClient(new i(this, 0));
            this.o.loadUrl(str);
            return;
        }
        if (iIntValue3 == 2) {
            ExoPlayer exoPlayer = this.Y;
            if (exoPlayer != null) {
                exoPlayer.release();
                this.Y = null;
            }
            this.f1574r.setVisibility(8);
            this.W.setVisibility(0);
            this.f1575s.setVisibility(8);
            ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).build();
            this.Y = exoPlayerBuild;
            this.X.setPlayer(exoPlayerBuild);
            this.Y.setMediaItem(new MediaItem.Builder().setUri(Uri.parse(str)).build());
            this.n = true;
            this.Y.addListener(new j(this));
            this.Y.prepare();
            this.Y.setPlayWhenReady(true);
            this.Y.play();
            return;
        }
        if (this.f1573q.isPlaying()) {
            this.f1573q.stopPlayback();
            this.f1573q.clearFocus();
        }
        this.f1574r.setVisibility(8);
        this.W.setVisibility(8);
        this.f1575s.setVisibility(0);
        Uri uri = Uri.parse(str);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(this.f1573q);
        this.f1573q.setMediaController(mediaController);
        this.f1573q.setVideoURI(uri);
        this.f1573q.requestFocus();
        this.p.setVisibility(0);
        this.n = true;
        this.f1573q.setOnPreparedListener(new d(this, 0));
        this.f1573q.setOnErrorListener(new e(this, 0));
    }

    public final void b() {
        try {
            this.o.evaluateJavascript("(function() { var videos = document.querySelectorAll('video');for(var i=0;i<videos.length;i++){videos[i].pause();}})()", null);
            if (this.o.canGoBack()) {
                this.o.goBack();
            }
            if (this.f1573q.isPlaying()) {
                this.f1573q.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void c() {
        if (AppSharedPref.getBoolean(AdConstValue.Review_Complete, false)) {
            return;
        }
        try {
            final Dialog dialog = new Dialog(this, R$style.AD_CustomBottomSheetDialogTheme);
            dialog.setContentView(R.layout.custom_dialog);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(dialog.getWindow().getAttributes());
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.windowAnimations = R$style.AD_DialogAnimation;
            dialog.getWindow().setAttributes(layoutParams);
            dialog.setCancelable(true);
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            Button button = (Button) dialog.findViewById(R.id.btn_share);
            Button button2 = (Button) dialog.findViewById(R.id.btn_rate);
            ImageView imageView = (ImageView) dialog.findViewById(R.id.ivClose);
            final int i10 = 0;
            button.setOnClickListener(new View.OnClickListener(this) { // from class: z3.f
                public final /* synthetic */ LiveStreamingListActivity k;

                {
                    this.k = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i11 = i10;
                    Dialog dialog2 = dialog;
                    LiveStreamingListActivity liveStreamingListActivity = this.k;
                    switch (i11) {
                        case 0:
                            int i12 = LiveStreamingListActivity.f1567e0;
                            liveStreamingListActivity.getClass();
                            dialog2.dismiss();
                            AppSharedPref.putBoolean(AdConstValue.Review_Complete, true);
                            String packageName = liveStreamingListActivity.getPackageName();
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                            intent.putExtra("android.intent.extra.SUBJECT", liveStreamingListActivity.getResources().getString(R.string.app_name));
                            intent.putExtra("android.intent.extra.TEXT", "Check out this awesome app: https://play.google.com/store/apps/details?id=" + packageName);
                            liveStreamingListActivity.startActivity(Intent.createChooser(intent, "Share via"));
                            break;
                        default:
                            int i13 = LiveStreamingListActivity.f1567e0;
                            liveStreamingListActivity.getClass();
                            dialog2.dismiss();
                            AppSharedPref.putBoolean(AdConstValue.Review_Complete, true);
                            String packageName2 = liveStreamingListActivity.getPackageName();
                            try {
                                liveStreamingListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName2)));
                            } catch (ActivityNotFoundException unused) {
                                liveStreamingListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName2)));
                            }
                            break;
                    }
                }
            });
            final int i11 = 1;
            button2.setOnClickListener(new View.OnClickListener(this) { // from class: z3.f
                public final /* synthetic */ LiveStreamingListActivity k;

                {
                    this.k = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i112 = i11;
                    Dialog dialog2 = dialog;
                    LiveStreamingListActivity liveStreamingListActivity = this.k;
                    switch (i112) {
                        case 0:
                            int i12 = LiveStreamingListActivity.f1567e0;
                            liveStreamingListActivity.getClass();
                            dialog2.dismiss();
                            AppSharedPref.putBoolean(AdConstValue.Review_Complete, true);
                            String packageName = liveStreamingListActivity.getPackageName();
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
                            intent.putExtra("android.intent.extra.SUBJECT", liveStreamingListActivity.getResources().getString(R.string.app_name));
                            intent.putExtra("android.intent.extra.TEXT", "Check out this awesome app: https://play.google.com/store/apps/details?id=" + packageName);
                            liveStreamingListActivity.startActivity(Intent.createChooser(intent, "Share via"));
                            break;
                        default:
                            int i13 = LiveStreamingListActivity.f1567e0;
                            liveStreamingListActivity.getClass();
                            dialog2.dismiss();
                            AppSharedPref.putBoolean(AdConstValue.Review_Complete, true);
                            String packageName2 = liveStreamingListActivity.getPackageName();
                            try {
                                liveStreamingListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName2)));
                            } catch (ActivityNotFoundException unused) {
                                liveStreamingListActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName2)));
                            }
                            break;
                    }
                }
            });
            imageView.setOnClickListener(new b(dialog, 8, this));
            if (isFinishing() || isDestroyed()) {
                return;
            }
            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            b();
            WebView webView = this.o;
            if (webView != null) {
                webView.clearCache(true);
                this.o.clearFormData();
                this.o.clearHistory();
            }
            if (this.f1573q.isPlaying()) {
                this.f1573q.stopPlayback();
                this.f1573q.clearFocus();
            }
            ExoPlayer exoPlayer = this.Y;
            if (exoPlayer != null) {
                exoPlayer.stop();
                this.Y.release();
            }
            FlowManage.showInterstitialBackView(this, new g(this, 2));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        LiveStreamingListActivity liveStreamingListActivity;
        ArrayList<AnimationViewModel> arrayList;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().setStatusBarColor(getResources().getColor(R.color.colorSub));
        setRequestedOrientation(1);
        getWindow().getDecorView().post(new a(this, 7));
        setContentView(R.layout.activity_live_streaming_list);
        this.U = (TextView) findViewById(R.id.titlename);
        this.T = (LinearLayout) findViewById(R.id.llBanner);
        this.O = (ImageView) findViewById(R.id.ivMoreAppBanner);
        this.P = (ProgressBar) findViewById(R.id.probar);
        this.Q = (LinearLayout) findViewById(R.id.lltop);
        this.f1576t = (ImageView) findViewById(R.id.ivBg);
        this.f1579w = (LinearLayout) findViewById(R.id.llLiveTvScreen);
        this.f1578v = (LinearLayout) findViewById(R.id.llDefault1);
        this.o = (WebView) findViewById(R.id.webview);
        this.p = (ProgressBar) findViewById(R.id.progressBar);
        this.f1573q = (VideoView) findViewById(R.id.videoView);
        this.f1574r = (LinearLayout) findViewById(R.id.llWebView);
        this.f1575s = (RelativeLayout) findViewById(R.id.llVideoView);
        this.f1577u = (ImageView) findViewById(R.id.ivFullScreenView);
        this.W = (RelativeLayout) findViewById(R.id.llExoPlayer);
        this.X = (PlayerView) findViewById(R.id.exoplayerView);
        this.f1580x = (TextView) findViewById(R.id.tvHD1);
        this.f1581y = (TextView) findViewById(R.id.tvHD2);
        this.f1582z = (TextView) findViewById(R.id.tvHD3);
        this.A = (TextView) findViewById(R.id.tvHD4);
        this.B = (TextView) findViewById(R.id.tvHD5);
        this.C = (TextView) findViewById(R.id.tvHD6);
        this.D = (TextView) findViewById(R.id.tvSD1);
        this.E = (TextView) findViewById(R.id.tvSD2);
        this.F = (TextView) findViewById(R.id.tvSD3);
        this.G = (TextView) findViewById(R.id.tvSD4);
        this.H = (TextView) findViewById(R.id.tvSD5);
        this.I = (TextView) findViewById(R.id.tvSD6);
        this.K = (ImageView) findViewById(R.id.ivHideChannelLogoRight);
        this.L = (ImageView) findViewById(R.id.ivHideChannelLogoLeft);
        this.M = (ImageView) findViewById(R.id.ivHideChannelLogoLeftBottom);
        this.N = (ImageView) findViewById(R.id.ivHideChannelLogoRightBottom);
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 0) {
            liveStreamingListActivity = this;
            liveStreamingListActivity.Q.setVisibility(8);
        } else {
            this.Q.setVisibility(0);
            liveStreamingListActivity = this;
            FlowManage.getInstance(this).showNativeView(liveStreamingListActivity, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), true, FlowManage.NATIVE_MEDIUM);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 0) {
            liveStreamingListActivity.T.setVisibility(8);
        } else {
            liveStreamingListActivity.T.setVisibility(0);
            FlowManage.getInstance(this).showBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
        if (getIntent().getExtras() != null) {
            liveStreamingListActivity.R = getIntent().getExtras().getString("league_name") + "";
            liveStreamingListActivity.S = getIntent().getExtras().getString("league_banner") + "";
            liveStreamingListActivity.U.setText(liveStreamingListActivity.R);
            if (Build.VERSION.SDK_INT >= 33) {
                liveStreamingListActivity.V = getIntent().getParcelableArrayListExtra("url_list", UrlModel.class);
            } else {
                liveStreamingListActivity.V = getIntent().getParcelableArrayListExtra("url_list");
            }
        }
        final int i10 = 13;
        findViewById(R.id.backapp).setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i11 = i10;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i11) {
                    case 0:
                        int i12 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i13 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i14 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i15 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        liveStreamingListActivity.U.setSelected(true);
        liveStreamingListActivity.f1580x.setSelected(true);
        liveStreamingListActivity.f1581y.setSelected(true);
        liveStreamingListActivity.f1582z.setSelected(true);
        liveStreamingListActivity.A.setSelected(true);
        liveStreamingListActivity.B.setSelected(true);
        liveStreamingListActivity.C.setSelected(true);
        liveStreamingListActivity.D.setSelected(true);
        liveStreamingListActivity.E.setSelected(true);
        liveStreamingListActivity.F.setSelected(true);
        liveStreamingListActivity.G.setSelected(true);
        liveStreamingListActivity.H.setSelected(true);
        liveStreamingListActivity.I.setSelected(true);
        liveStreamingListActivity.f1580x.setText(((UrlModel) liveStreamingListActivity.V.get(0)).getName());
        liveStreamingListActivity.f1581y.setText(((UrlModel) liveStreamingListActivity.V.get(1)).getName());
        liveStreamingListActivity.f1582z.setText(((UrlModel) liveStreamingListActivity.V.get(2)).getName());
        liveStreamingListActivity.A.setText(((UrlModel) liveStreamingListActivity.V.get(3)).getName());
        liveStreamingListActivity.B.setText(((UrlModel) liveStreamingListActivity.V.get(4)).getName());
        liveStreamingListActivity.C.setText(((UrlModel) liveStreamingListActivity.V.get(5)).getName());
        liveStreamingListActivity.D.setText(((UrlModel) liveStreamingListActivity.V.get(0)).getName());
        liveStreamingListActivity.E.setText(((UrlModel) liveStreamingListActivity.V.get(1)).getName());
        liveStreamingListActivity.F.setText(((UrlModel) liveStreamingListActivity.V.get(2)).getName());
        liveStreamingListActivity.G.setText(((UrlModel) liveStreamingListActivity.V.get(3)).getName());
        liveStreamingListActivity.H.setText(((UrlModel) liveStreamingListActivity.V.get(4)).getName());
        liveStreamingListActivity.I.setText(((UrlModel) liveStreamingListActivity.V.get(5)).getName());
        final int i11 = 0;
        liveStreamingListActivity.f1580x.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i11;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i12 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i13 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i14 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i15 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i12 = 1;
        liveStreamingListActivity.f1581y.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i12;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i13 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i14 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i15 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i13 = 2;
        liveStreamingListActivity.f1582z.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i13;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i14 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i15 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i14 = 3;
        liveStreamingListActivity.A.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i14;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i15 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i15 = 4;
        liveStreamingListActivity.B.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i15;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i16 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i16 = 5;
        liveStreamingListActivity.C.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i16;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i17 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i17 = 6;
        liveStreamingListActivity.D.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i17;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i18 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i18 = 7;
        liveStreamingListActivity.E.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i18;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i19 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i19 = 8;
        liveStreamingListActivity.F.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i19;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i192 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i20 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i20 = 9;
        liveStreamingListActivity.G.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i20;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i192 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i202 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i21 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i21 = 10;
        liveStreamingListActivity.H.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i21;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i192 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i202 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i212 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i22 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i22 = 11;
        liveStreamingListActivity.I.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i22;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i192 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i202 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i212 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i222 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i23 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        final int i23 = 12;
        liveStreamingListActivity.f1577u.setOnClickListener(new View.OnClickListener(this) { // from class: z3.c
            public final /* synthetic */ LiveStreamingListActivity k;

            {
                this.k = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i112 = i23;
                LiveStreamingListActivity liveStreamingListActivity2 = this.k;
                switch (i112) {
                    case 0:
                        int i122 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 1:
                        int i132 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 2:
                        int i142 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 3:
                        int i152 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 4:
                        int i162 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 5:
                        int i172 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 6:
                        int i182 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(0);
                        break;
                    case 7:
                        int i192 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(1);
                        break;
                    case 8:
                        int i202 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(2);
                        break;
                    case 9:
                        int i212 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(3);
                        break;
                    case 10:
                        int i222 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(4);
                        break;
                    case 11:
                        int i232 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.a(5);
                        break;
                    case 12:
                        int i24 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.b();
                        FlowManage.showInterstitialView(liveStreamingListActivity2, new g(liveStreamingListActivity2, 0));
                        break;
                    default:
                        int i25 = LiveStreamingListActivity.f1567e0;
                        liveStreamingListActivity2.onBackPressed();
                        break;
                }
            }
        });
        if (Ad_SharedPref.getInteger(AdConstValue.App_Direct_TV_Mode, 0).intValue() == 1) {
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.dk_no_more_banner)).x(liveStreamingListActivity.f1576t);
            liveStreamingListActivity.f1579w.setVisibility(0);
            liveStreamingListActivity.f1578v.setVisibility(8);
        } else {
            liveStreamingListActivity.f1579w.setVisibility(8);
            liveStreamingListActivity.f1578v.setVisibility(0);
            if (liveStreamingListActivity.S.isEmpty()) {
                liveStreamingListActivity.P.setVisibility(8);
                c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.dk_no_more_banner)).x(liveStreamingListActivity.O);
            } else {
                c.e(getApplicationContext()).m(liveStreamingListActivity.S).z(new h(this, 0)).x(liveStreamingListActivity.O);
            }
        }
        liveStreamingListActivity.Z = new ArrayList();
        liveStreamingListActivity.f1568a0 = new ArrayList();
        liveStreamingListActivity.f1569b0 = (ImageView) findViewById(R.id.ivAnimationAd);
        liveStreamingListActivity.f1571d0 = (RelativeLayout) findViewById(R.id.llAnimationAd);
        if (Ad_SharedPref.getInteger(AdConstValue.AnimationAdStatus, 0).intValue() != 1 || (arrayList = FlowManage.myAnimationViewList) == null || arrayList.isEmpty()) {
            liveStreamingListActivity.f1571d0.setVisibility(4);
        } else {
            liveStreamingListActivity.f1571d0.setVisibility(0);
            while (liveStreamingListActivity.Z.size() < 4) {
                ArrayList<AnimationViewModel> arrayList2 = FlowManage.myAnimationViewList;
                int size = arrayList2.size();
                int i24 = 0;
                while (i24 < size) {
                    AnimationViewModel animationViewModel = arrayList2.get(i24);
                    i24++;
                    liveStreamingListActivity.Z.add(animationViewModel);
                    if (liveStreamingListActivity.Z.size() >= 4) {
                        break;
                    }
                }
            }
            Collections.shuffle(liveStreamingListActivity.Z);
            liveStreamingListActivity.f1568a0.addAll(liveStreamingListActivity.Z);
            c.e(getApplicationContext()).m(((AnimationViewModel) liveStreamingListActivity.Z.get(0)).getAnima_logourl()).x(liveStreamingListActivity.f1569b0);
            liveStreamingListActivity.f1569b0.setOnClickListener(new b(this, 9, this));
            liveStreamingListActivity.f1568a0.remove(0);
        }
        try {
            if (Ad_SharedPref.getInteger(AdConstValue.Review_Status, 0).intValue() != 2) {
                if (Ad_SharedPref.getInteger(AdConstValue.Review_Status, 0).intValue() == 3) {
                    c();
                }
            } else {
                int iIntValue = AppSharedPref.getInteger(AdConstValue.Dialog_Rating_Shown_Count, 0).intValue();
                if (iIntValue < 3) {
                    c();
                    AppSharedPref.putInteger(AdConstValue.Dialog_Rating_Shown_Count, Integer.valueOf(iIntValue + 1));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ExoPlayer exoPlayer = this.Y;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.Y = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.Y;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        LiveStreamingListActivity liveStreamingListActivity;
        super.onResume();
        b();
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Native_Status, 0).intValue() == 0) {
            liveStreamingListActivity = this;
            liveStreamingListActivity.Q.setVisibility(8);
        } else {
            this.Q.setVisibility(0);
            liveStreamingListActivity = this;
            FlowManage.getInstance(this).showOnResumeNativeView(liveStreamingListActivity, (NativeAdLayout) findViewById(R.id.native_container), (ImageView) findViewById(R.id.native_space_img), true, FlowManage.NATIVE_MEDIUM);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.app_adShowStatus, 0).intValue() == 0 || Ad_SharedPref.getInteger(AdConstValue.Banner_Status, 0).intValue() == 0) {
            liveStreamingListActivity.T.setVisibility(8);
        } else {
            liveStreamingListActivity.T.setVisibility(0);
            FlowManage.getInstance(this).showOnResumeBannerAds(this, (NativeAdLayout) findViewById(R.id.llBannerAd));
        }
    }
}
