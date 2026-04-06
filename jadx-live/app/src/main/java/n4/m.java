package n4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.SplashExit.SwipeScreenActivity;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2710j;
    public final /* synthetic */ SwipeScreenActivity k;

    public /* synthetic */ m(SwipeScreenActivity swipeScreenActivity, int i10) {
        this.f2710j = i10;
        this.k = swipeScreenActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f2710j;
        int i11 = 28;
        SwipeScreenActivity swipeScreenActivity = this.k;
        switch (i10) {
            case 0:
                int i12 = swipeScreenActivity.f1685q;
                if (i12 == 0) {
                    swipeScreenActivity.f1684j.setCurrentItem(1);
                } else if (i12 == 1) {
                    swipeScreenActivity.f1684j.setCurrentItem(2);
                } else if (i12 == 2) {
                    FlowManage.showInterstitialView(swipeScreenActivity, new a4.g(swipeScreenActivity, i11));
                }
                break;
            default:
                int i13 = SwipeScreenActivity.f1683s;
                FlowManage.showInterstitialView(swipeScreenActivity, new a4.g(swipeScreenActivity, i11));
                break;
        }
    }
}
