package androidx.compose.material.ripple;

import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.customview.widget.ViewDragHelper;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.room.InvalidationTracker;
import androidx.work.CoroutineWorker;
import c3.d;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.installations.FirebaseInstallations;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Ad_SplashActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Extra_Country;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.InApp_Purchase_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.OneStartActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.Privacy_Policy_Activity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectPlayersActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SelectTournamentActivity;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SwipeScreenActivity;
import com.onesignal.common.threading.c;
import com.onesignal.notifications.activities.NotificationOpenedActivityBase;
import g3.l;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f248j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f248j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f248j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                RippleHostView.setRippleState$lambda$2((RippleHostView) obj);
                break;
            case 1:
                ((s9.a) obj).invoke();
                break;
            case 2:
                AndroidContentCaptureManager.contentCaptureChangeChecker$lambda$2((AndroidContentCaptureManager) obj);
                break;
            case 3:
                TextInputServiceAndroid.sendInputCommand$lambda$1((TextInputServiceAndroid) obj);
                break;
            case 4:
                ((Carousel) obj).lambda$updateItems$0();
                break;
            case 5:
                DefaultSpecialEffectsController.startTransitions$lambda$11((ArrayList) obj);
                break;
            case 6:
                ((Fragment) obj).lambda$performCreateView$0();
                break;
            case 7:
                ((DefaultAnalyticsCollector) obj).releaseInternal();
                break;
            case 8:
                ((AdsMediaSource) obj).maybeUpdateSourceInfo();
                break;
            case 9:
                ((InvalidationTracker) obj).onAutoCloseCallback$room_runtime_release();
                break;
            case 10:
                CoroutineWorker._init_$lambda$0((CoroutineWorker) obj);
                break;
            case 11:
                d dVar = (d) obj;
                dVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) dVar.e;
                ViewDragHelper viewDragHelper = sideSheetBehavior.f1326r;
                if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                    dVar.a(dVar.b);
                } else if (sideSheetBehavior.f1325q == 2) {
                    sideSheetBehavior.f(dVar.b);
                }
                break;
            case 12:
                ((FirebaseInstallations) obj).lambda$getId$1();
                break;
            case 13:
                com.onesignal.core.internal.application.impl.a.waitUntilActivityReady$lambda$0((c) obj);
                break;
            case 14:
                com.onesignal.core.internal.purchases.impl.a.queryBoughtItems$lambda$0((com.onesignal.core.internal.purchases.impl.a) obj);
                break;
            case 15:
                NotificationOpenedActivityBase.b.invoke$lambda$0((NotificationOpenedActivityBase) obj);
                break;
            case 16:
                MaterialButton.a((MaterialButton) obj);
                break;
            case 17:
                ((g3.d) obj).s(true);
                break;
            case 18:
                l lVar = (l) obj;
                boolean zIsPopupShowing = lVar.h.isPopupShowing();
                lVar.s(zIsPopupShowing);
                lVar.m = zIsPopupShowing;
                break;
            case 19:
                ((TextInputLayout) obj).n.requestLayout();
                break;
            case 20:
                ((CarouselLayoutManager) obj).requestLayout();
                break;
            case 21:
                ((Ad_SplashActivity) obj).lambda$onCreate$0();
                break;
            case 22:
                int i11 = Extra_Country.f1662r;
                ((Extra_Country) obj).setRequestedOrientation(1);
                break;
            case 23:
                int i12 = InApp_Purchase_Activity.m;
                ((InApp_Purchase_Activity) obj).setRequestedOrientation(1);
                break;
            case 24:
                int i13 = OneStartActivity.m;
                ((OneStartActivity) obj).setRequestedOrientation(1);
                break;
            case 25:
                int i14 = Privacy_Policy_Activity.f1667u;
                ((Privacy_Policy_Activity) obj).setRequestedOrientation(1);
                break;
            case 26:
                int i15 = SelectPlayersActivity.f1673r;
                ((SelectPlayersActivity) obj).setRequestedOrientation(1);
                break;
            case 27:
                int i16 = SelectTournamentActivity.f1678r;
                ((SelectTournamentActivity) obj).setRequestedOrientation(1);
                break;
            case 28:
                int i17 = SwipeScreenActivity.f1683s;
                ((SwipeScreenActivity) obj).setRequestedOrientation(1);
                break;
            default:
                p5.c.scheduleStart$lambda$2((p5.c) obj);
                break;
        }
    }
}
