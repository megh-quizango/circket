package com.instagram.common.viewpoint.core;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2133jA implements InterfaceC1388Sp {
    public final C1262No A00;
    public final O3 A01;
    public final C1396Sx A02;
    public final C1990gi A03;
    public final boolean A04;

    public C2133jA(C1990gi c1990gi, O3 o32, C1396Sx c1396Sx, C1262No c1262No, boolean z10) {
        this.A03 = c1990gi;
        this.A01 = o32;
        this.A02 = c1396Sx;
        this.A00 = c1262No;
        this.A04 = z10;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        O4 playableWebViewClient = new O4(this.A00, this.A01, this.A04);
        webView.setWebViewClient(playableWebViewClient);
        webView.loadUrl(this.A00.A0L());
        playableWebViewClient.A03();
    }

    private void A01(boolean z10) {
        if (this.A00.A0G() == EnumC1263Np.A05) {
            A00();
            return;
        }
        String strA0L = this.A00.A0L();
        if (z10) {
            C1396Sx c1396Sx = this.A02;
            String markupUrlResult = this.A00.A0L();
            strA0L = c1396Sx.A0S(markupUrlResult);
        }
        this.A00.A0T(strA0L);
        this.A01.AFG();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1388Sp
    public final void ADL() {
        if (this.A04) {
            this.A01.AFF(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1388Sp
    public final void ADT() {
        A01(true);
    }
}
