package n4;

import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements n3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0.h f2706a;

    public g(l0.h hVar) {
        this.f2706a = hVar;
    }

    public final void a(n3.j jVar) {
        l0.h hVar = this.f2706a;
        Privacy_Policy_Activity privacy_Policy_Activity = (Privacy_Policy_Activity) hVar.k;
        if (jVar != null) {
            Log.e("TAG", "onConsentFormDismissed: " + jVar);
        }
        if (!((zzj) hVar.l).canRequestAds() || ((Privacy_Policy_Activity) hVar.m).f1672t.getAndSet(true)) {
            return;
        }
        MobileAds.initialize(privacy_Policy_Activity);
        AudienceNetworkAds.initialize(privacy_Policy_Activity);
    }
}
