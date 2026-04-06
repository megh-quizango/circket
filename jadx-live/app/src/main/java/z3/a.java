package z3;

import com.livecricket.matchupdate.fastcricketscore.Activity.FantasyActivity;
import com.livecricket.matchupdate.fastcricketscore.Models.DON_DataModel;
import com.livecricket.matchupdate.fastcricketscore.R;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends z8.c {
    public final /* synthetic */ FantasyActivity k;

    public a(FantasyActivity fantasyActivity) {
        this.k = fantasyActivity;
    }

    @Override // g8.r
    public final void onComplete() {
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        th.printStackTrace();
        FantasyActivity fantasyActivity = this.k;
        fantasyActivity.l.setVisibility(8);
        fantasyActivity.k.setVisibility(0);
        fantasyActivity.f1564j.setVisibility(8);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        DON_DataModel dON_DataModel = (DON_DataModel) obj;
        FantasyActivity fantasyActivity = this.k;
        fantasyActivity.l.setVisibility(8);
        if (dON_DataModel.getResultData().isEmpty()) {
            fantasyActivity.k.setVisibility(0);
            fantasyActivity.f1564j.setVisibility(8);
            return;
        }
        fantasyActivity.k.setVisibility(8);
        fantasyActivity.f1564j.setVisibility(0);
        a4.i iVar = new a4.i(fantasyActivity, dON_DataModel.getResultData());
        a4.b bVar = new a4.b();
        bVar.b = R.layout.don_item_facebook_native_ad_outline;
        bVar.c = R.id.ad_container;
        bVar.f133a = 2;
        a4.c cVar = new a4.c(iVar);
        a4.c.b = bVar;
        fantasyActivity.f1564j.setAdapter(cVar);
    }
}
