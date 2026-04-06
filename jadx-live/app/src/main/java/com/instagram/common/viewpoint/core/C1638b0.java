package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1638b0 {
    public static String[] A07 = {"MaUhfef1XHChQSOAsPU", "01oMUC4JT554rhL", "9TYVZPZrh7WqyaB", "ShOi1FYvFM9bF84GqYiu0GZZ4HOF35Af", CmcdData.STREAMING_FORMAT_SS, "YvdeaQsxQHJ3CZVDgFIjqRdATcpqYXuO", "b384kAccrLIUxrnk6NdGu", "f4PnsWwvvRSNWXAtteJ0H"};
    public final String A00 = C1638b0.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<InterfaceC1216Lt> A03;
    public final WeakReference<InterfaceC1639b1> A04;
    public final WeakReference<C1935fp> A05;
    public final WeakReference<LV> A06;

    public C1638b0(LV lv, InterfaceC1639b1 interfaceC1639b1, C1935fp c1935fp, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C1990gi c1990gi) {
        this.A06 = new WeakReference<>(lv);
        this.A04 = new WeakReference<>(interfaceC1639b1);
        this.A05 = new WeakReference<>(c1935fp);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(c1990gi.A0F());
    }

    private InterfaceC1216Lt A00() {
        InterfaceC1216Lt funnel = this.A03.get();
        if (funnel == null) {
            return new C2210kX();
        }
        return funnel;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return AbstractC1501Xd.A01(C1412Tn.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i10, String str) {
        A00().AKr(i10, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AKs();
        if (this.A06.get() != null && this.A01.get() != null && this.A02.get() != null && this.A02.get().get()) {
            this.A01.get().set(true);
            A00().AKt();
            if (this.A06.get().isShown()) {
                A00().AKu();
                new Handler(Looper.getMainLooper()).post(new C1204Lh(this.A05));
            }
            InterfaceC1639b1 interfaceC1639b1 = this.A04.get();
            if (interfaceC1639b1 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC1637az(this, interfaceC1639b1));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        LV webView = this.A06.get();
        if (webView == null || webView.A0J()) {
            A00().AKv(true);
            return;
        }
        InterfaceC1639b1 interfaceC1639b1 = this.A04.get();
        if (interfaceC1639b1 == null) {
            A00().AKv(true);
            return;
        }
        InterfaceC1216Lt interfaceC1216LtA00 = A00();
        String[] strArr = A07;
        if (strArr[3].charAt(2) == strArr[5].charAt(2)) {
            throw new RuntimeException();
        }
        A07[6] = "MExJxptNjWm815DyzsGP1";
        interfaceC1216LtA00.AKv(false);
        interfaceC1639b1.AF8();
    }
}
