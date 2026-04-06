package a4;

import android.view.View;
import com.livecricket.matchupdate.fastcricketscore.Models.MatchModel;
import com.personal.sdk.FlowManage;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MatchModel f145j;
    public final /* synthetic */ o k;

    public n(o oVar, MatchModel matchModel) {
        this.k = oVar;
        this.f145j = matchModel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FlowManage.showInterstitialView(this.k.f146a, new g(this, 2));
    }
}
