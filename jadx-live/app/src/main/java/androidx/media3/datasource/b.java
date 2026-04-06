package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import java.util.HashMap;
import java.util.concurrent.Callable;
import r.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f569j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f569j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f569j;
        Object obj = this.l;
        Object obj2 = this.k;
        switch (i10) {
            case 0:
                return ((DataSourceBitmapLoader) obj2).lambda$decodeBitmap$1((byte[]) obj);
            case 1:
                return ((DataSourceBitmapLoader) obj2).lambda$loadBitmap$2((Uri) obj);
            case 2:
                return ((FirebaseRemoteConfig) obj2).lambda$setCustomSignals$8((CustomSignals) obj);
            case 3:
                return ((FirebaseRemoteConfig) obj2).lambda$setConfigSettingsAsync$5((FirebaseRemoteConfigSettings) obj);
            case 4:
                return ((ConfigCacheClient) obj2).lambda$put$0((ConfigContainer) obj);
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                String str = (String) obj;
                if (!lottieAnimationView.f982s) {
                    return m.b(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = m.f3014a;
                return m.b(context, str, "asset_" + str);
        }
    }
}
