package com.facebook.ads.internal.api;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.ads.AdClosedListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
@Keep
@UiThread
public interface AdOptionsViewApi extends AdComponentViewApiProvider {
    void setIconColor(int i10);

    void setIconSizeDp(int i10);

    void setOnAdClosedListener(AdClosedListener adClosedListener);

    void setSingleIcon(boolean z10);
}
