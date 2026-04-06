package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.webkit.WebViewRenderProcess;
import androidx.webkit.WebViewRenderProcessClient;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f797j;
    public final /* synthetic */ WebViewRenderProcessClient k;
    public final /* synthetic */ WebView l;
    public final /* synthetic */ WebViewRenderProcess m;

    public /* synthetic */ c(WebViewRenderProcessClient webViewRenderProcessClient, WebView webView, WebViewRenderProcessImpl webViewRenderProcessImpl, int i10) {
        this.f797j = i10;
        this.k = webViewRenderProcessClient;
        this.l = webView;
        this.m = webViewRenderProcessImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f797j) {
            case 0:
                this.k.onRenderProcessResponsive(this.l, this.m);
                break;
            default:
                this.k.onRenderProcessUnresponsive(this.l, this.m);
                break;
        }
    }
}
