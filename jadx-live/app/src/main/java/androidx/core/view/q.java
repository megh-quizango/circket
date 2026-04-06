package androidx.core.view;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.view.WindowInsetsController;
import p3.k2;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class q {
    public static /* bridge */ /* synthetic */ MediaRoute2Info d(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRouter2$ControllerCallback e(Object obj) {
        return (MediaRouter2$ControllerCallback) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRouter2$RouteCallback f(Object obj) {
        return (MediaRouter2$RouteCallback) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRouter2 i(Object obj) {
        return (MediaRouter2) obj;
    }

    public static /* synthetic */ RouteDiscoveryPreference.Builder j(k2 k2Var) {
        return new RouteDiscoveryPreference.Builder(k2Var, false);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsController.OnControllableInsetsChangedListener l(Object obj) {
        return (WindowInsetsController.OnControllableInsetsChangedListener) obj;
    }

    public static /* synthetic */ void p() {
    }
}
