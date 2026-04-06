package com.livecricket.matchupdate.fastcricketscore.Activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import androidx.webkit.ProxyConfig;
import b4.j;
import com.bumptech.glide.c;
import com.livecricket.matchupdate.fastcricketscore.R;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import o3.x;
import z3.d;
import z3.e;
import z3.i;
import z3.m;
import z3.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class WebLiveStreamingActivity extends Activity {
    public static final /* synthetic */ int B = 0;
    public n A;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WebView f1602j;
    public ProgressBar k;
    public PlayerView l;
    public ExoPlayer m;
    public VideoView n;
    public LinearLayout o;
    public RelativeLayout p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public RelativeLayout f1603q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ImageView f1604r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ImageView f1605s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f1606t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ImageView f1607u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView f1608v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f1609w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f1610x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f1611y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1612z = false;

    public final void a() {
        try {
            WebView webView = this.f1602j;
            if (webView != null) {
                webView.evaluateJavascript("(function() { var videos = document.querySelectorAll('video');for(var i=0;i<videos.length;i++){videos[i].pause();}})()", null);
            }
            WebView webView2 = this.f1602j;
            if (webView2 != null && webView2.canGoBack()) {
                this.f1602j.goBack();
            }
            if (this.n.isPlaying()) {
                this.n.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            a();
            WebView webView = this.f1602j;
            if (webView != null) {
                webView.clearCache(true);
                this.f1602j.clearFormData();
                this.f1602j.clearHistory();
            }
            if (this.n.isPlaying()) {
                this.n.stopPlayback();
                this.n.clearFocus();
            }
            ExoPlayer exoPlayer = this.m;
            if (exoPlayer != null) {
                exoPlayer.stop();
                this.m.release();
            }
            n nVar = this.A;
            if (nVar != null) {
                nVar.cancel();
                this.A = null;
            }
            FlowManage.showInterstitialBackView(this, new x(this, 24));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_web_live_streaming);
        n nVar = new n(this, ((long) Ad_SharedPref.getInteger(AdConstValue.Ads_CountDown, 0).intValue()) * 60000);
        this.A = nVar;
        nVar.start();
        this.f1604r = (ImageView) findViewById(R.id.backapp);
        this.f1602j = (WebView) findViewById(R.id.webview);
        this.k = (ProgressBar) findViewById(R.id.progressBar);
        this.n = (VideoView) findViewById(R.id.videoView);
        this.o = (LinearLayout) findViewById(R.id.llWebView);
        this.p = (RelativeLayout) findViewById(R.id.llVideoView);
        this.f1605s = (ImageView) findViewById(R.id.ivHideChannelLogoRight);
        this.f1606t = (ImageView) findViewById(R.id.ivHideChannelLogoLeft);
        this.f1607u = (ImageView) findViewById(R.id.ivHideChannelLogoLeftBottom);
        this.f1608v = (ImageView) findViewById(R.id.ivHideChannelLogoRightBottom);
        this.f1603q = (RelativeLayout) findViewById(R.id.llExoPlayer);
        this.l = (PlayerView) findViewById(R.id.exoplayerView);
        this.f1604r.setOnClickListener(new j(this, 7));
        if (getIntent().getExtras() != null) {
            this.f1609w = getIntent().getExtras().getString("liveStreamingUrl");
            this.f1611y = getIntent().getExtras().getString("HideLogo");
            this.f1610x = getIntent().getExtras().getString("HideLogoBottom");
        }
        if (Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "").equals("0")) {
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.f1606t);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.f1607u);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.f1605s);
            c.e(getApplicationContext()).l(Integer.valueOf(R.drawable.hide_2)).x(this.f1608v);
        } else {
            c.e(getApplicationContext()).m(Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "")).x(this.f1606t);
            c.e(getApplicationContext()).m(Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "")).x(this.f1607u);
            c.e(getApplicationContext()).m(Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "")).x(this.f1605s);
            c.e(getApplicationContext()).m(Ad_SharedPref.getString(AdConstValue.Image_Hide_Logo, "")).x(this.f1608v);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0).intValue() != 1) {
            if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0).intValue() != 2) {
                if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide, 0).intValue() != 3) {
                    String str = this.f1611y;
                    str.getClass();
                    switch (str) {
                        case "1":
                            this.f1605s.setVisibility(0);
                            this.f1606t.setVisibility(8);
                            break;
                        case "2":
                            this.f1605s.setVisibility(8);
                            this.f1606t.setVisibility(0);
                            break;
                        case "3":
                            this.f1605s.setVisibility(0);
                            this.f1606t.setVisibility(0);
                            break;
                        default:
                            this.f1605s.setVisibility(8);
                            this.f1606t.setVisibility(8);
                            break;
                    }
                } else {
                    this.f1605s.setVisibility(0);
                    this.f1606t.setVisibility(0);
                }
            } else {
                this.f1605s.setVisibility(8);
                this.f1606t.setVisibility(0);
            }
        } else {
            this.f1605s.setVisibility(0);
            this.f1606t.setVisibility(8);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0).intValue() != 1) {
            if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0).intValue() != 2) {
                if (Ad_SharedPref.getInteger(AdConstValue.Channel_Logo_Hide_Bottom, 0).intValue() != 3) {
                    String str2 = this.f1610x;
                    str2.getClass();
                    switch (str2) {
                        case "1":
                            this.f1608v.setVisibility(0);
                            this.f1607u.setVisibility(8);
                            break;
                        case "2":
                            this.f1608v.setVisibility(8);
                            this.f1607u.setVisibility(0);
                            break;
                        case "3":
                            this.f1608v.setVisibility(0);
                            this.f1607u.setVisibility(0);
                            break;
                        default:
                            this.f1608v.setVisibility(8);
                            this.f1607u.setVisibility(8);
                            break;
                    }
                } else {
                    this.f1608v.setVisibility(0);
                    this.f1607u.setVisibility(0);
                }
            } else {
                this.f1607u.setVisibility(0);
                this.f1608v.setVisibility(8);
            }
        } else {
            this.f1608v.setVisibility(0);
            this.f1607u.setVisibility(8);
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_Streaming_Player_Status, 0).intValue() == 1) {
            this.o.setVisibility(0);
            this.p.setVisibility(8);
            this.f1603q.setVisibility(8);
            this.f1602j.getSettings().setJavaScriptEnabled(true);
            this.f1602j.setWebViewClient(new i(this, 1));
            this.f1602j.loadUrl(this.f1609w);
            return;
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_Streaming_Player_Status, 0).intValue() == 2) {
            this.o.setVisibility(8);
            this.f1603q.setVisibility(0);
            this.p.setVisibility(8);
            ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this).build();
            this.m = exoPlayerBuild;
            this.l.setPlayer(exoPlayerBuild);
            this.m.setMediaItem(MediaItem.fromUri(Uri.parse(this.f1609w)));
            this.m.addListener(new m(this));
            this.m.prepare();
            this.m.setPlayWhenReady(true);
            this.m.play();
            return;
        }
        if (Ad_SharedPref.getInteger(AdConstValue.App_Streaming_Player_Status, 0).intValue() != 3) {
            String str3 = this.f1609w;
            try {
                finish();
                if (str3.contains(ProxyConfig.MATCH_HTTP)) {
                    FlowManage.openChromeCustomTabUrl(this, str3);
                    return;
                } else {
                    startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str3))));
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.o.setVisibility(8);
        this.f1603q.setVisibility(8);
        this.p.setVisibility(0);
        Uri uri = Uri.parse(this.f1609w);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(this.n);
        this.n.setMediaController(mediaController);
        this.n.setVideoURI(uri);
        this.n.requestFocus();
        this.k.setVisibility(0);
        this.n.setOnPreparedListener(new d(this, 1));
        this.n.setOnErrorListener(new e(this, 1));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ExoPlayer exoPlayer = this.m;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.m = null;
        }
        super.onDestroy();
        n nVar = this.A;
        if (nVar != null) {
            nVar.cancel();
            this.A = null;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.m;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        a();
    }
}
