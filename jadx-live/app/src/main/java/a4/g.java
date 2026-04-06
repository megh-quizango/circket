package a4;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.internal.play_billing.zzbw;
import com.livecricket.matchupdate.fastcricketscore.Activity.FirstPageActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.LiveStreamingListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionListActivity;
import com.livecricket.matchupdate.fastcricketscore.Activity.PredictionViewActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.HomeCricActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Activity.SquadsActivity;
import com.livecricket.matchupdate.fastcricketscore.App_Query_Data.Fragment.summary.FragmentScoreCard;
import com.livecricket.matchupdate.fastcricketscore.Models.DON_ResultDatum;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Ad_SplashActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SwipeScreenActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils.AppSharedPref;
import com.personal.sdk.AdConstValue;
import com.personal.sdk.Ad_SharedPref;
import com.personal.sdk.FlowManage;
import com.personal.sdk.MyCallback;
import com.personal.sdk.getDataListner;
import g0.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements MyCallback, AdViewParentApi, f2.b, MediaViewListener, k8.f, k8.n, getDataListner, p4.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f136j;
    public Object k;

    public /* synthetic */ g(int i10) {
        this.f136j = i10;
    }

    public void a(StringBuilder sb, Iterator it) {
        o3.m mVar = (o3.m) this.k;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(o3.m.c(entry.getKey()));
            sb.append("=");
            sb.append(o3.m.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) mVar.f2742a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(o3.m.c(entry2.getKey()));
                sb.append("=");
                sb.append(o3.m.c(entry2.getValue()));
            }
        }
    }

    @Override // k8.f
    public void accept(Object obj) {
        ((k8.a) this.k).run();
    }

    @Override // k8.n
    public Object apply(Object obj) {
        switch (this.f136j) {
            case 16:
                Object[] objArr = (Object[]) obj;
                if (objArr.length == 2) {
                    return ((k8.c) this.k).apply(objArr[0], objArr[1]);
                }
                throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
            default:
                List list = (List) obj;
                Collections.sort(list, (Comparator) this.k);
                return list;
        }
    }

    public b3.d b(b3.d dVar) {
        if (dVar instanceof b3.l) {
            return dVar;
        }
        b3.i iVar = (b3.i) this.k;
        Paint paint = b3.i.O;
        return new b3.b(-iVar.k(), dVar);
    }

    public void c() {
        Log.w("BillingDemo", "Service disconnected, retrying...");
    }

    @Override // com.personal.sdk.MyCallback
    public void callbackCall() {
        switch (this.f136j) {
            case 0:
                StringBuilder sb = new StringBuilder();
                h hVar = (h) this.k;
                sb.append(((DON_ResultDatum) hVar.k.f138a.get(hVar.f137j)).getTeam1data().get(0).getTeamName());
                sb.append(" vs ");
                sb.append(((DON_ResultDatum) hVar.k.f138a.get(hVar.f137j)).getTeam2data().get(0).getTeamName());
                hVar.k.b.startActivity(new Intent(hVar.k.b, (Class<?>) PredictionListActivity.class).putExtra("prediction_list", ((DON_ResultDatum) hVar.k.f138a.get(hVar.f137j)).getPredictionImg()).putExtra("prediction_title", sb.toString()));
                break;
            case 1:
                j jVar = (j) this.k;
                jVar.k.b.startActivity(new Intent(jVar.k.b, (Class<?>) PredictionViewActivity.class).putExtra("prediction_image", jVar.k.f141a[jVar.f140j]).putExtra("prediction_name", jVar.k.c));
                break;
            case 2:
                n nVar = (n) this.k;
                nVar.k.f146a.startActivity(new Intent(nVar.k.f146a, (Class<?>) LiveStreamingListActivity.class).putParcelableArrayListExtra("url_list", new ArrayList<>(nVar.f145j.getUrls())).putExtra("league_name", nVar.f145j.getMatch_name()).putExtra("league_banner", nVar.f145j.getBanner()));
                break;
            case 5:
                ((SquadsActivity) this.k).finish();
                break;
            case 21:
                g gVar = (g) this.k;
                if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    ((n4.d) gVar.k).k.startActivity(new Intent(((n4.d) gVar.k).k, (Class<?>) InApp_Purchase_Activity.class).putExtra("isActivityFinishToBack", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
                } else if (!Ad_SharedPref.getString(AdConstValue.Start_Screen_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    ((n4.d) gVar.k).k.startActivity(new Intent(((n4.d) gVar.k).k, (Class<?>) HomeCricActivity.class));
                } else {
                    ((n4.d) gVar.k).k.startActivity(new Intent(((n4.d) gVar.k).k, (Class<?>) FirstPageActivity.class));
                }
                break;
            case 24:
                Privacy_Policy_Activity privacy_Policy_Activity = (Privacy_Policy_Activity) ((g) this.k).k;
                int i10 = Privacy_Policy_Activity.f1667u;
                privacy_Policy_Activity.getClass();
                if (Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Status, "0").equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    privacy_Policy_Activity.startActivity(new Intent(privacy_Policy_Activity, (Class<?>) InApp_Purchase_Activity.class).putExtra("isActivityFinishToBack", ExifInterface.GPS_MEASUREMENT_2D));
                } else if (Ad_SharedPref.getString(AdConstValue.App_Screen, "0").contains(ExifInterface.GPS_MEASUREMENT_2D)) {
                    privacy_Policy_Activity.startActivity(new Intent(privacy_Policy_Activity, (Class<?>) SwipeScreenActivity.class));
                } else if (Ad_SharedPref.getInteger(AdConstValue.Extra_Screen_Status, 0).intValue() == 1) {
                    privacy_Policy_Activity.startActivity(new Intent(privacy_Policy_Activity, (Class<?>) Extra_Country.class));
                } else {
                    privacy_Policy_Activity.startActivity(new Intent(privacy_Policy_Activity, (Class<?>) OneStartActivity.class));
                }
                privacy_Policy_Activity.finish();
                break;
            case 26:
                b4.a aVar = (b4.a) this.k;
                ((SelectPlayersActivity) aVar.k).startActivity(new Intent((SelectPlayersActivity) aVar.k, (Class<?>) OneStartActivity.class));
                break;
            case 27:
                b4.a aVar2 = (b4.a) this.k;
                ((SelectTournamentActivity) aVar2.k).startActivity(new Intent((SelectTournamentActivity) aVar2.k, (Class<?>) SelectPlayersActivity.class));
                break;
            default:
                SwipeScreenActivity swipeScreenActivity = (SwipeScreenActivity) this.k;
                String str = swipeScreenActivity.f1686r;
                if (str != null && str.equalsIgnoreCase(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    swipeScreenActivity.onBackPressed();
                } else if (Ad_SharedPref.getInteger(AdConstValue.Extra_Screen_Status, 0).intValue() != 1) {
                    swipeScreenActivity.startActivity(new Intent(swipeScreenActivity, (Class<?>) OneStartActivity.class));
                } else {
                    swipeScreenActivity.startActivity(new Intent(swipeScreenActivity, (Class<?>) Extra_Country.class));
                }
                break;
        }
    }

    @Override // p4.i
    public void d() {
        switch (this.f136j) {
            case 22:
                FlowManage.showInterstitialView(((n4.d) this.k).k, new g(this, 21));
                break;
            default:
                FlowManage.showInterstitialView((Privacy_Policy_Activity) this.k, new g(this, 24));
                break;
        }
    }

    public void e(g0.h hVar) {
        if (hVar.f2067a != 0) {
            Log.e("BillingDemo", "Billing setup failed: " + hVar.c);
            return;
        }
        Log.d("BillingDemo", "Billing client ready");
        InApp_Purchase_Activity inApp_Purchase_Activity = (InApp_Purchase_Activity) this.k;
        int i10 = InApp_Purchase_Activity.m;
        ArrayList arrayList = new ArrayList();
        g0.n nVar = new g0.n();
        String string = Ad_SharedPref.getString(AdConstValue.InApp_Purchase_Product_Id, "");
        nVar.f2077j = string;
        nVar.k = "inapp";
        if (string == null) {
            throw new IllegalArgumentException("Product id must be provided.");
        }
        arrayList.add(new g0.o(nVar));
        g gVar = new g(8);
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            g0.o oVar = (g0.o) obj;
            if (!"play_pass_subs".equals(oVar.b)) {
                hashSet.add(oVar.b);
            }
        }
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("All products should be of the same product type.");
        }
        zzbw zzbwVarZzj = zzbw.zzj(arrayList);
        gVar.k = zzbwVarZzj;
        if (zzbwVarZzj == null) {
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }
        inApp_Purchase_Activity.f1665j.c(new p(gVar), new n4.c(inApp_Purchase_Activity));
    }

    public void f() {
        FragmentScoreCard fragmentScoreCard = (FragmentScoreCard) this.k;
        if (fragmentScoreCard.isAdded()) {
            fragmentScoreCard.c(true);
        }
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onComplete(MediaView mediaView) {
        MediationNativeAdCallback mediationNativeAdCallback = ((j1.c) this.k).c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onVideoComplete();
        }
    }

    @Override // com.facebook.ads.internal.api.AdViewParentApi
    public void onConfigurationChanged(Configuration configuration) {
        super/*android.view.View*/.onConfigurationChanged(configuration);
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onEnterFullscreen(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onExitFullscreen(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenBackground(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenForeground(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPause(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPlay(MediaView mediaView) {
    }

    @Override // com.personal.sdk.getDataListner
    public MyCallback onSuccess() {
        Ad_SplashActivity ad_SplashActivity = (Ad_SplashActivity) this.k;
        ad_SplashActivity.setLocale(AppSharedPref.getString("isLanguageType", "en"));
        ad_SplashActivity.gotoHome();
        return null;
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onVolumeChange(MediaView mediaView, float f) {
    }

    public /* synthetic */ g(Object obj, int i10) {
        this.f136j = i10;
        this.k = obj;
    }
}
