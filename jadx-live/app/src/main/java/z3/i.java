package z3;

import android.app.Activity;
import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.WebLiveStreamingActivity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4093a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ i(Activity activity, int i10) {
        this.f4093a = i10;
        this.b = activity;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        switch (this.f4093a) {
            case 0:
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.b;
                liveStreamingListActivity.p.setVisibility(8);
                liveStreamingListActivity.n = false;
                break;
            default:
                ((WebLiveStreamingActivity) this.b).k.setVisibility(8);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f4093a) {
            case 0:
                LiveStreamingListActivity liveStreamingListActivity = (LiveStreamingListActivity) this.b;
                liveStreamingListActivity.p.setVisibility(0);
                liveStreamingListActivity.n = true;
                break;
            default:
                ((WebLiveStreamingActivity) this.b).k.setVisibility(0);
                break;
        }
    }
}
