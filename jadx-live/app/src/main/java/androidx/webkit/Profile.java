package androidx.webkit;

import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface Profile {
    public static final String DEFAULT_PROFILE_NAME = "Default";

    @NonNull
    @AnyThread
    CookieManager getCookieManager();

    @NonNull
    @AnyThread
    GeolocationPermissions getGeolocationPermissions();

    @NonNull
    @AnyThread
    String getName();

    @NonNull
    @AnyThread
    ServiceWorkerController getServiceWorkerController();

    @NonNull
    @AnyThread
    WebStorage getWebStorage();
}
