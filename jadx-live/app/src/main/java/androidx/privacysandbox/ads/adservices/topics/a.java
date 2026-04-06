package androidx.privacysandbox.ads.adservices.topics;

import android.app.sdksandbox.sdkprovider.SdkSandboxController;
import android.graphics.Bitmap;
import android.graphics.Gainmap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ android.adservices.topics.GetTopicsResponse d(Object obj) {
        return (android.adservices.topics.GetTopicsResponse) obj;
    }

    public static /* bridge */ /* synthetic */ android.adservices.topics.TopicsManager f(Object obj) {
        return (android.adservices.topics.TopicsManager) obj;
    }

    public static /* bridge */ /* synthetic */ SdkSandboxController j(Object obj) {
        return (SdkSandboxController) obj;
    }

    public static /* bridge */ /* synthetic */ Class n() {
        return android.adservices.topics.TopicsManager.class;
    }

    public static /* synthetic */ Gainmap w(Bitmap bitmap) {
        return new Gainmap(bitmap);
    }

    public static /* bridge */ /* synthetic */ Class x() {
        return SdkSandboxController.class;
    }
}
